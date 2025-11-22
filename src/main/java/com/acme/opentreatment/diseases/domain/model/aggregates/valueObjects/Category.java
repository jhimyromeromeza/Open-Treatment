package com.acme.opentreatment.diseases.domain.model.aggregates.valueObjects;

public enum Category {
    INFECTIOUS(1, "INFECTIOUS"),
    CARDIOVASCULAR(2, "CARDIOVASCULAR"),
    GASTROINTESTINAL(3, "GASTROINTESTINAL"),
    MUSCULOSKELETAL(4, "MUSCULOSKELETAL"),
    NEUROLOGICAL(5, "NEUROLOGICAL"),
    RESPIRATORY(6, "RESPIRATORY"),
    MENTAL(7, "MENTAL"),
    IMMUNE(8, "IMMUNE");

    private final int id;
    private final String name;

    Category(int id, String name) {
        this.id = id;
        this.name = name;
    }
}
