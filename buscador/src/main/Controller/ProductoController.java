package com.tienda.buscador.controller;

import com.tienda.buscador.model.Producto;
import com.tienda.buscador.repository.ProductoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoRepository repository;

    public ProductoController(ProductoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Producto guardar(@RequestBody Producto producto) {
        return repository.save(producto);
    }

    @GetMapping
    public Iterable<Producto> listar() {
        return repository.findAll();
    }
}
