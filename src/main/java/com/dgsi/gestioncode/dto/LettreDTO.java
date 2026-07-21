package com.dgsi.gestioncode.dto;

import java.util.List;

public class LettreDTO {
    private Long demandeId;
    private String numéroLettre;
    private Long chefId;
    private List<Long> codeIds;
    private String reference;
    private String objet;
    private String contenu;

    public Long getDemandeId() { return demandeId; }
    public void setDemandeId(Long demandeId) { this.demandeId = demandeId; }
    public String getNumeroLettre() { return numéroLettre; }
    public void setNumeroLettre(String numeroLettre) { this.numéroLettre = numéroLettre; }
    public Long getChefId() { return chefId; }
    public void setChefId(Long chefId) { this.chefId = chefId; }
    public List<Long> getCodeIds() { return codeIds; }
    public void setCodeIds(List<Long> codeIds) { this.codeIds = codeIds; }
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
    public String getObjet() { return objet; }
    public void setObjet(String objet) { this.objet = objet; }
    public String getContenu() { return contenu; }
    public void setContenu(String contenu) { this.contenu = contenu; }
}