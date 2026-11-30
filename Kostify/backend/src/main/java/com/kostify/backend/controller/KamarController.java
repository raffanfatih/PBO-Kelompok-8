package com.kostify.backend.controller;

import com.kostify.backend.entity.Kamar;
import com.kostify.backend.service.CrudService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kamar")
public class KamarController {

    private final CrudService<Kamar, String> kamarService;

    public KamarController(CrudService<Kamar, String> kamarService) {
        this.kamarService = kamarService;
    }

    // Menampilkan semua kamar
    @GetMapping
    public List<Kamar> getAll() {
        return kamarService.getAll();
    }

    // Menampilkan kamar berdasarkan ID
    @GetMapping("/{id}")
    public ResponseEntity<Kamar> getById(@PathVariable String id) {
        Kamar kamar = kamarService.getById(id);

        if (kamar == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(kamar);
    }

    // Menambahkan kamar
    @PostMapping
    public ResponseEntity<Kamar> create(@RequestBody Kamar kamar) {
        Kamar saved = kamarService.save(kamar);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Memperbarui kamar
    @PutMapping("/{id}")
    public ResponseEntity<Kamar> update(
            @PathVariable String id,
            @RequestBody Kamar kamar) {

        if (kamarService.getById(id) == null) {
            return ResponseEntity.notFound().build();
        }

        kamar.setIdKamar(id);
        Kamar updated = kamarService.save(kamar);

        return ResponseEntity.ok(updated);
    }

    // Menghapus kamar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (kamarService.getById(id) == null) {
            return ResponseEntity.notFound().build();
        }

        kamarService.delete(id);

        return ResponseEntity.noContent().build();
    }
}