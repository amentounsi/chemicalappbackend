package com.example.demo.entities;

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
import java.time.LocalDate;

@Entity 
@Data 
@AllArgsConstructor 
@NoArgsConstructor
@Table(name = "demandes")
public class Demande {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String numeroDemande;
	private LocalDate dateDemande;
	private Integer quantite;
	private String statut; // "EN_ATTENTE", "APPROUVEE", "REJETEE", "LIVREE"
	private String motif; // Reason for the request
	private String commentaire; // Additional notes
	private LocalDate dateLivraisonSouhaitee; // Desired delivery date
	
	@ManyToOne
	@JoinColumn(name = "produit_id")
	private Produit produit;
	
	@ManyToOne
	@JoinColumn(name = "benificiaire_id")
	private Benificiaire benificiaire;
}
