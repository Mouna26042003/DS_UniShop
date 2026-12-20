package tn.unishop.unishop_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.unishop.unishop_api.entity.Produit;
import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {
    List<Produit> findByNomContainingIgnoreCaseOrCategorieContainingIgnoreCase(String nom, String categorie);
}