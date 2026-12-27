package com.example.syndicbackend.personne.entity;

import com.example.syndicbackend.common.enums.TypePersonne;
import com.example.syndicbackend.organisation.entity.Organisation;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "personne")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Personne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_personne")
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_organisation", nullable = false)
    private Organisation organisation;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "type_personne", nullable = false, length = 10)
    private TypePersonne typePersonne;

    @NotBlank
    @Size(max = 150)
    @Column(name = "nom_raison_sociale", nullable = false)
    private String nomRaisonSociale;

    @Size(max = 100)
    private String prenom;

    @Size(max = 30)
    private String cin;

    @NotBlank
    @Size(max = 30)
    @Column(nullable = false, length = 30)
    private String telephone;

    @Email
    @Size(max = 150)
    private String email;

    @Size(max = 255)
    private String adresse;

    @Column(name = "created_at", insertable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private Instant updatedAt;
}