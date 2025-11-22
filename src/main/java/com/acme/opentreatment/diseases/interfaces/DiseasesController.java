package com.acme.opentreatment.diseases.interfaces;

import com.acme.opentreatment.diseases.application.command.DiseasesCommandServiceImpl;
import com.acme.opentreatment.diseases.domain.commands.CreateDiseasesCommand;
import com.acme.opentreatment.diseases.domain.model.aggregates.valueObjects.DiagnosisId;
import com.acme.opentreatment.diseases.interfaces.assembler.DiseasesResponseFromEntityAssembler;
import com.acme.opentreatment.diseases.interfaces.resources.DiseasesRequestResource;
import com.acme.opentreatment.diseases.interfaces.resources.DiseasesResponseResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/treatments/{diagnosisId}/diseases", produces = APPLICATION_JSON_VALUE)
public class DiseasesController {

    private final DiseasesCommandServiceImpl diseasesCommandServiceImpl;

    public DiseasesController(DiseasesCommandServiceImpl diseasesCommandServiceImpl) {
        this.diseasesCommandServiceImpl = diseasesCommandServiceImpl;
    }

    @PostMapping
    public ResponseEntity<DiseasesResponseResource> createDisease(@PathVariable Long diagnosisId, @RequestBody DiseasesRequestResource diseasesRequestResource) {
        DiagnosisId diagnosisIdValue = new DiagnosisId(diagnosisId);
        var newCreateDisease = new CreateDiseasesCommand(
                diseasesRequestResource.diseaseName(),
                diseasesRequestResource.category(),
                diseasesRequestResource.causativeAgentId(),
                diseasesRequestResource.commonSymptomsId(),
                diseasesRequestResource.transmissionMethodId(),
                diseasesRequestResource.preventionMethods(),
                diagnosisIdValue,
                diseasesRequestResource.mortalityRatePercent(),
                diseasesRequestResource.incidenceRatePer100k()
        );
        var disease = diseasesCommandServiceImpl.handle(newCreateDisease);
        return disease.map((value) -> ResponseEntity.ok(DiseasesResponseFromEntityAssembler.toDiseasesResponseFromEntity(value)))
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }
}
