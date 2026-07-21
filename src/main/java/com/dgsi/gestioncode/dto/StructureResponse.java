package com.dgsi.gestioncode.dto;

import com.dgsi.gestioncode.model.Structure;

public class StructureResponse {

    private Long id;
    private String denomination;
    private String sigle;
    private String region;
    private Long ministereId;
    private String ministereDenomination;

    public StructureResponse(Structure structure) {
        this.id = structure.getId();
        this.denomination = structure.getDenomination();
        this.sigle = structure.getSigle();
        this.region = structure.getRegion();
        if (structure.getMinistere() != null) {
            this.ministereId = structure.getMinistere().getId();
            this.ministereDenomination = structure.getMinistere().getDenomination();
        }
    }

    public Long getId() { return id; }
    public String getDenomination() { return denomination; }
    public String getSigle() { return sigle; }
    public String getRegion() { return region; }
    public Long getMinistereId() { return ministereId; }
    public String getMinistereDenomination() { return ministereDenomination; }
}
