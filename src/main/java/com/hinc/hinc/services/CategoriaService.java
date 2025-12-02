package com.hinc.hinc.services;

import com.hinc.hinc.models.Categoria;
import com.hinc.hinc.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository repo;

    public CategoriaService(CategoriaRepository repo) {
        this.repo = repo;
    }

    public Categoria crear(Categoria categoria) {
        return repo.save(categoria);
    }

    public List<Categoria> listar() {
        return repo.findAll();
    }

    public Categoria obtener(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Categoria actualizar(Long id, Categoria data) {
        Categoria c = obtener(id);
        if (c == null) return null;

        c.setNombre(data.getNombre());
        c.setDescripcion(data.getDescripcion());
        c.setImagen(data.getImagen());

        return repo.save(c);
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;

        repo.deleteById(id);
        return true;
    }
}
