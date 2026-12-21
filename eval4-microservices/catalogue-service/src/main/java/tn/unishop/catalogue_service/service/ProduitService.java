package tn.unishop.catalogue_service.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.unishop.catalogue_service.dto.ProduitDTO;
import tn.unishop.catalogue_service.entity.Produit;
import tn.unishop.catalogue_service.exception.RegleMetierException;
import tn.unishop.catalogue_service.exception.RessourceIntrouvableException;
import tn.unishop.catalogue_service.repository.ProduitRepository;
import java.util.List;

@Service
public class ProduitService {

    private final ProduitRepository produitRepository;

    public ProduitService(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    public List<ProduitDTO> lister() {
        return produitRepository.findAll().stream().map(this::versDTO).toList();
    }

    public ProduitDTO trouver(Integer id) {
        return versDTO(trouverEntite(id));
    }

    public List<ProduitDTO> rechercher(String terme) {
        return produitRepository
                .findByNomContainingIgnoreCaseOrCategorieContainingIgnoreCase(terme, terme)
                .stream().map(this::versDTO).toList();
    }

    @Transactional
    public ProduitDTO diminuerStock(Integer id, int quantite) {
        Produit p = trouverEntite(id);
        if (p.getStock() < quantite) {
            throw new RegleMetierException("Stock insuffisant : il reste " + p.getStock() + " unité(s)");
        }
        p.setStock(p.getStock() - quantite);
        return versDTO(p);
    }

    @Transactional
    public ProduitDTO remettreStock(Integer id, int quantite) {
        Produit p = trouverEntite(id);
        p.setStock(p.getStock() + quantite);
        return versDTO(p);
    }

    private Produit trouverEntite(Integer id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Produit " + id + " introuvable"));
    }

    private ProduitDTO versDTO(Produit p) {
        return new ProduitDTO(p.getId(), p.getNom(), p.getDescription(),
                p.getPrix(), p.getCategorie(), p.getStock());
    }
}