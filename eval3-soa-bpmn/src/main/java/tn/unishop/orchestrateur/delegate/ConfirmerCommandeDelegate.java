package tn.unishop.orchestrateur.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.util.Map;

@Component("confirmerCommandeDelegate")
public class ConfirmerCommandeDelegate implements JavaDelegate {

    private final RestClient client;

    public ConfirmerCommandeDelegate(@Value("${unishop.api.url}") String apiUrl) {
        this.client = RestClient.create(apiUrl);
    }

    @Override
    public void execute(DelegateExecution execution) {
        Integer commandeId = (Integer) execution.getVariable("commandeId");

        // Appel du service REST UniShop : PUT /api/commandes/{id}/valider
        Map<?, ?> reponse = client.put()
                .uri("/commandes/{id}/valider", commandeId)
                .retrieve()
                .body(Map.class);

        execution.setVariable("statut", reponse.get("statut"));
    }
}