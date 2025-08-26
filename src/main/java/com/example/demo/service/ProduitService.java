package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repository.ProduitRepository;
import com.example.demo.entities.Produit;

@Service
public class ProduitService {
	
	@Autowired
	private ProduitRepository produitrep;
	
	public java.util.List<Produit> findAll() {
        System.out.println("Service: findAll() called");
        return produitrep.findAll();
    }
	
	public Produit ajouterProduit(Produit produit) {
		System.out.println("Service: ajouterProduit() called with: " + produit);
		try {
			Produit savedProduit = produitrep.save(produit);
			System.out.println("Service: Product saved successfully: " + savedProduit);
			return savedProduit;
		} catch (Exception e) {
			System.err.println("Service: Error saving product: " + e.getMessage());
			e.printStackTrace();
			throw e;
		}
	}
	
	public Produit updateProduit(Long id, Produit produitDetails) {
		System.out.println("Service: updateProduit() called for id: " + id);
		Produit produit = produitrep.findById(id)
				.orElseThrow(() -> new RuntimeException("Produit not found with id: " + id));
		
		produit.setName(produitDetails.getName());
		produit.setDescription(produitDetails.getDescription());
		produit.setDomaine(produitDetails.getDomaine());
		produit.setContact(produitDetails.getContact());
		produit.setVolume(produitDetails.getVolume());
		
		return produitrep.save(produit);
	}

	public Produit restocker(Long id, Integer quantite) {
		if (quantite == null || quantite <= 0) {
			throw new IllegalArgumentException("Quantité de restockage invalide");
		}
		Produit produit = produitrep.findById(id)
				.orElseThrow(() -> new RuntimeException("Produit not found with id: " + id));
		int volumeActuel = produit.getVolume() == null ? 0 : produit.getVolume();
		produit.setVolume(volumeActuel + quantite);
		return produitrep.save(produit);
	}
	
	public void deleteProduit(Long id) {
		System.out.println("Service: deleteProduit() called for id: " + id);
		produitrep.deleteById(id);
	}
	
	public Produit findById(Long id) {
		System.out.println("Service: findById() called for id: " + id);
		return produitrep.findById(id)
				.orElseThrow(() -> new RuntimeException("Produit not found with id: " + id));
	}
}
