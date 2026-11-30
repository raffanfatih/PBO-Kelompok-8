package com.kostify.backend.service;

import com.kostify.backend.entity.Penghuni;
import com.kostify.backend.repository.PenghuniRepository;
import org.springframework.stereotype.Service;

@Service
public class PenghuniService extends BaseCrudService<Penghuni, String> {

    public PenghuniService(PenghuniRepository penghuniRepository) {
        super(penghuniRepository);
    }
}