package tn.unishop.orchestrateur.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.util.Map;

@Component("creerCommandeDelegate")
public class CreerCommandeDelegate implements JavaDelegate {

    private final RestClient client;

    public CreerCommandeDelegate(@Value("${unishop.api.url}") String apiUrl) {
        this.client = RestClient.create(apiUrl);
    }

    @Override
    public void execute(DelegateExecution execution) {
        // Corps JSON construit à partir des variables du processus
        Map<String, Object> corps = Map.of(
                "nom", execution.getVariable("nom"),
                "email", execution.getVariable("email"),
                "produitId", execution.getVariable("produitId"),
                "quantite", execution.getVariable("quantite"));

        // Appel du service REST UniShop : POST /api/commandes
        Map<?, ?> reponse = client.post()
                .uri("/commandes")
                .contentType(MediaType.APPLICATION_JSON)
                .body(corps)
                .retrieve()
                .body(Map.class);

        execution.setVariable("commandeId", ((Number) reponse.get("commandeId")).intValue());
        execution.setVariable("montantTotal", reponse.get("montantTotal").toString());
        execution.setVariable("statut", reponse.get("statut"));
    }
}