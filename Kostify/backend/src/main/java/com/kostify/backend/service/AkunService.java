package com.kostify.backend.service;

import com.kostify.backend.entity.Akun;
import com.kostify.backend.repository.AkunRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AkunService extends BaseCrudService<Akun, String> {

    private final AkunRepository akunRepository;

    public AkunService(AkunRepository akunRepository) {
        super(akunRepository);
        this.akunRepository = akunRepository;
    }

    public Optional<Akun> login(String username, String password) {
        return akunRepository.findByUsername(username)
                .filter(akun -> akun.getPassword().equals(password));
    }
}