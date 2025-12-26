package com.itsqmet.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
//CONSTRUCTORES -GETTERS Y SETTERS
@AllArgsConstructor
@NoArgsConstructor

@Entity

public class Libro {

  @Id//CLAVE PRIMARIA
  @GeneratedValue(strategy = GenerationType.IDENTITY) //autoimcrementable
    private Long id; //cuando es incrementable


    @Size(min=5, max = 30)
    private String titulo;

    @NotNull
    @Pattern(regexp = "^(?=(?:[^0-9]*[0-9]){10}(?:(?:[^0-9]*[0-9]){3})?$)[\\d-]+$") //regexP : P para aqui
    private String ISBN;


    @Size(min = 10, max = 20)
    private String descripcion ;

    @Min(value=1)
    @Max(value=400)
    private int stock;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
