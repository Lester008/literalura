package com.aluracursos.literalura.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "libros")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Libro {

    @Id
    private Integer id;

    private String titulo;

    @ElementCollection
    private List<Autor> autores = new ArrayList<>();

    @ElementCollection
    private List<String> resumenes = new ArrayList<>();

    @ElementCollection
    private List<String> lenguajes = new ArrayList<>();

    private Integer downloadCount;

    // Constructor desde DatosLibro
    public Libro(DatosLibro datos) {
        this.id = datos.id();
        this.titulo = datos.titulo();
        this.autores = datos.autores().stream()
                .map(a -> new Autor(a.nombre(), a.fechaNacimiento(), a.fechaMuerte()))
                .toList();
        this.resumenes = datos.resumen();
        this.lenguajes = datos.idioma();
        this.downloadCount = datos.downloadCount();
    }
}
