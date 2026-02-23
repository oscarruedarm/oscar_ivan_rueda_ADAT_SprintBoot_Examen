package com.example.oscar_ivan_rueda_ADAT_Examen_Sprint.service;

import com.example.oscar_ivan_rueda_ADAT_Examen_Sprint.entity.Product;
import com.example.oscar_ivan_rueda_ADAT_Examen_Sprint.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private ProductRepository productRepository;


    //listamos todos los productos
    public List<Product> findAll() {
        return productRepository.findAllBy();
    }

    //lsitamos por id
    public Product getById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("producto no encontrada"));
    }

    //obtenemos por categoria
    public List<Product> findByCategory(String category) {
        return productRepository.findAllByCategoria(category);
    }

//    d. GET /api/productos/filtrar
//    Endpoint con parámetros de consulta (query params) para filtrar productos que
//    tengan menos de un stock mínimo. Ejemplo:
//            /api/productos/filtrar?stockMin=10



}
