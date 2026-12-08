package com.kostify.backend.controller;

import com.kostify.backend.entity.Akun;
import com.kostify.backend.service.AkunService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/akun")
public class AkunController {

    private final AkunService akunService;

    public AkunController(AkunService akunService) {
        this.akunService = akunService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        return akunService.login(request.username(), request.password())
                .<ResponseEntity<?>>map(akun -> ResponseEntity.ok(
                        new LoginResponse(
                                akun.getIdAkun(),
                                akun.getUsername(),
                                akun.getRole(),
                                akun.getIdPenghuni(),
                                akun.getIdPengelola()
                        )
                ))
                .orElseGet(() -> ResponseEntity.status(401)
                        .body("Username atau password salah"));
    }

    public record LoginRequest(String username, String password) {}

    public record LoginResponse(
            String idAkun,
            String username,
            String role,
            String idPenghuni,
            String idPengelola
    ) {}
}