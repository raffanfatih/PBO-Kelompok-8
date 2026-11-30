package com.kostify.backend.controller;

import com.kostify.backend.entity.Kontrak;
import com.kostify.backend.service.CrudService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kontrak")
public class KontrakController {

    private final CrudService<Kontrak, String> kontrakService;

    public KontrakController(CrudService<Kontrak, String> kontrakService) {
        this.kontrakService = kontrakService;
    }

    @GetMapping
    public List<Kontrak> getAll() {
        return kontrakService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Kontrak> getById(@PathVariable String id) {
        Kontrak data = kontrakService.getById(id);
        return data == null ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(data);
    }

    @PostMapping
    public ResponseEntity<Kontrak> create(@RequestBody Kontrak data) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(kontrakService.save(data));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Kontrak> update(
            @PathVariable String id, @RequestBody Kontrak data) {
        if (kontrakService.getById(id) == null)
            return ResponseEntity.notFound().build();

        data.setIdKontrak(id);
        return ResponseEntity.ok(kontrakService.save(data));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (kontrakService.getById(id) == null)
            return ResponseEntity.notFound().build();

        kontrakService.delete(id);
        return ResponseEntity.noContent().build();
    }
}