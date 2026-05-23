package com.office.controller;

import com.office.model.Meeting;
import com.office.service.MeetingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meetings")
@RequiredArgsConstructor
@Tag(name = "Meetings", description = "Schedule and manage meetings")
@SecurityRequirement(name = "Bearer Auth")
public class MeetingController {

    private final MeetingService service;

    @Operation(summary = "Get all meetings")
    @GetMapping
    public List<Meeting> getAll() {
        return service.getAll();
    }

    @Operation(summary = "Get meeting by ID")
    @GetMapping("/{id}")
    public Meeting getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @Operation(summary = "Create a meeting")
    @PostMapping
    public ResponseEntity<Meeting> create(@Valid @RequestBody Meeting meeting) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(meeting));
    }

    @Operation(summary = "Add a participant to a meeting")
    @PostMapping("/{meetingId}/participants/{workerId}")
    public Meeting addParticipant(@PathVariable Long meetingId,
                                  @PathVariable Long workerId) {
        return service.addParticipant(meetingId, workerId);
    }

    @Operation(summary = "Delete a meeting")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
