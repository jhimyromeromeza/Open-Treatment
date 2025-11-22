package com.acme.opentreatment.diseases.interfaces.assembler;

import com.acme.opentreatment.diseases.domain.model.aggregates.Diseases;
import com.acme.opentreatment.diseases.interfaces.resources.DiseasesResponseResource;

public class DiseasesResponseFromEntityAssembler {

    public static DiseasesResponseResource toDiseasesResponseFromEntity(Diseases entity) {
        return new DiseasesResponseResource(
                entity.getId(),
                entity.getDiseaseName(),
                entity.getCategory().name(),
                entity.getCausativeAgentId(),
                entity.getCommonSymptomsId(),
                entity.getTransmissionMethodId(),
                entity.getPreventionMethods(),
                entity.getDiagnosisId(),
                entity.getMortalityRatePercent(),
                entity.getIncidenceRatePer100k()
        );
    }
}
