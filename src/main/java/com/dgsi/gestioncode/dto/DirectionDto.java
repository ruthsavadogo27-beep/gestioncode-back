package com.dgsi.gestioncode.dto;

public class DirectionDto {
        private String denomination;
        private String sigle;
        private Long structureId;

        public String getDenomination() { return denomination; }
        public void setDenomination(String denomination) { this.denomination = denomination; }
        public String getSigle() { return sigle; }
        public void setSigle(String sigle) { this.sigle = sigle; }
        public Long getStructureId() { return structureId; }
        public void setStructureId(Long structureId) { this.structureId = structureId; }
}
