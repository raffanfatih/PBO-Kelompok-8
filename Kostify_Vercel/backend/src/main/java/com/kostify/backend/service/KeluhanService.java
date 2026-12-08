package com.kostify.backend.service;

import com.kostify.backend.entity.Keluhan;
import com.kostify.backend.repository.KeluhanRepository;
import org.springframework.stereotype.Service;

@Service
public class KeluhanService extends BaseCrudService<Keluhan, String> {

    public KeluhanService(KeluhanRepository keluhanRepository) {
        super(keluhanRepository);
    }
}