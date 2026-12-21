package tn.unishop.commande_service.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.unishop.commande_service.dto.CommandeRequest;
import tn.unishop.commande_service.dto.CommandeResponse;
import tn.unishop.commande_service.service.CommandeService;

@RestController
@RequestMapping("/api/commandes")
public class CommandeController {

    private final CommandeService commandeService;

    public CommandeController(CommandeService commandeService) {
        this.commandeService = commandeService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommandeResponse passer(@Valid @RequestBody CommandeRequest req) {
        return commandeService.passerCommande(req);
    }

    @GetMapping("/{id}")
    public CommandeResponse trouver(@PathVariable Integer id) {
        return commandeService.trouver(id);
    }

    @PutMapping("/{id}/valider")
    public CommandeResponse valider(@PathVariable Integer id) {
        return commandeService.valider(id);
    }
}