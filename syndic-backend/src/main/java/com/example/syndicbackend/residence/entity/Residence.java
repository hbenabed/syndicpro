package com.example.syndicbackend.residence.entity;
import com.example.syndicbackend.common.enums.Status ;
import com.example.syndicbackend.organisation.entity.Organisation;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(
        name = "residence",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_residence_organisation_nom",
                        columnNames = {"id_organisation", "nom"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Residence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_residence")
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_organisation", nullable = false)
    private Organisation organisation;

    @NotBlank
    @Size(max = 150)
    @Column(nullable = false, length = 150)
    private String nom;

    @Size(max = 255)
    private String adresse;

    @Size(max = 100)
    private String ville;

    @Size(max = 30)
    private String telephone;

    @Column(name = "date_prise_charge")
    private LocalDate datePriseCharge;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private Status statut = Status.ACTIVE;

    @Column(name = "created_at", insertable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private Instant updatedAt;
}