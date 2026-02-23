package com.example.oscar_ivan_rueda_ADAT_Examen_Sprint.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.apache.logging.log4j.message.AsynchronouslyFormattable;

import java.io.Serializable;

@Data
@Entity
@Table(name ="examen")
public class Product implements Serializable{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Double precio;
    private Integer stock;
    private String categoria;
}
