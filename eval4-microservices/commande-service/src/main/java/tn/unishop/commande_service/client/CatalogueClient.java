package tn.unishop.commande_service.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import tn.unishop.commande_service.dto.ProduitDTO;
import tn.unishop.commande_service.dto.StockRequest;
import tn.unishop.commande_service.exception.RegleMetierException;
import tn.unishop.commande_service.exception.RessourceIntrouvableException;
import tn.unishop.commande_service.exception.ServiceIndisponibleException;

@Component
public class CatalogueClient {

    private final RestClient client;

    public CatalogueClient(@Value("${catalogue.url}") String catalogueUrl) {
        this.client = RestClient.create(catalogueUrl);
    }

    public ProduitDTO trouverProduit(Integer id) {
        try {
            return client.get().uri("/produits/{id}", id)
                    .retrieve().body(ProduitDTO.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new RessourceIntrouvableException("Produit " + id + " introuvable");
        } catch (ResourceAccessException e) {
            throw new ServiceIndisponibleException("Le service catalogue est indisponible");
        }
    }

    public void diminuerStock(Integer id, int quantite) {
        try {
            client.put().uri("/produits/{id}/stock/diminuer", id)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new StockRequest(quantite))
                    .retrieve().toBodilessEntity();
        } catch (HttpClientErrorException.Conflict e) {
            throw new RegleMetierException("Stock insuffisant pour le produit " + id);
        } catch (ResourceAccessException e) {
            throw new ServiceIndisponibleException("Le service catalogue est indisponible");
        }
    }

    public void remettreStock(Integer id, int quantite) {
        client.put().uri("/produits/{id}/stock/remettre", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(new StockRequest(quantite))
                .retrieve().toBodilessEntity();
    }
}