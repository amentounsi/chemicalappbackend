package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.fournisseur;

public interface Fournisseurrepository extends JpaRepository<fournisseur, Long>  {

}

