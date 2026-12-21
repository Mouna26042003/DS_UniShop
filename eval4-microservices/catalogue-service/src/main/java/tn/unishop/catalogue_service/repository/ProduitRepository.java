package tn.unishop.catalogue_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.unishop.catalogue_service.entity.Produit;
import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {
    List<Produit> findByNomContainingIgnoreCaseOrCategorieContainingIgnoreCase(String nom, String categorie);
}