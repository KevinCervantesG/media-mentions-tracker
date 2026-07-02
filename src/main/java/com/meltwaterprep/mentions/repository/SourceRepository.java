package com.meltwaterprep.mentions.repository;

import com.meltwaterprep.mentions.model.Source;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** JPA repository for {@link Source} reference data, backed by MySQL. */
public interface SourceRepository extends JpaRepository<Source, Long> {

    Optional<Source> findByName(String name);

    boolean existsByName(String name);
}
