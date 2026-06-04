package com.fastorder.service;

import com.fastorder.model.Categoria;
import com.fastorder.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> listar() { return categoriaRepository.findAll(); }
    public Categoria guardar(Categoria categoria) { return categoriaRepository.save(categoria); }
    public Categoria buscarPorId(Integer id) { return categoriaRepository.findById(id).orElse(null); }

    public Categoria actualizar(Integer id, Categoria categoria) {
        Categoria existente = buscarPorId(id);
        if (existente == null) return null;
        existente.setNombre(categoria.getNombre());
        existente.setDescripcion(categoria.getDescripcion());
        return categoriaRepository.save(existente);
    }

    public boolean eliminar(Integer id) {
        if (!categoriaRepository.existsById(id)) return false;
        categoriaRepository.deleteById(id);
        return true;
    }
}
