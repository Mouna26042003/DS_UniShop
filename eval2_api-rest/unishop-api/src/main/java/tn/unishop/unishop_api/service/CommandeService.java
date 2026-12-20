package tn.unishop.unishop_api.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.unishop.unishop_api.dto.CommandeRequest;
import tn.unishop.unishop_api.dto.CommandeResponse;
import tn.unishop.unishop_api.entity.*;
import tn.unishop.unishop_api.exception.RegleMetierException;
import tn.unishop.unishop_api.exception.RessourceIntrouvableException;
import tn.unishop.unishop_api.repository.ClientRepository;
import tn.unishop.unishop_api.repository.CommandeRepository;
import java.math.BigDecimal;

@Service
public class CommandeService {

    private final ProduitService produitService;
    private final ClientRepository clientRepository;
    private final CommandeRepository commandeRepository;

    public CommandeService(ProduitService produitService, ClientRepository clientRepository,
                           CommandeRepository commandeRepository) {
        this.produitService = produitService;
        this.clientRepository = clientRepository;
        this.commandeRepository = commandeRepository;
    }

    @Transactional
    public CommandeResponse passerCommande(CommandeRequest req) {
        Produit produit = produitService.trouverEntite(req.produitId());

        if (produit.getStock() < req.quantite()) {
            throw new RegleMetierException("Stock insuffisant : il reste " + produit.getStock() + " unité(s)");
        }

        Client client = clientRepository.save(new Client(req.nom().trim(), req.email().trim()));

        Commande commande = new Commande();
        commande.setClient(client);
        commande.setMontantTotal(produit.getPrix().multiply(BigDecimal.valueOf(req.quantite())));
        commande.getLignes().add(new LigneCommande(commande, produit, req.quantite(), produit.getPrix()));

        produit.setStock(produit.getStock() - req.quantite());

        Commande enregistree = commandeRepository.save(commande);
        return versResponse(enregistree);
    }

    @Transactional(readOnly = true)
    public CommandeResponse trouver(Integer id) {
        Commande c = commandeRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Commande " + id + " introuvable"));
        return versResponse(c);
    }

    @Transactional
    public CommandeResponse valider(Integer id) {
        Commande c = commandeRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Commande " + id + " introuvable"));

        if (!"EN_ATTENTE".equals(c.getStatut())) {
            throw new RegleMetierException("La commande " + id + " est déjà " + c.getStatut());
        }

        c.setStatut("VALIDEE");
        return versResponse(c);
    }
    private CommandeResponse versResponse(Commande c) {
        LigneCommande ligne = c.getLignes().get(0);
        return new CommandeResponse(c.getId(), c.getClient().getNom(), ligne.getProduit().getNom(),
                ligne.getQuantite(), c.getMontantTotal(), c.getStatut(), c.getDateCommande());
    }
}