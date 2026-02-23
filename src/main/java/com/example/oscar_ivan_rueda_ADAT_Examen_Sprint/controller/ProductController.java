package com.example.oscar_ivan_rueda_ADAT_Examen_Sprint.controller;

import com.example.oscar_ivan_rueda_ADAT_Examen_Sprint.entity.Product;
import com.example.oscar_ivan_rueda_ADAT_Examen_Sprint.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService productService;

    //obtenemos por id
    @GetMapping("/producto/{is}")
    public Product findById(@PathVariable Long id){
        return productService.findById(id);
    }

    //categoria
    @GetMapping("/categoria{categoria}")
    public List<Product> findByCategoria(String categoria){
        return productService.findByCategory(categoria);
    }

    //obtenemos todos
    @GetMapping
    public List<Product> findAll(){
        return productService.findAll();
    }


}
