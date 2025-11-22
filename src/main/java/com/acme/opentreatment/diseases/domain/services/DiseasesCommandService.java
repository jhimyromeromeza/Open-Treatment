package com.acme.opentreatment.diseases.domain.services;

import com.acme.opentreatment.diseases.domain.commands.CreateDiseasesCommand;
import com.acme.opentreatment.diseases.domain.model.aggregates.Diseases;

import java.util.Optional;


public interface DiseasesCommandService {
    Optional<Diseases> handle(CreateDiseasesCommand diseasesCommand);
}
