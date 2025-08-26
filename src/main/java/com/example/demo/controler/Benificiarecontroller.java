package com.example.demo.controler;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Benificiaire;
import com.example.demo.service.Benificiaireservice;

@RestController
@RequestMapping("/benificiaires")
@CrossOrigin(origins = "http://localhost:4200")
public class Benificiarecontroller {
	
	public Benificiarecontroller(Benificiaireservice benificiaireService) {
		super();
		this.benificiaireService = benificiaireService;
	}

	private Benificiaireservice benificiaireService;

	@GetMapping
    public List<Benificiaire> findallbenificiaires() {
        return benificiaireService.findAll();
    }
	
	@PostMapping("/ajouter")
	public Benificiaire ajouterBenificiaire(@RequestBody Benificiaire benificiaire ) {
		return benificiaireService.ajouterBenificiaire(benificiaire);
	}
	
	@PutMapping("/{id}")
	public Benificiaire updateBenificiaire(@PathVariable Long id, @RequestBody Benificiaire benificiaire) {
		return benificiaireService.updateBenificiaire(id, benificiaire);
	}
	
	@DeleteMapping("/{id}")
	public void deleteBenificiaire(@PathVariable Long id) {
		benificiaireService.deleteBenificiaire(id);
	}
	
	@GetMapping("/{id}")
	public Benificiaire getBenificiaireById(@PathVariable Long id) {
		return benificiaireService.findById(id);
	}
}