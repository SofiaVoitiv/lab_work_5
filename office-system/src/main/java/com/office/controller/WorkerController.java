package com.office.controller;

import com.office.model.Worker;
import com.office.service.WorkerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/workers")
@RequiredArgsConstructor
@Tag(name = "Workers", description = "Manage office workers")
@SecurityRequirement(name = "Bearer Auth")
public class WorkerController {

    private final WorkerService service;

    @Operation(summary = "Get all workers")
    @GetMapping
    public List<Worker> getAll() {
        return service.getAll();
    }

    @Operation(summary = "Get worker by ID")
    @GetMapping("/{id}")
    public Worker getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @Operation(summary = "Create a worker (type: MANAGER | REGULAR)")
    @PostMapping
    public ResponseEntity<Worker> create(@Valid @RequestBody Worker worker) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(worker));
    }

    @Operation(summary = "Update a worker")
    @PutMapping("/{id}")
    public Worker update(@PathVariable Long id, @Valid @RequestBody Worker worker) {
        return service.update(id, worker);
    }

    @Operation(summary = "Delete a worker")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Get workers sorted by salary (desc)")
    @GetMapping("/sorted")
    public List<Worker> sortedBySalary() {
        return service.getSortedBySalary();
    }

    @Operation(summary = "Payroll statistics")
    @GetMapping("/statistics")
    public Map<String, Object> statistics() {
        return service.getStatistics();
    }
}
