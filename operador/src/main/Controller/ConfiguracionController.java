package com.tienda.operador.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/configuracion")
public class ConfiguracionController {

    @GetMapping("/navbar")
    public ResponseEntity<?> obtenerNavbar() {
        Map<String, Object> response = Map.of(
                "nombreTienda", "MiTienda",
                "enlaces", List.of(
                        Map.of("label", "Productos", "path", "/products"),
                        Map.of("label", "Administrar", "path", "/admin"),
                        Map.of("label", "Contacto", "path", "/contact")));

        return ResponseEntity.ok(response);
    }
}