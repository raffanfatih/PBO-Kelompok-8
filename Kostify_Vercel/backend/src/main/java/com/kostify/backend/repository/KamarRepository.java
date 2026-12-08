package com.kostify.backend.repository;

import com.kostify.backend.entity.Kamar;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KamarRepository extends JpaRepository<Kamar, String> {
}