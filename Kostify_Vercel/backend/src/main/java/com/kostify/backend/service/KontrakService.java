package com.kostify.backend.service;

import com.kostify.backend.entity.Kontrak;
import com.kostify.backend.repository.KontrakRepository;
import org.springframework.stereotype.Service;

@Service
public class KontrakService extends BaseCrudService<Kontrak, String> {

    public KontrakService(KontrakRepository kontrakRepository) {
        super(kontrakRepository);
    }
}