package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.fournisseur;
import com.example.demo.repository.Fournisseurrepository;

@Service
public class Fournisseurservice {
	
	@Autowired
	private Fournisseurrepository fournisseurRepository;
	
	public List<fournisseur> findAll() {
		return fournisseurRepository.findAll();
	}
	
	public fournisseur ajouterFournisseur(fournisseur fournisseur) {
		return fournisseurRepository.save(fournisseur);
	}
	
	public fournisseur updateFournisseur(Long id, fournisseur fournisseurDetails) {
		fournisseur fournisseur = fournisseurRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Fournisseur not found with id: " + id));
		
		fournisseur.setNom(fournisseurDetails.getNom());
		fournisseur.setSpecialite(fournisseurDetails.getSpecialite());
		fournisseur.setLocalisation(fournisseurDetails.getLocalisation());
		fournisseur.setEmail(fournisseurDetails.getEmail());
		fournisseur.setTelephone(fournisseurDetails.getTelephone());
		
		return fournisseurRepository.save(fournisseur);
	}
	
	public void deleteFournisseur(Long id) {
		fournisseurRepository.deleteById(id);
	}
	
	public fournisseur findById(Long id) {
		return fournisseurRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Fournisseur not found with id: " + id));
	}
}
