package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repository.ProduitRepository;
import com.example.demo.entities.Produit;

@Service
public class ProduitService {
	
	@Autowired
	private ProduitRepository produitrep;
	
	public java.util.List<Produit> findAll() {
        return produitrep.findAll();
    }
	public  Produit ajouterProduit(Produit produit) {
		return produitrep.save(produit);
		
	}

}
