package tn.unishop.unishop_api.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class LigneCommandeId implements Serializable {

    @Column(name = "commande_id")
    private Integer commandeId;

    @Column(name = "produit_id")
    private Integer produitId;

    public LigneCommandeId() { }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LigneCommandeId other)) return false;
        return Objects.equals(commandeId, other.commandeId) && Objects.equals(produitId, other.produitId);
    }

    @Override
    public int hashCode() { return Objects.hash(commandeId, produitId); }
}