package com.office.controller;

import com.office.model.Document;
import com.office.service.DocumentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
@Tag(name = "Documents", description = "Manage reports and contracts")
@SecurityRequirement(name = "Bearer Auth")
public class DocumentController {

    private final DocumentService service;

    @Operation(summary = "Get all documents")
    @GetMapping
    public List<Document> getAll() {
        return service.getAll();
    }

    @Operation(summary = "Get document by ID")
    @GetMapping("/{id}")
    public Document getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @Operation(summary = "Create a document (type: REPORT | CONTRACT)")
    @PostMapping
    public ResponseEntity<Document> create(@Valid @RequestBody Document document) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(document));
    }

    @Operation(summary = "Update a document")
    @PutMapping("/{id}")
    public Document update(@PathVariable Long id, @Valid @RequestBody Document document) {
        return service.update(id, document);
    }

    @Operation(summary = "Delete a document")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
