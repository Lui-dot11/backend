package com.tienda.buscador.repository;

import com.tienda.buscador.model.Producto;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface ProductoRepository extends ElasticsearchRepository<Producto, String> {
}