package com.uteq.sgcf.service;

import com.uteq.sgcf.dto.BodegaRequest;
import com.uteq.sgcf.dto.BodegaResponse;
import com.uteq.sgcf.exception.BodegaNoEncontradaException;
import com.uteq.sgcf.exception.BodegaPrincipalDuplicadaException;
import com.uteq.sgcf.exception.CodigoBodegaDuplicadoException;
import com.uteq.sgcf.model.Bodega;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class BodegaServiceImpl implements BodegaService {

    // ALMACENAMIENTO TEMPORAL: colección en memoria dentro de la capa de servicio
    private final Map<Long, Bodega> bodegas = new LinkedHashMap<>();
    private Long siguienteId = 1L;

    // Retrieve all warehouses
    @Override
    public synchronized List<BodegaResponse> listar() {
        return bodegas.values()
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    // Retrieve a warehouse by ID
    @Override
    public synchronized BodegaResponse buscarPorId(Long id) {
        return convertirAResponse(obtenerBodega(id));
    }

    // Register a new warehouse
    @Override
    public synchronized BodegaResponse crear(BodegaRequest request) {

        validarCodigoDuplicado(request.codigo(), null);
        validarBodegaPrincipal(request.principal(), request.estado(), null);

        Bodega bodega = convertirAModelo(request);
        bodega.setId(siguienteId++);   // identificador autogenerado
        bodegas.put(bodega.getId(), bodega);

        return convertirAResponse(bodega);
    }

    // Update an existing warehouse
    @Override
    public synchronized BodegaResponse actualizar(Long id, BodegaRequest request) {

        Bodega bodega = obtenerBodega(id);

        validarCodigoDuplicado(request.codigo(), id);
        validarBodegaPrincipal(request.principal(), request.estado(), id);

        bodega.setCodigo(request.codigo());
        bodega.setNombre(request.nombre());
        bodega.setDescripcion(request.descripcion());
        bodega.setDireccion(request.direccion());
        bodega.setCiudad(request.ciudad());
        bodega.setResponsable(request.responsable());
        bodega.setTelefono(request.telefono());
        bodega.setCapacidadM2(request.capacidadM2());
        bodega.setEstado(request.estado());
        bodega.setPrincipal(request.principal());

        return convertirAResponse(bodega);
    }

    // Delete a warehouse
    @Override
    public synchronized void eliminar(Long id) {
        obtenerBodega(id);
        bodegas.remove(id);
    }

    // Find a warehouse or throw an exception
    private Bodega obtenerBodega(Long id) {
        Bodega bodega = bodegas.get(id);
        if (bodega == null) {
            throw new BodegaNoEncontradaException(
                    "No existe una bodega con el ID: " + id);
        }
        return bodega;
    }

    // REGLA DE NEGOCIO: El código de bodega debe ser único (no puede duplicarse)
    private void validarCodigoDuplicado(String codigo, Long idExcluir) {

        boolean duplicado = bodegas.values().stream()
                .anyMatch(b ->
                        b.getCodigo().trim().equalsIgnoreCase(codigo.trim())
                                && !b.getId().equals(idExcluir)
                );

        if (duplicado) {
            throw new CodigoBodegaDuplicadoException(
                    "El código de bodega ya está registrado: " + codigo
            );
        }
    }

    // REGLA DE NEGOCIO: Solo puede existir una bodega principal activa
    private void validarBodegaPrincipal(
            Boolean principal, String estado, Long idExcluir) {

        if (Boolean.TRUE.equals(principal) && "ACTIVA".equals(estado)) {

            boolean existePrincipalActiva = bodegas.values().stream()
                    .anyMatch(b ->
                            Boolean.TRUE.equals(b.getPrincipal())
                                    && "ACTIVA".equals(b.getEstado())
                                    && !b.getId().equals(idExcluir)
                    );

            if (existePrincipalActiva) {
                throw new BodegaPrincipalDuplicadaException(
                        "Ya existe una bodega principal activa."
                );
            }
        }
    }

    // Convert request to model
    private Bodega convertirAModelo(BodegaRequest request) {
        return new Bodega(
                null,
                request.codigo(),
                request.nombre(),
                request.descripcion(),
                request.direccion(),
                request.ciudad(),
                request.responsable(),
                request.telefono(),
                request.capacidadM2(),
                request.estado(),
                request.principal()
        );
    }

    // Convert model to response
    private BodegaResponse convertirAResponse(Bodega bodega) {
        return new BodegaResponse(
                bodega.getId(),
                bodega.getCodigo(),
                bodega.getNombre(),
                bodega.getDescripcion(),
                bodega.getDireccion(),
                bodega.getCiudad(),
                bodega.getResponsable(),
                bodega.getTelefono(),
                bodega.getCapacidadM2(),
                bodega.getEstado(),
                bodega.getPrincipal()
        );
    }
}