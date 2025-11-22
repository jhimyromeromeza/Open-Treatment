package com.acme.opentreatment.diseases.domain.commands;

import com.acme.opentreatment.diseases.domain.model.aggregates.valueObjects.*;

public record CreateDiseasesCommand(
        String diseaseName,
        Category category,
        CausativeAgentId causativeAgentId,
        CommonSymptomsId commonSymptomsId,
        TransmissionMethodId transmissionMethodId,
        String preventionMethods,
        DiagnosisId diagnosisId,
        float mortalityRatePercent,
        int incidenceRatePer100k
) {
}
