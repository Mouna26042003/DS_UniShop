package tn.unishop.orchestrateur.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import java.util.Map;

@Component("consulterProduitDelegate")
public class ConsulterProduitDelegate implements JavaDelegate {

    private final RestClient client;

    public ConsulterProduitDelegate(@Value("${unishop.api.url}") String apiUrl) {
        this.client = RestClient.create(apiUrl);
    }

    @Override
    public void execute(DelegateExecution execution) {
        Long produitId = (Long) execution.getVariable("produitId");
        Long quantite = (Long) execution.getVariable("quantite");

        try {
            // Appel du service REST UniShop : GET /api/produits/{id}
            Map<?, ?> produit = client.get()
                    .uri("/produits/{id}", produitId)
                    .retrieve()
                    .body(Map.class);

            int stock = ((Number) produit.get("stock")).intValue();

            execution.setVariable("nomProduit", produit.get("nom"));
            execution.setVariable("prix", produit.get("prix").toString());
            execution.setVariable("stock", stock);
            execution.setVariable("stockSuffisant", stock >= quantite);

        } catch (HttpClientErrorException.NotFound e) {
            // Produit inexistant : la commande sera refusée
            execution.setVariable("stockSuffisant", false);
            execution.setVariable("motifRefus", "Produit " + produitId + " introuvable");
        }
    }
}