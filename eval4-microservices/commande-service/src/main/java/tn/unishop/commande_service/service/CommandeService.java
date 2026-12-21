package tn.unishop.commande_service.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.unishop.commande_service.client.CatalogueClient;
import tn.unishop.commande_service.dto.CommandeRequest;
import tn.unishop.commande_service.dto.CommandeResponse;
import tn.unishop.commande_service.dto.ProduitDTO;
import tn.unishop.commande_service.entity.*;
import tn.unishop.commande_service.exception.RegleMetierException;
import tn.unishop.commande_service.exception.RessourceIntrouvableException;
import tn.unishop.commande_service.repository.ClientRepository;
import tn.unishop.commande_service.repository.CommandeRepository;
import java.math.BigDecimal;

@Service
public class CommandeService {

    private final CatalogueClient catalogueClient;
    private final ClientRepository clientRepository;
    private final CommandeRepository commandeRepository;

    public CommandeService(CatalogueClient catalogueClient, ClientRepository clientRepository,
                           CommandeRepository commandeRepository) {
        this.catalogueClient = catalogueClient;
        this.clientRepository = clientRepository;
        this.commandeRepository = commandeRepository;
    }

    public CommandeResponse passerCommande(CommandeRequest req) {
        // 1. Demander le produit au microservice catalogue
        ProduitDTO produit = catalogueClient.trouverProduit(req.produitId());

        // 2. Demander au catalogue de réserver le stock (il refuse si insuffisant)
        catalogueClient.diminuerStock(req.produitId(), req.quantite());

        // 3. Enregistrer la commande dans commande_db
        try {
            Client client = clientRepository.save(new Client(req.nom().trim(), req.email().trim()));

            Commande commande = new Commande();
            commande.setClient(client);
            commande.setMontantTotal(produit.prix().multiply(BigDecimal.valueOf(req.quantite())));
            commande.getLignes().add(new LigneCommande(commande, produit.id(), produit.nom(),
                    req.quantite(), produit.prix()));

            return versResponse(commandeRepository.save(commande));

        } catch (RuntimeException e) {
            // Compensation : l'enregistrement a échoué, on rend le stock au catalogue
            catalogueClient.remettreStock(req.produitId(), req.quantite());
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public CommandeResponse trouver(Integer id) {
        return versResponse(trouverEntite(id));
    }

    @Transactional
    public CommandeResponse valider(Integer id) {
        Commande c = trouverEntite(id);
        if (!"EN_ATTENTE".equals(c.getStatut())) {
            throw new RegleMetierException("La commande " + id + " est déjà " + c.getStatut());
        }
        c.setStatut("VALIDEE");
        return versResponse(c);
    }

    private Commande trouverEntite(Integer id) {
        return commandeRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Commande " + id + " introuvable"));
    }

    private CommandeResponse versResponse(Commande c) {
        LigneCommande ligne = c.getLignes().get(0);
        return new CommandeResponse(c.getId(), c.getClient().getNom(), ligne.getNomProduit(),
                ligne.getQuantite(), c.getMontantTotal(), c.getStatut(), c.getDateCommande());
    }
}