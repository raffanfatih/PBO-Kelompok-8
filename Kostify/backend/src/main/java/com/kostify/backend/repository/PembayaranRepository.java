package com.kostify.backend.repository;

import com.kostify.backend.entity.Pembayaran;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PembayaranRepository extends JpaRepository<Pembayaran, String> {
}