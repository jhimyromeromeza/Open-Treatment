package com.acme.opentreatment.diseases.interfaces.resources;

import com.acme.opentreatment.diseases.domain.model.aggregates.valueObjects.*;

public record DiseasesResponseResource(
        Long id,
        String diseaseName,
        String category,
        CausativeAgentId causativeAgentId,
        CommonSymptomsId commonSymptomsId,
        TransmissionMethodId transmissionMethodId,
        String preventionMethods,
        DiagnosisId diagnosisId,
        float mortalityRatePercent,
        int incidenceRatePer100k
) {
}
