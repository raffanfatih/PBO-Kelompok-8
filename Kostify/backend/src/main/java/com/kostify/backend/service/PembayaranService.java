package com.kostify.backend.service;

import com.kostify.backend.entity.Pembayaran;
import com.kostify.backend.repository.PembayaranRepository;
import org.springframework.stereotype.Service;

@Service
public class PembayaranService extends BaseCrudService<Pembayaran, String> {

    public PembayaranService(PembayaranRepository pembayaranRepository) {
        super(pembayaranRepository);
    }
}