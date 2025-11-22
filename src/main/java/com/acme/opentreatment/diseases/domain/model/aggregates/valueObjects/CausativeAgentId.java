package com.acme.opentreatment.diseases.domain.model.aggregates.valueObjects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record CausativeAgentId(@Column(name = "causative_agent_id") @JsonValue Long id) {

    @JsonCreator
    public CausativeAgentId {
        if(id == null) {
            throw new IllegalArgumentException("id can't by null");
        }
        if(id <= 0) {
            throw new IllegalArgumentException("id can't by must or equal to cero");
        }
    }
}
