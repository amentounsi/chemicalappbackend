package com.example.demo.controler;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Produit;
import com.example.demo.service.ProduitService;

@RestController
@RequestMapping("/produits")
@CrossOrigin(origins = "http://localhost:4200")  // autoriser Angular
public class ProduitControler {
	
	public ProduitControler(ProduitService prodserv) {
		super();
		this.prodserv = prodserv;
	}

	private ProduitService prodserv;

	@GetMapping
    public List<Produit> findallproducts() {
        return prodserv.findAll();
    }
	
	@PostMapping("/ajouter")
	public Produit ajouterProduit(@RequestBody Produit produit ) {
		return prodserv.ajouterProduit(produit);
	}
	
	@PutMapping("/{id}")
	public Produit updateProduit(@PathVariable Long id, @RequestBody Produit produit) {
		return prodserv.updateProduit(id, produit);
	}

	@PostMapping("/{id}/restocker")
	public Produit restocker(@PathVariable Long id, @RequestParam("quantite") Integer quantite) {
		return prodserv.restocker(id, quantite);
	}
	
	@DeleteMapping("/{id}")
	public void deleteProduit(@PathVariable Long id) {
		prodserv.deleteProduit(id);
	}
	
	@GetMapping("/{id}")
	public Produit getProduitById(@PathVariable Long id) {
		return prodserv.findById(id);
	}
}
