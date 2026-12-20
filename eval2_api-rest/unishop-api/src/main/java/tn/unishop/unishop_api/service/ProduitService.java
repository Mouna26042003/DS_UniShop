package tn.unishop.unishop_api.service;

import org.springframework.stereotype.Service;
import tn.unishop.unishop_api.dto.ProduitDTO;
import tn.unishop.unishop_api.entity.Produit;
import tn.unishop.unishop_api.exception.RessourceIntrouvableException;
import tn.unishop.unishop_api.repository.ProduitRepository;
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

    Produit trouverEntite(Integer id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Produit " + id + " introuvable"));
    }

    private ProduitDTO versDTO(Produit p) {
        return new ProduitDTO(p.getId(), p.getNom(), p.getDescription(),
                p.getPrix(), p.getCategorie(), p.getStock());
    }
}