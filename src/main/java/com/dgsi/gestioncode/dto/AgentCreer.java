package com.dgsi.gestioncode.dto;

import com.dgsi.gestioncode.model.Role;

public class AgentCreer {
        private String nom;
        private String prenom;
        private String matricule;
        private String fonction;
        private String email;
        private String motDePasse;
        private Role role;
        private Long directionId;

        public String getNom() { return nom; }
        public void setNom(String nom) { this.nom = nom; }
        public String getPrenom() { return prenom; }
        public void setPrenom(String prenom) { this.prenom = prenom; }
        public String getMatricule() { return matricule; }
        public void setMatricule(String matricule) { this.matricule = matricule; }
        public String getFonction() { return fonction; }
        public void setFonction(String fonction) { this.fonction = fonction; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getMotDePasse() { return motDePasse; }
        public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
        public Role getRole() { return role; }
        public void setRole(Role role) { this.role = role; }
        public Long getDirectionId() { return directionId; }
        public void setDirectionId(Long directionId) { this.directionId = directionId; }
}