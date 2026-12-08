package com.kostify.backend.controller;

import com.kostify.backend.entity.Keluhan;
import com.kostify.backend.service.CrudService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/keluhan")
public class KeluhanController {

    private final CrudService<Keluhan, String> keluhanService;

    public KeluhanController(CrudService<Keluhan, String> keluhanService) {
        this.keluhanService = keluhanService;
    }

    @GetMapping
    public List<Keluhan> getAll() {
        return keluhanService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Keluhan> getById(@PathVariable String id) {
        Keluhan data = keluhanService.getById(id);
        return data == null ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(data);
    }

    @PostMapping
    public ResponseEntity<Keluhan> create(@RequestBody Keluhan data) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(keluhanService.save(data));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Keluhan> update(
            @PathVariable String id, @RequestBody Keluhan data) {
        if (keluhanService.getById(id) == null)
            return ResponseEntity.notFound().build();

        data.setIdKeluhan(id);
        return ResponseEntity.ok(keluhanService.save(data));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (keluhanService.getById(id) == null)
            return ResponseEntity.notFound().build();

        keluhanService.delete(id);
        return ResponseEntity.noContent().build();
    }
}