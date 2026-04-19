package it.tn.mat.catalogo.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import it.tn.mat.catalogo.domain.Paperella;

public interface PaperellaRepository extends JpaRepository<Paperella, UUID> {
    
}
