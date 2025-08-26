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

import com.example.demo.entities.fournisseur;
import com.example.demo.service.Fournisseurservice;

@RestController
@RequestMapping("/fournisseurs")
@CrossOrigin(origins = "http://localhost:4200")  // autoriser Angular
public class Fournisseurcontroller {
	
	public Fournisseurcontroller(Fournisseurservice fournisseurservice) {
		super();
		this.fournisseurService = fournisseurservice;
	}

	private Fournisseurservice fournisseurService;

	@GetMapping
    public List<fournisseur> findallfournisseurs() {
        return fournisseurService.findAll();
    }
	
	@PostMapping("/ajouter")
	public fournisseur ajouterFournisseur(@RequestBody fournisseur fournisseur ) {
		return fournisseurService.ajouterFournisseur(fournisseur);
	}
	
	@PutMapping("/{id}")
	public fournisseur updateFournisseur(@PathVariable Long id, @RequestBody fournisseur fournisseur) {
		return fournisseurService.updateFournisseur(id, fournisseur);
	}
	
	@DeleteMapping("/{id}")
	public void deleteFournisseur(@PathVariable Long id) {
		fournisseurService.deleteFournisseur(id);
	}
	
	@GetMapping("/{id}")
	public fournisseur getFournisseurById(@PathVariable Long id) {
		return fournisseurService.findById(id);
	}
}
