-- ============================================================
-- 1. ORGANISATION
-- ============================================================

CREATE TABLE organisation (
                              id_organisation BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                              nom             VARCHAR(150) NOT NULL,
                              adresse         VARCHAR(255),
                              ville           VARCHAR(100),
                              telephone       VARCHAR(30),
                              email           VARCHAR(150),
                              statut VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
                              CONSTRAINT chk_organisation_statut
                                  CHECK (statut IN ('ACTIVE', 'INACTIVE')),
                              created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
                              updated_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- ============================================================
-- 2. ROLE
-- ============================================================

CREATE TABLE role (
                      id_role     BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                      code        VARCHAR(40) NOT NULL UNIQUE,
                      libelle     VARCHAR(100) NOT NULL,
                      description TEXT,
                      actif       BOOLEAN NOT NULL DEFAULT TRUE,
                      created_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
                      updated_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- ============================================================
-- 3. PERSONNE
-- ============================================================

CREATE TABLE personne (
                          id_personne        BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          id_organisation   BIGINT NOT NULL
                              REFERENCES organisation(id_organisation),
                          type_personne      VARCHAR(10) NOT NULL,
                          nom_raison_sociale VARCHAR(150) NOT NULL,
                          prenom             VARCHAR(100),
                          cin                VARCHAR(30),
                          telephone          VARCHAR(30) NOT NULL,
                          email              VARCHAR(150),
                          adresse            VARCHAR(255),
                          created_at         TIMESTAMPTZ NOT NULL DEFAULT now(),
                          updated_at         TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- ============================================================
-- 4. UTILISATEUR
-- ============================================================

CREATE TABLE utilisateur (
                             id_utilisateur BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

                             id_organisation BIGINT
                                 REFERENCES organisation(id_organisation),

                             id_role BIGINT NOT NULL
                                 REFERENCES role(id_role),

                             id_personne BIGINT UNIQUE
                                 REFERENCES personne(id_personne),

                             nom               VARCHAR(100) NOT NULL,
                             prenom            VARCHAR(100) NOT NULL,
                             email             VARCHAR(150) NOT NULL,
                             mot_de_passe_hash VARCHAR(255) NOT NULL,

                             derniere_connexion TIMESTAMPTZ,
                             statut VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
                             CONSTRAINT chk_utilisateur_statut
                                 CHECK (statut IN ('ACTIVE', 'INACTIVE')),
                             created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
                             updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE UNIQUE INDEX uk_utilisateur_email
    ON utilisateur (LOWER(email));

-- ============================================================
-- 5. RESIDENCE
-- ============================================================

CREATE TABLE residence (
                           id_residence BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

                           id_organisation BIGINT NOT NULL
                               REFERENCES organisation(id_organisation),

                           nom               VARCHAR(150) NOT NULL,
                           adresse           VARCHAR(255),
                           ville             VARCHAR(100),
                           telephone         VARCHAR(30),
                           date_prise_charge DATE,
                           statut VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
                           CONSTRAINT chk_residence_statut
                               CHECK (statut IN ('ACTIVE', 'INACTIVE')),
                           created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
                           updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),

                           CONSTRAINT uk_residence_organisation_nom
                               UNIQUE (id_organisation, nom)
);
