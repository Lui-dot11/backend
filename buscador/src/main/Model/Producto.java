package com.tienda.buscador.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

@Document(indexName = "productos")
public class Producto {
    @Id
    private String id;
    private String nombre;
    private String descripcion;

    // Getters y setters
}