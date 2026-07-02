package com.meltwaterprep.mentions.controller;

import com.meltwaterprep.mentions.dto.CreateSourceRequest;
import com.meltwaterprep.mentions.model.Source;
import com.meltwaterprep.mentions.service.SourceService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sources")
public class SourceController {

    private final SourceService sourceService;

    public SourceController(SourceService sourceService) {
        this.sourceService = sourceService;
    }

    @PostMapping
    public ResponseEntity<Source> create(@Valid @RequestBody CreateSourceRequest request) {
        Source created = sourceService.create(request);
        return ResponseEntity.created(URI.create("/api/sources/" + created.getId())).body(created);
    }

    @GetMapping
    public List<Source> findAll() {
        return sourceService.findAll();
    }

    @GetMapping("/{id}")
    public Source getById(@PathVariable Long id) {
        return sourceService.getById(id);
    }
}
