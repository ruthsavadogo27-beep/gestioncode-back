package com.dgsi.gestioncode.dto;

public class StructureDTO {
    private String denomination;
    private String sigle;
    private String region;
    private Long ministereId;

    public String getDenomination() { return denomination; }
    public void setDenomination(String denomination) { this.denomination = denomination; }
    public String getSigle() { return sigle; }
    public void setSigle(String sigle) { this.sigle = sigle; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public Long getMinistereId() { return ministereId; }
    public void setMinistereId(Long ministereId) { this.ministereId = ministereId; }
}
