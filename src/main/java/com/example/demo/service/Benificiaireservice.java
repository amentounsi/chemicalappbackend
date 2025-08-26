package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.Benificiaire;
import com.example.demo.repository.Benificiairerepository;

@Service
public class Benificiaireservice {
	
	@Autowired
	private Benificiairerepository benificiaireRepository;
	
	public List<Benificiaire> findAll() {
		return benificiaireRepository.findAll();
	}
	
	public Benificiaire ajouterBenificiaire(Benificiaire benificiaire) {
		return benificiaireRepository.save(benificiaire);
	}
	
	public Benificiaire updateBenificiaire(Long id, Benificiaire benificiaireDetails) {
		Benificiaire benificiaire = benificiaireRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Benificiaire not found with id: " + id));
		
		benificiaire.setNom(benificiaireDetails.getNom());
		benificiaire.setPrenom(benificiaireDetails.getPrenom());
		benificiaire.setCin(benificiaireDetails.getCin());
		benificiaire.setService(benificiaireDetails.getService());
		benificiaire.setAdresse(benificiaireDetails.getAdresse());
		benificiaire.setTelephone(benificiaireDetails.getTelephone());
		benificiaire.setEmail(benificiaireDetails.getEmail());
		
		return benificiaireRepository.save(benificiaire);
	}
	
	public void deleteBenificiaire(Long id) {
		benificiaireRepository.deleteById(id);
	}
	
	public Benificiaire findById(Long id) {
		return benificiaireRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Benificiaire not found with id: " + id));
	}
}