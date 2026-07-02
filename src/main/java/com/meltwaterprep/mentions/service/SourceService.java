package com.meltwaterprep.mentions.service;

import com.meltwaterprep.mentions.dto.CreateSourceRequest;
import com.meltwaterprep.mentions.exception.NotFoundException;
import com.meltwaterprep.mentions.model.Source;
import com.meltwaterprep.mentions.repository.SourceRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Business logic for the relational Source reference data (MySQL). */
@Service
public class SourceService {

    private final SourceRepository sourceRepository;

    public SourceService(SourceRepository sourceRepository) {
        this.sourceRepository = sourceRepository;
    }

    @Transactional
    public Source create(CreateSourceRequest request) {
        if (sourceRepository.existsByName(request.name())) {
            throw new IllegalArgumentException("Source already exists: " + request.name());
        }
        return sourceRepository.save(new Source(request.name(), request.type(), request.url()));
    }

    public List<Source> findAll() {
        return sourceRepository.findAll();
    }

    public Source getById(Long id) {
        return sourceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Source not found: " + id));
    }
}
