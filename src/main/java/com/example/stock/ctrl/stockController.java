package com.example.stock.ctrl;

import com.example.stock.service.StockService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Map;

@Controller
public class stockController {

    private final StockService stockService;

    public stockController(StockService stockService) {
        this.stockService = stockService;
    }

    @GetMapping("/stock")
    public ModelAndView stock(){
        var produits = stockService.getAllProduits();
        var model = Map.of("produits", produits);
        return new ModelAndView("stock", model);

    }

    @PostMapping ("/stock/ajouter")
    public RedirectView ajouterProduit(@RequestParam String nom,
                                       int quantite,
                                       double prix){
        stockService.ajouterProduit(nom, quantite, prix);
        return  new RedirectView("/stock");

    }
}
