
package com.uteq.sgcf.service;

import com.uteq.sgcf.dto.BodegaRequest;
import com.uteq.sgcf.dto.BodegaResponse;

import java.util.List;

public interface BodegaService {

    // Retrieve all warehouses
    List<BodegaResponse> listar();

    // Retrieve a warehouse by ID
    BodegaResponse buscarPorId(Long id);

    // Register a new warehouse
    BodegaResponse crear(BodegaRequest request);

    // Update an existing warehouse
    BodegaResponse actualizar(Long id, BodegaRequest request);

    // Delete a warehouse
    void eliminar(Long id);
}
