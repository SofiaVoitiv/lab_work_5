package com.office.repository;

import com.office.model.Worker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WorkerRepository extends JpaRepository<Worker, Long> {
    List<Worker> findAllByOrderBySalaryDesc();
    List<Worker> findByType(String type);
}
