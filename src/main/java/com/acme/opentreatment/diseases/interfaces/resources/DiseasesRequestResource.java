package com.acme.opentreatment.diseases.interfaces.resources;

import com.acme.opentreatment.diseases.domain.model.aggregates.valueObjects.*;

public record DiseasesRequestResource(
        String diseaseName,
        Category category,
        CausativeAgentId causativeAgentId,
        CommonSymptomsId commonSymptomsId,
        TransmissionMethodId transmissionMethodId,
        String preventionMethods,
        float mortalityRatePercent,
        int incidenceRatePer100k
) {
}
