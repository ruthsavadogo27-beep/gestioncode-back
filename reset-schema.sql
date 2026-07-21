-- Reset du schema PostgreSQL pour la base "gestioncode" apres l'inversion Direction/Structure
-- et la suppression de l'entite Region.
--
-- A executer toi-meme (psql, pgAdmin, DBeaver...) AVANT de relancer le backend.
-- Le backend est en ddl-auto=update : il ne renomme ni ne supprime jamais de colonnes/tables
-- existantes, donc sans ce reset les anciennes colonnes (structure_id sur agent, region_id/
-- ministere_id sur les tables direction/structure) resteraient orphelines a cote des nouvelles.
--
-- ATTENTION : ceci supprime TOUTES les donnees actuelles (ministeres, structures, directions,
-- agents, demandes, lettres, historiques, notifications, codes, bordereaux). Ne l'execute que
-- si ce sont des donnees de test jetables.

DROP SCHEMA public CASCADE;
CREATE SCHEMA public;

-- Redemarre ensuite le backend (./mvnw spring-boot:run) : Hibernate va recreer tout le schema
-- a partir des entites JPA a jour (ministere, structure, direction, agent, demande, code, lettre,
-- historique, notification, bordereau, demande_codes) -- sans la table "region".
