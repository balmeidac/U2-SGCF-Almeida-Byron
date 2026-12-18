
package com.uteq.sgcf.repository;

import com.uteq.sgcf.model.Bodega;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class BodegaRepositoryMemoria {

    private final Map<Long, Bodega> bodegas = new LinkedHashMap<>();
    private Long siguienteId = 1L;

    public List<Bodega> listarTodas() {
        return List.copyOf(bodegas.values());
    }

    public Optional<Bodega> buscarPorId(Long id) {
        return Optional.ofNullable(bodegas.get(id));
    }

    public Bodega guardar(Bodega bodega) {
        if (bodega.getId() == null) {
            bodega.setId(siguienteId++);
        }

        bodegas.put(bodega.getId(), bodega);
        return bodega;
    }

    public void eliminar(Long id) {
        bodegas.remove(id);
    }
}
