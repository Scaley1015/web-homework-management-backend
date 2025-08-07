package com.example.backend.repository;

import com.example.backend.entity.ClassName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClassNameRepository extends JpaRepository<ClassName, Long> {
    List<ClassName> findByNameContaining(String name);
}
