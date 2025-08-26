package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entities.Demande;

@Repository
public interface Demanderepository extends JpaRepository<Demande, Long> {
}