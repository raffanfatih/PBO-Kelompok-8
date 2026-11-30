package com.kostify.backend.controller;

import com.kostify.backend.entity.Pengelola;
import com.kostify.backend.service.CrudService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pengelola")
public class PengelolaController {

    private final CrudService<Pengelola, String> pengelolaService;

    public PengelolaController(CrudService<Pengelola, String> pengelolaService) {
        this.pengelolaService = pengelolaService;
    }

    @GetMapping
    public List<Pengelola> getAll() {
        return pengelolaService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pengelola> getById(@PathVariable String id) {
        Pengelola data = pengelolaService.getById(id);
        return data == null ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(data);
    }

    @PostMapping
    public ResponseEntity<Pengelola> create(@RequestBody Pengelola data) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(pengelolaService.save(data));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pengelola> update(
            @PathVariable String id, @RequestBody Pengelola data) {
        if (pengelolaService.getById(id) == null)
            return ResponseEntity.notFound().build();

        data.setIdPengelola(id);
        return ResponseEntity.ok(pengelolaService.save(data));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (pengelolaService.getById(id) == null)
            return ResponseEntity.notFound().build();

        pengelolaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}