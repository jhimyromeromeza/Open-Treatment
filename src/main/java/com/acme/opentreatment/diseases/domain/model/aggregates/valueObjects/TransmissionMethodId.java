package com.acme.opentreatment.diseases.domain.model.aggregates.valueObjects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record TransmissionMethodId(@Column(name = "transmission_method_id") @JsonValue Long id) {

    @JsonCreator
    public TransmissionMethodId {
        if(id == null) {
            throw new IllegalArgumentException("Id can't by null");
        }
        if(id <= 0){
            throw new IllegalArgumentException("Id can't by must o equal to cero");
        }
    }
}
