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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Commande;
import com.example.demo.service.Commandeservice;

@RestController
@RequestMapping("/commandes")
@CrossOrigin(origins = "http://localhost:4200")
public class Commandecontroller {

	public Commandecontroller(Commandeservice commandeService) {
		super();
		this.commandeService = commandeService;
	}

	private Commandeservice commandeService;

	@GetMapping
	public List<Commande> findAll() {
		return commandeService.findAll();
	}

	@PostMapping("/ajouter")
	public Commande ajouter(@RequestBody Commande commande) {
		return commandeService.ajouterCommande(commande);
	}

	@PutMapping("/{id}")
	public Commande update(@PathVariable Long id, @RequestBody Commande commande) {
		return commandeService.updateCommande(id, commande);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		commandeService.deleteCommande(id);
	}

	@GetMapping("/{id}")
	public Commande getById(@PathVariable Long id) {
		return commandeService.findById(id);
	}

	@PutMapping("/{id}/statut")
	public Commande updateStatut(@PathVariable Long id, @RequestParam("statut") String statut) {
		return commandeService.updateStatut(id, statut);
	}
}


