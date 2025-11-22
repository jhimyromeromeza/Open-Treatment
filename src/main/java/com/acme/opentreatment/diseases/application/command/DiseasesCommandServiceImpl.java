package com.acme.opentreatment.diseases.application.command;

import com.acme.opentreatment.diseases.domain.commands.CreateDiseasesCommand;
import com.acme.opentreatment.diseases.domain.model.aggregates.Diseases;
import com.acme.opentreatment.diseases.domain.services.DiseasesCommandService;
import com.acme.opentreatment.diseases.infrastructure.persistence.jpa.DiseasesRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DiseasesCommandServiceImpl implements DiseasesCommandService {

    private final DiseasesRepository diseasesRepository;
    public DiseasesCommandServiceImpl(DiseasesRepository diseasesRepository) {
        this.diseasesRepository = diseasesRepository;
    }

    @Override
    public Optional<Diseases> handle(CreateDiseasesCommand diseasesCommand) {
        var newDiseases = new Diseases(diseasesCommand);
        var saveDiseases = diseasesRepository.save(newDiseases);
        return Optional.of(saveDiseases);
    }
}
