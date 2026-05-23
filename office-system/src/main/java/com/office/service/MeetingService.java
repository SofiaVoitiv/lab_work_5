package com.office.service;

import com.office.model.*;
import com.office.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class MeetingService {

    private final MeetingRepository meetingRepo;
    private final WorkerRepository workerRepo;

    public List<Meeting> getAll() {
        return meetingRepo.findAll();
    }

    public Meeting getById(Long id) {
        return meetingRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Meeting not found: " + id));
    }

    public Meeting create(Meeting meeting) {
        Meeting saved = meetingRepo.save(meeting);
        log.info("Created meeting id={} title='{}'", saved.getId(), saved.getTitle());
        return saved;
    }

    public Meeting addParticipant(Long meetingId, Long workerId) {
        Meeting meeting = getById(meetingId);
        Worker worker = workerRepo.findById(workerId)
                .orElseThrow(() -> new IllegalArgumentException("Worker not found: " + workerId));
        meeting.getParticipants().add(worker);
        log.info("Added worker id={} to meeting id={}", workerId, meetingId);
        return meetingRepo.save(meeting);
    }

    public void delete(Long id) {
        meetingRepo.deleteById(id);
        log.info("Deleted meeting id={}", id);
    }
}
