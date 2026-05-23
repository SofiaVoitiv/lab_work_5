package com.office.service;

import com.office.model.Worker;
import com.office.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class WorkerService {

    private final WorkerRepository repo;

    public List<Worker> getAll() {
        return repo.findAll();
    }

    public Worker getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Worker not found: " + id));
    }

    public Worker create(Worker worker) {
        if (worker.getSalary() < 0) worker.setSalary(0);
        if (worker.getBonus() < 0) worker.setBonus(0);
        Worker saved = repo.save(worker);
        log.info("Created worker id={} name='{}' type={}", saved.getId(), saved.getName(), saved.getType());
        return saved;
    }

    public Worker update(Long id, Worker incoming) {
        Worker existing = getById(id);
        existing.setName(incoming.getName());
        existing.setSalary(incoming.getSalary());
        existing.setBonus(incoming.getBonus());
        Worker saved = repo.save(existing);
        log.info("Updated worker id={}", id);
        return saved;
    }

    public void delete(Long id) {
        repo.deleteById(id);
        log.info("Deleted worker id={}", id);
    }

    public List<Worker> getSortedBySalary() {
        return repo.findAllByOrderBySalaryDesc();
    }

    public Map<String, Object> getStatistics() {
        List<Worker> all = repo.findAll();
        double total = all.stream().mapToDouble(Worker::calcSalary).sum();
        double avg = all.isEmpty() ? 0 : total / all.size();
        return Map.of(
                "count", all.size(),
                "totalPayroll", total,
                "averageSalary", avg
        );
    }
}
