package tn.unishop.commande_service.dto;

// Ce qu'on envoie au catalogue pour modifier le stock
public record StockRequest(Integer quantite) { }