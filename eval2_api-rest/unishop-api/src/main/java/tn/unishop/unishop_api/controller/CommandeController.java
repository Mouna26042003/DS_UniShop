package tn.unishop.unishop_api.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.unishop.unishop_api.dto.CommandeRequest;
import tn.unishop.unishop_api.dto.CommandeResponse;
import tn.unishop.unishop_api.service.CommandeService;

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
    public CommandeResponse trouver(@PathVariable Integer id) { return commandeService.trouver(id); }
    
    @PutMapping("/{id}/valider")
    public CommandeResponse valider(@PathVariable Integer id) {
        return commandeService.valider(id);
    }
}