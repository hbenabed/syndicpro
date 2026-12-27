package com.example.syndicbackend.personne.repository;

import com.example.syndicbackend.personne.entity.Personne;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PersonneRepository extends JpaRepository<Personne,Long> {
    List<Personne> findByOrganisationId(Long organisationId);

    Optional<Personne> findByCin(String cin);

    boolean existsByCin(String cin);
}
