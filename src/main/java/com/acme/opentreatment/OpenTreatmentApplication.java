package com.acme.opentreatment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class OpenTreatmentApplication {

    public static void main(String[] args) {
        SpringApplication.run(OpenTreatmentApplication.class, args);
    }

}
