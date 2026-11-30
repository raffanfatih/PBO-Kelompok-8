package com.kostify.backend.repository;

import com.kostify.backend.entity.Keluhan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KeluhanRepository extends JpaRepository<Keluhan, String> {
}