package com.example.demo.controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Produit;
import com.example.demo.service.ProduitService;

@RestController
@RequestMapping("/produits")
public class ProduitControler {
	
	
	public ProduitControler(ProduitService prodserv) {
		super();
		this.prodserv = prodserv;
	}


	private  ProduitService prodserv;


	@GetMapping
    public List<Produit> findallproducts() {
        return prodserv.findAll();
    }
	@PostMapping("/ajouter")
	public Produit ajouterProduit(@RequestBody Produit produit ) {
		return prodserv.ajouterProduit(produit);
	}


   
	

}
