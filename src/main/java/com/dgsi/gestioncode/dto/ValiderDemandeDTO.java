package com.dgsi.gestioncode.dto;

public class ValiderDemandeDTO {
    private Long validateurId;
    private String commentaire;

    public Long getValidateurId() { return validateurId; }
    public void setValidateurId(Long validateurId) { this.validateurId = validateurId; }
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
}