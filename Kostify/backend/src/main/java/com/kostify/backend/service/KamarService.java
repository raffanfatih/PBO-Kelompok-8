package com.kostify.backend.service;

import com.kostify.backend.entity.Kamar;
import com.kostify.backend.repository.KamarRepository;
import org.springframework.stereotype.Service;

@Service
public class KamarService extends BaseCrudService<Kamar, String> {

    public KamarService(KamarRepository kamarRepository) {
        super(kamarRepository);
    }
}