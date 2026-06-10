package com.techlab.backend.model;

import lombok.NoArgsConstructor;
import jakarta.persistence.Entity;
import lombok.Setter;
import lombok.Getter;

@Entity
@Getter
@Setter
@NoArgsConstructor

public class Producto {

    private int id;
    private String nombre;
    private double precio;
    private Categoria categoria;



    public Producto(int id, String nombre, double precio, Categoria categoria){
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }



     @Override
    public String toString() {
        return "Producto - " +
                "ID: " + id +
                ", nombre: '" + nombre + '\'' +
                ", precio: $" + precio +
                ", categoría: '" + categoria.getNombre() + '\'';
    }
}


