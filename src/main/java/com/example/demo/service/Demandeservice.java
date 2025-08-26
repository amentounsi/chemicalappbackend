package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.Demande;
import com.example.demo.entities.Produit;
import com.example.demo.repository.Demanderepository;
import com.example.demo.repository.ProduitRepository;

@Service
public class Demandeservice {
	
	@Autowired
	private Demanderepository demandeRepository;

	@Autowired
	private ProduitRepository produitRepository;
	
	public List<Demande> findAll() {
		return demandeRepository.findAll();
	}
	
	public Demande ajouterDemande(Demande demande) {
		// Generate request number if not provided
		if (demande.getNumeroDemande() == null || demande.getNumeroDemande().isEmpty()) {
			demande.setNumeroDemande("DEM-" + System.currentTimeMillis());
		}
		
		// Set request date if not provided
		if (demande.getDateDemande() == null) {
			demande.setDateDemande(LocalDate.now());
		}
		
		// Set default status if not provided
		if (demande.getStatut() == null || demande.getStatut().isEmpty()) {
			demande.setStatut("EN_ATTENTE");
		}
		
		// Stock handling: ensure product has enough volume, then decrement
		if (demande.getProduit() == null || demande.getProduit().getId() == null) {
			throw new IllegalArgumentException("Produit est requis pour la demande");
		}
		if (demande.getQuantite() == null || demande.getQuantite() <= 0) {
			throw new IllegalArgumentException("Quantité invalide pour la demande");
		}
		Produit produit = produitRepository.findById(demande.getProduit().getId())
				.orElseThrow(() -> new RuntimeException("Produit non trouvé avec id: " + demande.getProduit().getId()));
		Integer volumeActuel = produit.getVolume() == null ? 0 : produit.getVolume();
		if (volumeActuel < demande.getQuantite()) {
			throw new IllegalStateException("Stock insuffisant: volume actuel=" + volumeActuel + ", demandé=" + demande.getQuantite());
		}
		produit.setVolume(volumeActuel - demande.getQuantite());
		produitRepository.save(produit);

		return demandeRepository.save(demande);
	}
	
	public Demande updateDemande(Long id, Demande demandeDetails) {
		Demande demande = demandeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Demande not found with id: " + id));
		
		demande.setNumeroDemande(demandeDetails.getNumeroDemande());
		demande.setDateDemande(demandeDetails.getDateDemande());
		demande.setQuantite(demandeDetails.getQuantite());
		demande.setStatut(demandeDetails.getStatut());
		demande.setMotif(demandeDetails.getMotif());
		demande.setCommentaire(demandeDetails.getCommentaire());
		demande.setDateLivraisonSouhaitee(demandeDetails.getDateLivraisonSouhaitee());
		demande.setProduit(demandeDetails.getProduit());
		demande.setBenificiaire(demandeDetails.getBenificiaire());
		
		return demandeRepository.save(demande);
	}

	public Demande updateStatut(Long id, String statut) {
		Demande demande = demandeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Demande not found with id: " + id));
		if (statut == null || statut.isBlank()) {
			throw new IllegalArgumentException("Statut invalide");
		}
		demande.setStatut(statut);
		return demandeRepository.save(demande);
	}
	
	public void deleteDemande(Long id) {
		demandeRepository.deleteById(id);
	}
	
	public Demande findById(Long id) {
		return demandeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Demande not found with id: " + id));
	}
}
