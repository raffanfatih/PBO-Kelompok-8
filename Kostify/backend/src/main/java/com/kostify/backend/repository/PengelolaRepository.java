package com.kostify.backend.repository;

import com.kostify.backend.entity.Pengelola;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PengelolaRepository extends JpaRepository<Pengelola, String> {
}