package tn.unishop.unishop_api.controller;

import org.springframework.web.bind.annotation.*;
import tn.unishop.unishop_api.dto.ProduitDTO;
import tn.unishop.unishop_api.service.ProduitService;
import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitService produitService;

    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
    }

    @GetMapping
    public List<ProduitDTO> lister() { return produitService.lister(); }

    @GetMapping("/{id}")
    public ProduitDTO trouver(@PathVariable Integer id) { return produitService.trouver(id); }

    @GetMapping("/recherche")
    public List<ProduitDTO> rechercher(@RequestParam String q) { return produitService.rechercher(q); }
}