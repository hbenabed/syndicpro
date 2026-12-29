
-- ============================================================
-- V2 - DONNEES DE REFERENCE
-- ============================================================

INSERT INTO role (code, libelle, description)
VALUES
    (
        'ADMIN_PLATEFORME',
        'Administrateur plateforme',
        'Administration globale de la plateforme'
    ),
    (
        'ADMIN_SYNDIC',
        'Administrateur syndic',
        'Administration de son organisation'
    ),
    (
        'GESTIONNAIRE',
        'Gestionnaire',
        'Gestion des residences et des activites du syndic'
    ),
    (
        'AGENT_FINANCIER',
        'Agent financier',
        'Gestion des operations financieres'
    ),
    (
        'COPROPRIETAIRE',
        'Coproprietaire',
        'Acces aux informations de sa copropriete'
    );
