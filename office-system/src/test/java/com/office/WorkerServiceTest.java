package com.office;

import com.office.model.Worker;
import com.office.repository.WorkerRepository;
import com.office.service.WorkerService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WorkerServiceTest {

    @Mock WorkerRepository repo;
    @InjectMocks WorkerService service;

    private Worker makeWorker(Long id, String name, double salary) {
        Worker w = new Worker();
        w.setId(id);
        w.setName(name);
        w.setSalary(salary);
        w.setBonus(0);
        w.setPosition("REGULAR");
        w.setType("REGULAR");
        return w;
    }

    @Test
    void getById_returnsWorker() {
        Worker w = makeWorker(1L, "Alice", 5000);
        when(repo.findById(1L)).thenReturn(Optional.of(w));
        assertThat(service.getById(1L).getName()).isEqualTo("Alice");
    }

    @Test
    void getById_notFound_throws() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.getById(99L))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void create_negativeSalary_clampsToZero() {
        Worker w = makeWorker(null, "Bob", -100);
        when(repo.save(any())).thenAnswer(i -> i.getArgument(0));
        Worker saved = service.create(w);
        assertThat(saved.getSalary()).isZero();
    }

    @Test
    void statistics_calculatesAverage() {
        Worker w1 = makeWorker(1L, "A", 4000);
        Worker w2 = makeWorker(2L, "B", 6000);
        when(repo.findAll()).thenReturn(List.of(w1, w2));
        Map<String, Object> stats = service.getStatistics();
        assertThat((double) stats.get("averageSalary")).isEqualTo(5000.0);
        assertThat((double) stats.get("totalPayroll")).isEqualTo(10000.0);
    }
}
