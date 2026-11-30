package com.kostify.backend.repository;

import com.kostify.backend.entity.Kontrak;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KontrakRepository extends JpaRepository<Kontrak, String> {
}