package com.techlab.productosapi.controller;

import com.techlab.productosapi.model.Producto;
import com.techlab.productosapi.repository.ProductoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoRepository productoRepository;

    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // GET: listar todos
    @GetMapping
    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    // GET: obtener producto por id
    @GetMapping("/{id}")
    public Producto obtenerPorId(@PathVariable Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id " + id));
    }

    // POST: crear nuevo
    @PostMapping
    public Producto crear(@RequestBody Producto producto) {
        return productoRepository.save(producto);
    }

    // PUT: actualizar existente
    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable Long id, @RequestBody Producto producto) {
        Producto existente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id " + id));
        existente.setNombre(producto.getNombre());
        existente.setPrecio(producto.getPrecio());
        return productoRepository.save(existente);
    }

    // DELETE: eliminar por id
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        if (productoRepository.existsById(id)) {
            productoRepository.deleteById(id);
            return "Producto eliminado con id " + id;
        } else {
            return "No existe producto con id " + id;
        }
    }
}
