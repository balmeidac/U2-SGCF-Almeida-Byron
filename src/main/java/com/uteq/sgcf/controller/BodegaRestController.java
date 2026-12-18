
package com.uteq.sgcf.controller;

import com.uteq.sgcf.dto.BodegaRequest;
import com.uteq.sgcf.dto.BodegaResponse;
import com.uteq.sgcf.service.BodegaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bodegas")
public class BodegaRestController {

    private final BodegaService bodegaService;

    // Constructor dependency injection
    public BodegaRestController(BodegaService bodegaService) {
        this.bodegaService = bodegaService;
    }

    // GET: Retrieve all warehouses
    @GetMapping
    public ResponseEntity<List<BodegaResponse>> listar() {
        return ResponseEntity.ok(bodegaService.listar());
    }

    // GET: Retrieve a warehouse by ID
    @GetMapping("/{id}")
    public ResponseEntity<BodegaResponse> buscarPorId(
            @PathVariable Long id) {
        return ResponseEntity.ok(bodegaService.buscarPorId(id));
    }

    // POST: Register a new warehouse
    @PostMapping
    public ResponseEntity<BodegaResponse> crear(
            @Valid @RequestBody BodegaRequest request) {

        BodegaResponse response = bodegaService.crear(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // PUT: Update an existing warehouse
    @PutMapping("/{id}")
    public ResponseEntity<BodegaResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody BodegaRequest request) {

        return ResponseEntity.ok(bodegaService.actualizar(id, request));
    }

    // DELETE: Delete a warehouse
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        bodegaService.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}
