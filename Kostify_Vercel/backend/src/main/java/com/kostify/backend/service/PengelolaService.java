package com.kostify.backend.service;

import com.kostify.backend.entity.Pengelola;
import com.kostify.backend.repository.PengelolaRepository;
import org.springframework.stereotype.Service;

@Service
public class PengelolaService extends BaseCrudService<Pengelola, String> {

    public PengelolaService(PengelolaRepository pengelolaRepository) {
        super(pengelolaRepository);
    }
}