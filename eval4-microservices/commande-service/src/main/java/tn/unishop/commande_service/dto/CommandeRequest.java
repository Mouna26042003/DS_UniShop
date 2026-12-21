package tn.unishop.commande_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CommandeRequest(
        @NotBlank(message = "Le nom est obligatoire") String nom,
        @NotBlank @Email(message = "Adresse e-mail invalide") String email,
        @NotNull Integer produitId,
        @NotNull @Min(value = 1, message = "La quantité doit être au moins 1") Integer quantite) { }
