package com.kostify.backend.controller;

import com.kostify.backend.entity.Pembayaran;
import com.kostify.backend.service.CrudService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pembayaran")
public class PembayaranController {

    private final CrudService<Pembayaran, String> pembayaranService;

    public PembayaranController(CrudService<Pembayaran, String> pembayaranService) {
        this.pembayaranService = pembayaranService;
    }

    @GetMapping
    public List<Pembayaran> getAll() {
        return pembayaranService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pembayaran> getById(@PathVariable String id) {
        Pembayaran data = pembayaranService.getById(id);
        return data == null ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(data);
    }

    @PostMapping
    public ResponseEntity<Pembayaran> create(@RequestBody Pembayaran data) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(pembayaranService.save(data));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pembayaran> update(
            @PathVariable String id, @RequestBody Pembayaran data) {
        if (pembayaranService.getById(id) == null)
            return ResponseEntity.notFound().build();

        data.setIdPembayaran(id);
        return ResponseEntity.ok(pembayaranService.save(data));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (pembayaranService.getById(id) == null)
            return ResponseEntity.notFound().build();

        pembayaranService.delete(id);
        return ResponseEntity.noContent().build();
    }
}