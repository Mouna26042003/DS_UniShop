package tn.unishop.unishop_api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CommandeResponse(Integer commandeId, String nomClient, String produit,
                               Integer quantite, BigDecimal montantTotal,
                               String statut, LocalDateTime dateCommande) { }