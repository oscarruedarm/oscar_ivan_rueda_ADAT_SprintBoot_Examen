package com.example.oscar_ivan_rueda_ADAT_Examen_Sprint.repository;

import com.example.oscar_ivan_rueda_ADAT_Examen_Sprint.entity.Product;
import org.springframework.data.repository.Repository;

import java.util.List;

public interface ProductRepository extends Repository<Product, Long> {
    List<Product> findAllBy();

    List<Product> findAllByCategoria(String category);
}
