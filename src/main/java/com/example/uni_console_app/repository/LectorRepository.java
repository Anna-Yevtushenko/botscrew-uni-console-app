package com.example.uni_console_app.repository;

import com.example.uni_console_app.domain.Lector;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LectorRepository extends JpaRepository<Lector,Long> {
    List<Lector> findByNameContainingIgnoreCase(String name);
}
