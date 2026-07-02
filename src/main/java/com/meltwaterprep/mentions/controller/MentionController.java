package com.meltwaterprep.mentions.controller;

import com.meltwaterprep.mentions.dto.CreateMentionRequest;
import com.meltwaterprep.mentions.model.Mention;
import com.meltwaterprep.mentions.service.MentionService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mentions")
public class MentionController {

    private final MentionService mentionService;

    public MentionController(MentionService mentionService) {
        this.mentionService = mentionService;
    }

    /** Ingest a new mention. Returns 201 with a Location header pointing at the resource. */
    @PostMapping
    public ResponseEntity<Mention> ingest(@Valid @RequestBody CreateMentionRequest request) {
        Mention created = mentionService.ingest(request);
        return ResponseEntity.created(URI.create("/api/mentions/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public Mention getById(@PathVariable String id) {
        return mentionService.getById(id);
    }

    /** Paginated query by brand, e.g. GET /api/mentions?brand=Meltwater&page=0&size=20 */
    @GetMapping
    public Page<Mention> findByBrand(@RequestParam String brand,
                                     @PageableDefault(size = 20) Pageable pageable) {
        return mentionService.findByBrand(brand, pageable);
    }

    @GetMapping("/count")
    public Map<String, Object> countForBrand(@RequestParam String brand) {
        return Map.of("brand", brand, "count", mentionService.countForBrand(brand));
    }
}
