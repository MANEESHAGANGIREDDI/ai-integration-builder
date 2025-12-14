package com.cloudeagle.integrationbuilder.repository;

import com.cloudeagle.integrationbuilder.entity.TempUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TempUserRepository
        extends JpaRepository<TempUser, Long> {
}

