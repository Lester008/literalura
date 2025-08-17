package com.aluracursos.literalura.Repository;

import com.aluracursos.literalura.model.Autor;
import com.aluracursos.literalura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository <Libro, Integer>{

    // Buscar libro por título
    Optional<Libro> findByTituloContainsIgnoreCase(String titulo);

    // Listar los top 5 libros
    List<Libro> findTop5ByOrderByDownloadCountDesc();

    // Buscar libros por idioma
    @Query("SELECT l FROM Libro l JOIN l.lenguajes lang WHERE lang = :idioma")
    List<Libro> buscarPorIdioma(String idioma);

    // Buscar libros por autor
    @Query("SELECT l FROM Libro l JOIN l.autores a WHERE a.nombre LIKE %:autor%")
    List<Libro> buscarPorAutor(String autor);

    // Buscar libros por rango de descargas y cantidad de idiomas
    @Query("SELECT l FROM Libro l WHERE size(l.lenguajes) <= :maxIdiomas AND l.downloadCount >= :minDescargas")
    List<Libro> librosPorIdiomaYDescargas(int maxIdiomas, int minDescargas);

    // Buscar libros con resúmenes
    @Query("SELECT l FROM Libro l WHERE size(l.resumenes) > 0")
    List<Libro> librosConResumen();

    // Buscar autores vivos en cierto año
    @Query("SELECT a FROM Libro l JOIN l.autores a WHERE a.fechaNacimiento IS NOT NULL AND (a.fechaMuerte IS NULL OR a.fechaMuerte > :fecha)")
    List<Autor> autoresVivosEn(int fecha);
}
