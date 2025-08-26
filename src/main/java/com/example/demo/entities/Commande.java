package com.example.demo.entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "commandes")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Commande {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String numeroCommande;
	private LocalDate dateCommande;
	private Integer quantite;
	private String statut; // EN_ATTENTE, CONFIRMEE, LIVREE, ANNULEE
	private String commentaire;
	private Double prixUnitaire;
	private Double prixTotal;

	@ManyToOne
	@JoinColumn(name = "produit_id")
	private Produit produit;

	@ManyToOne
	@JoinColumn(name = "fournisseur_id")
	private fournisseur fournisseur;
}


