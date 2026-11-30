package com.kostify.backend.repository;

import com.kostify.backend.entity.Penghuni;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PenghuniRepository extends JpaRepository<Penghuni, String> {
}