package tn.unishop.unishop_api.dto;

import jakarta.validation.constraints.*;

public record CommandeRequest(
        @NotBlank(message = "Le nom est obligatoire") String nom,
        @NotBlank @Email(message = "Adresse e-mail invalide") String email,
        @NotNull Integer produitId,
        @NotNull @Min(value = 1, message = "La quantité doit être au moins 1") Integer quantite) { }