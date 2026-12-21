package tn.unishop.commande_service.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "ligne_commande")
public class LigneCommande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "commande_id")
    private Commande commande;

    // Référence vers le catalogue : un simple identifiant, pas de clé étrangère
    private Integer produitId;
    private String nomProduit;
    private Integer quantite;
    private BigDecimal prixUnitaire;

    public LigneCommande() { }

    public LigneCommande(Commande commande, Integer produitId, String nomProduit,
                         Integer quantite, BigDecimal prixUnitaire) {
        this.commande = commande;
        this.produitId = produitId;
        this.nomProduit = nomProduit;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
    }

    public Integer getProduitId() { return produitId; }
    public String getNomProduit() { return nomProduit; }
    public Integer getQuantite() { return quantite; }
    public BigDecimal getPrixUnitaire() { return prixUnitaire; }
}