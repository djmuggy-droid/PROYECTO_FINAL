package com.fastorder.service;

import com.fastorder.model.Categoria;
import com.fastorder.model.Producto;
import com.fastorder.repository.CategoriaRepository;
import com.fastorder.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<Producto> listar() { return productoRepository.findAll(); }

    public Producto guardar(Producto producto) {
        Integer idCategoria = producto.getCategoria().getIdCategoria();
        Categoria categoria = categoriaRepository.findById(idCategoria).orElse(null);
        if (categoria == null) return null;
        producto.setCategoria(categoria);
        return productoRepository.save(producto);
    }

    public Producto buscarPorId(Integer id) { return productoRepository.findById(id).orElse(null); }

    public Producto actualizar(Integer id, Producto producto) {
        Producto existente = buscarPorId(id);
        if (existente == null) return null;

        existente.setNombre(producto.getNombre());
        existente.setDescripcion(producto.getDescripcion());
        existente.setPrecio(producto.getPrecio());
        existente.setStock(producto.getStock());

        if (producto.getCategoria() != null && producto.getCategoria().getIdCategoria() != null) {
            Categoria categoria = categoriaRepository.findById(producto.getCategoria().getIdCategoria()).orElse(null);
            if (categoria != null) existente.setCategoria(categoria);
        }

        return productoRepository.save(existente);
    }

    public boolean eliminar(Integer id) {
        if (!productoRepository.existsById(id)) return false;
        productoRepository.deleteById(id);
        return true;
    }
}
