package com.kostify.backend.controller;

import com.kostify.backend.entity.Penghuni;
import com.kostify.backend.service.CrudService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/penghuni")
public class PenghuniController {

    private final CrudService<Penghuni, String> penghuniService;

    public PenghuniController(CrudService<Penghuni, String> penghuniService) {
        this.penghuniService = penghuniService;
    }

    @GetMapping
    public List<Penghuni> getAll() {
        return penghuniService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Penghuni> getById(@PathVariable String id) {
        Penghuni data = penghuniService.getById(id);
        return data == null ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(data);
    }

    @PostMapping
    public ResponseEntity<Penghuni> create(@RequestBody Penghuni data) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(penghuniService.save(data));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Penghuni> update(
            @PathVariable String id, @RequestBody Penghuni data) {
        if (penghuniService.getById(id) == null)
            return ResponseEntity.notFound().build();

        data.setIdPenghuni(id);
        return ResponseEntity.ok(penghuniService.save(data));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (penghuniService.getById(id) == null)
            return ResponseEntity.notFound().build();

        penghuniService.delete(id);
        return ResponseEntity.noContent().build();
    }
}