package com.kostify.backend.repository;

import com.kostify.backend.entity.Akun;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AkunRepository extends JpaRepository<Akun, String> {

    Optional<Akun> findByUsername(String username);
}