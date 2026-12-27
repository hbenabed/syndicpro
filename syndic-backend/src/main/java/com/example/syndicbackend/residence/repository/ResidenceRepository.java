package com.example.syndicbackend.residence.repository;

import com.example.syndicbackend.residence.entity.Residence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResidenceRepository extends JpaRepository<Residence,Long> {
    List<Residence> findByOrganisationId(Long organisationId);

    boolean existsByOrganisationIdAndNom(
            Long organisationId,
            String nom
    );
}
