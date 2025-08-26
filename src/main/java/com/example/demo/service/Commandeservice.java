package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.Commande;
import com.example.demo.entities.Produit;
import com.example.demo.repository.Commanderepository;
import com.example.demo.repository.ProduitRepository;

@Service
public class Commandeservice {

	@Autowired
	private Commanderepository commandeRepository;

	@Autowired
	private ProduitRepository produitRepository;

	public List<Commande> findAll() {
		return commandeRepository.findAll();
	}

	public Commande ajouterCommande(Commande commande) {
		if (commande.getNumeroCommande() == null || commande.getNumeroCommande().isEmpty()) {
			commande.setNumeroCommande("CMD-" + System.currentTimeMillis());
		}
		if (commande.getDateCommande() == null) {
			commande.setDateCommande(LocalDate.now());
		}
		if (commande.getStatut() == null || commande.getStatut().isEmpty()) {
			commande.setStatut("EN_ATTENTE");
		}
		if (commande.getPrixUnitaire() != null && commande.getQuantite() != null) {
			commande.setPrixTotal(commande.getPrixUnitaire() * commande.getQuantite());
		}
		// Increase stock on supplier order
		if (commande.getProduit() == null || commande.getProduit().getId() == null) {
			throw new IllegalArgumentException("Produit est requis pour la commande");
		}
		if (commande.getQuantite() == null || commande.getQuantite() <= 0) {
			throw new IllegalArgumentException("Quantité invalide pour la commande");
		}
		Produit produit = produitRepository.findById(commande.getProduit().getId())
				.orElseThrow(() -> new RuntimeException("Produit non trouvé avec id: " + commande.getProduit().getId()));
		int volumeActuel = produit.getVolume() == null ? 0 : produit.getVolume();
		produit.setVolume(volumeActuel + commande.getQuantite());
		produitRepository.save(produit);

		return commandeRepository.save(commande);
	}

	public Commande updateCommande(Long id, Commande details) {
		Commande commande = commandeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Commande not found with id: " + id));
		commande.setNumeroCommande(details.getNumeroCommande());
		commande.setDateCommande(details.getDateCommande());
		commande.setQuantite(details.getQuantite());
		commande.setStatut(details.getStatut());
		commande.setCommentaire(details.getCommentaire());
		commande.setPrixUnitaire(details.getPrixUnitaire());
		commande.setPrixTotal(details.getPrixTotal());
		commande.setProduit(details.getProduit());
		commande.setFournisseur(details.getFournisseur());
		return commandeRepository.save(commande);
	}

	public void deleteCommande(Long id) {
		commandeRepository.deleteById(id);
	}

	public Commande findById(Long id) {
		return commandeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Commande not found with id: " + id));
	}

	public Commande updateStatut(Long id, String statut) {
		Commande commande = commandeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Commande not found with id: " + id));
		if (statut == null || statut.isBlank()) {
			throw new IllegalArgumentException("Statut invalide");
		}
		commande.setStatut(statut);
		return commandeRepository.save(commande);
	}
}


