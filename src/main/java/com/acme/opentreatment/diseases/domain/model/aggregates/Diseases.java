package com.acme.opentreatment.diseases.domain.model.aggregates;

import com.acme.opentreatment.diseases.domain.commands.CreateDiseasesCommand;
import com.acme.opentreatment.diseases.domain.model.aggregates.valueObjects.*;
import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.concurrent.LinkedBlockingQueue;

@Entity
@EntityListeners(AuditingEntityListener.class)
public class Diseases {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private long id;

    @Getter
    String diseaseName;

    @Getter
    Category category;

    @Embedded
    @Getter
    CausativeAgentId causativeAgentId;

    @Embedded
    @Getter
    CommonSymptomsId commonSymptomsId;

    @Embedded
    @Getter
    TransmissionMethodId transmissionMethodId;

    @Getter
    String preventionMethods;

    @Embedded
    @Getter
    DiagnosisId diagnosisId;

    @Getter
    float mortalityRatePercent;

    @Getter
    int incidenceRatePer100k;

    protected Diseases() {

    }

    public Diseases(CreateDiseasesCommand diseasesCommand) {
        this.diseaseName = diseasesCommand.diseaseName();
        this.category = diseasesCommand.category();
        this.causativeAgentId = diseasesCommand.causativeAgentId();
        this.commonSymptomsId = diseasesCommand.commonSymptomsId();
        this.transmissionMethodId = diseasesCommand.transmissionMethodId();
        this.preventionMethods = diseasesCommand.preventionMethods();
        this.diagnosisId = diseasesCommand.diagnosisId();
        this.mortalityRatePercent = diseasesCommand.mortalityRatePercent();
        this.incidenceRatePer100k = diseasesCommand.incidenceRatePer100k();
    }

}
