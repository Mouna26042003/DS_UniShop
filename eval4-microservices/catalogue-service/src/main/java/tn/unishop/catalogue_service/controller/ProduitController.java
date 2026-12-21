package tn.unishop.catalogue_service.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import tn.unishop.catalogue_service.dto.ProduitDTO;
import tn.unishop.catalogue_service.dto.StockRequest;
import tn.unishop.catalogue_service.service.ProduitService;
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

    @PutMapping("/{id}/stock/diminuer")
    public ProduitDTO diminuerStock(@PathVariable Integer id, @Valid @RequestBody StockRequest req) {
        return produitService.diminuerStock(id, req.quantite());
    }

    @PutMapping("/{id}/stock/remettre")
    public ProduitDTO remettreStock(@PathVariable Integer id, @Valid @RequestBody StockRequest req) {
        return produitService.remettreStock(id, req.quantite());
    }
}