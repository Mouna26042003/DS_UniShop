package tn.unishop.catalogue_service.dto;

import java.math.BigDecimal;

public record ProduitDTO(Integer id, String nom, String description,
                         BigDecimal prix, String categorie, Integer stock) { }