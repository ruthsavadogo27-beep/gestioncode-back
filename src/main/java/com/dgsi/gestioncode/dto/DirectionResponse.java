package com.dgsi.gestioncode.dto;

import com.dgsi.gestioncode.model.Direction;

public class DirectionResponse {

        private Long id;
        private String denomination;
        private String sigle;
        private Long structureId;
        private String structureDenomination;

        public DirectionResponse(Direction direction) {
            this.id = direction.getId();
            this.denomination = direction.getDenomination();
            this.sigle = direction.getSigle();
            if (direction.getStructure() != null) {
                this.structureId = direction.getStructure().getId();
                this.structureDenomination = direction.getStructure().getDenomination();
            }
        }

        public Long getId() { return id; }
        public String getDenomination() { return denomination; }
        public String getSigle() { return sigle; }
        public Long getStructureId() { return structureId; }
        public String getStructureDenomination() { return structureDenomination; }
}
