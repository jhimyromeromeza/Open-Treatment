package com.acme.opentreatment.diseases.infrastructure.persistence.jpa;

import com.acme.opentreatment.diseases.domain.model.aggregates.Diseases;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiseasesRepository extends JpaRepository<Diseases, Long> {

}
