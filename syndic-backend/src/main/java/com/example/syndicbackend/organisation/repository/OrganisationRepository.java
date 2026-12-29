package com.example.syndicbackend.organisation.repository;

import com.example.syndicbackend.organisation.entity.Organisation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganisationRepository extends JpaRepository<Organisation, Long> {
}
