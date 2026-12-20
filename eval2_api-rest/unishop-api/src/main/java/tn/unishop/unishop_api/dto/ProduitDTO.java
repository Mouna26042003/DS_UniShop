package tn.unishop.unishop_api.dto;

import java.math.BigDecimal;

public record ProduitDTO(Integer id, String nom, String description,
                         BigDecimal prix, String categorie, Integer stock) { }