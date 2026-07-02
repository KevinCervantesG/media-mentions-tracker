package com.meltwaterprep.mentions.repository;

import com.meltwaterprep.mentions.model.Mention;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

/** MongoDB repository for high-volume {@link Mention} documents. */
public interface MentionRepository extends MongoRepository<Mention, String> {

    Page<Mention> findByBrandIgnoreCase(String brand, Pageable pageable);

    Page<Mention> findBySentiment(String sentiment, Pageable pageable);

    long countByBrandIgnoreCase(String brand);
}
