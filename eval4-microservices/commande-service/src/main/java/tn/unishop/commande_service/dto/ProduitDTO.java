package tn.unishop.commande_service.dto;

import java.math.BigDecimal;

// Ce que le catalogue renvoie pour un produit
public record ProduitDTO(Integer id, String nom, BigDecimal prix, Integer stock) { }