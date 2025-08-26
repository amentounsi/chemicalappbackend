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

import com.example.demo.entities.Demande;
import com.example.demo.service.Demandeservice;

@RestController
@RequestMapping("/demandes")
@CrossOrigin(origins = "http://localhost:4200")  // autoriser Angular
public class Demandecontroller {
	
	public Demandecontroller(Demandeservice demandeService) {
		super();
		this.demandeService = demandeService;
	}

	private Demandeservice demandeService;

	@GetMapping
    public List<Demande> findalldemandes() {
        return demandeService.findAll();
    }
	
	@PostMapping("/ajouter")
	public Demande ajouterDemande(@RequestBody Demande demande ) {
		return demandeService.ajouterDemande(demande);
	}
	
	@PutMapping("/{id}")
	public Demande updateDemande(@PathVariable Long id, @RequestBody Demande demande) {
		return demandeService.updateDemande(id, demande);
	}

	@PutMapping("/{id}/statut")
	public Demande updateDemandeStatut(@PathVariable Long id, @RequestParam("statut") String statut) {
		return demandeService.updateStatut(id, statut);
	}
	
	@DeleteMapping("/{id}")
	public void deleteDemande(@PathVariable Long id) {
		demandeService.deleteDemande(id);
	}
	
	@GetMapping("/{id}")
	public Demande getDemandeById(@PathVariable Long id) {
		return demandeService.findById(id);
	}
}
