package com.tienda.operador.controller;

import com.tienda.operador.model.Producto;
import com.tienda.operador.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    // Crear nuevo producto
    @PostMapping
    public ResponseEntity<?> crearProducto(@RequestBody Producto producto) {
        if (producto.getName() == null || producto.getPrice() <= 0) {
            return ResponseEntity.badRequest().body("Datos inválidos");
        }

        Producto guardado = productoRepository.save(producto);
        return ResponseEntity.status(201).body(guardado);
    }

    // Editar producto existente
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarProducto(@PathVariable Long id, @RequestBody Producto producto) {
        Optional<Producto> existente = productoRepository.findById(id);

        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Producto actual = existente.get();
        actual.setName(producto.getName());
        actual.setPrice(producto.getPrice());
        actual.setCategory(producto.getCategory());
        actual.setManufacturer(producto.getManufacturer());
        actual.setDescription(producto.getDescription());

        Producto actualizado = productoRepository.save(actual);
        return ResponseEntity.ok(actualizado);
    }

    // Eliminar producto por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarProducto(@PathVariable Long id) {
        Optional<Producto> existente = productoRepository.findById(id);

        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        productoRepository.deleteById(id);
        return ResponseEntity.ok("Producto eliminado correctamente");
    }
}