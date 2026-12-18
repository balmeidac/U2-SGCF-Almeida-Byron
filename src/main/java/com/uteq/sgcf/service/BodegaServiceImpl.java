
package com.uteq.sgcf.service;

import com.uteq.sgcf.dto.BodegaRequest;
import com.uteq.sgcf.dto.BodegaResponse;
import com.uteq.sgcf.exception.BodegaNoEncontradaException;
import com.uteq.sgcf.exception.BodegaPrincipalDuplicadaException;
import com.uteq.sgcf.exception.CodigoBodegaDuplicadoException;
import com.uteq.sgcf.model.Bodega;
import com.uteq.sgcf.repository.BodegaRepositoryMemoria;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BodegaServiceImpl implements BodegaService {

    // INYECCIÓN DE DEPENDENCIA: Repositorio de bodega inyectado por Spring
    private final BodegaRepositoryMemoria repository;

    public BodegaServiceImpl(BodegaRepositoryMemoria repository) {
        this.repository = repository;
    }

    // Retrieve all warehouses
    @Override
    public List<BodegaResponse> listar() {
        return repository.listarTodas()
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    // Retrieve a warehouse by ID
    @Override
    public BodegaResponse buscarPorId(Long id) {
        Bodega bodega = obtenerBodega(id);
        return convertirAResponse(bodega);
    }

    // Register a new warehouse
    @Override
    public BodegaResponse crear(BodegaRequest request) {

        validarCodigoDuplicado(request.codigo(), null);
        validarBodegaPrincipal(request.principal(), request.estado(), null);

        Bodega bodega = convertirAModelo(request);
        repository.guardar(bodega);

        return convertirAResponse(bodega);
    }

    // Update an existing warehouse
    @Override
    public BodegaResponse actualizar(Long id, BodegaRequest request) {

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

        repository.guardar(bodega);

        return convertirAResponse(bodega);
    }

    // Delete a warehouse
    @Override
    public void eliminar(Long id) {
        obtenerBodega(id);
        repository.eliminar(id);
    }

    // Find a warehouse or throw an exception
    private Bodega obtenerBodega(Long id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new BodegaNoEncontradaException(
                        "No existe una bodega con el ID: " + id
                ));
    }

    // REGLA DE NEGOCIO: El código de bodega debe ser único (no puede duplicarse)
    private void validarCodigoDuplicado(String codigo, Long idExcluir) {

        boolean duplicado = repository.listarTodas().stream()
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

            boolean existePrincipalActiva = repository.listarTodas().stream()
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
