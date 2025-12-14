package com.cloudeagle.integrationbuilder.repository;

import com.cloudeagle.integrationbuilder.entity.ExternalApiConfig;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExternalApiConfigRepository
        extends JpaRepository<ExternalApiConfig, Long> {
}
