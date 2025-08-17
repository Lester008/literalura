package com.aluracursos.literalura.principal;

import com.aluracursos.literalura.Repository.LibroRepository;
import com.aluracursos.literalura.model.Autor;
import com.aluracursos.literalura.model.DatosLibro;
import com.aluracursos.literalura.model.Libro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.aluracursos.literalura.service.ConsumoAPI;
import com.aluracursos.literalura.service.ConvierteDatos;

import java.util.List;
import java.util.Scanner;

@Component
public class Principal {

    private Scanner teclado = new Scanner(System.in);
    @Autowired
    private ConsumoAPI consumoAPI; // = new ConsumoAPI();
    private final String URL_BASE = "https://gutendex.com/books?search=";
    @Autowired
    private ConvierteDatos conversor; // = new ConvierteDatos();
    @Autowired
    private LibroRepository libroRepository;
    //private List<DatosSerie> datosSeries = new ArrayList<>();
    //private SerieRepository repositorio;
    //private List<Serie> series;
    //private Optional<Serie> serieBuscada;

    public void muestraMenu(){
        var opcion = -1;
        while (opcion != 0){
            var menu = """
                    1 - Buscar libro por titulo
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en cierto año
                    5 - Listar libros por idioma
                    
                    0 - Salir
                    """;
            System.out.println(menu);
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion){
                case 1:
                    buscarLibro();
                    break;
                case 2:
                    mostrarLibros();
                    break;
                case 3:
                    mostrarAutores();
                    break;
                case 4:
                    mostrarAutoresVivos();
                    break;
                case 5:
                    mostrarLibrosIdioma();
                    break;
                case 0:
                    System.out.println("Cerrando la aplicacion...");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }
    }
    private void buscarLibro() {
        System.out.println("Escribe el título del libro que deseas buscar:");
        var tituloLibro = teclado.nextLine();

        try {
            var json = consumoAPI.obtenerDatos(URL_BASE+tituloLibro.replace(" ", "%20"));

            if (json == null || json.isEmpty()) {
                System.out.println("No se recibió contenido de la API");
                return;
            }

            // Convertir JSON a DatosLibro
            var datos = conversor.obtenerDatos(json, DatosLibro.class);
            if (datos == null) {
                System.out.println("No se encontró ningún libro con ese título en la API.");
                return;
            }

            // Crear y guardarlo en la dbb
            var libro = new Libro(datos);
            libroRepository.save(libro);
            System.out.println("Libro guardado en la BD: " + libro.getTitulo());

        } catch (Exception e) {
            System.out.println("Error al consultar la API: " + e.getMessage());
        }
    }

    private void mostrarLibros() {
        List<Libro> libros = libroRepository.findAll();
        System.out.println("Todos los libros registrados:");
        libros.forEach(System.out::println);
    }

    private void mostrarAutores() {
        List<Libro> libros = libroRepository.findAll();
        System.out.println("Autores registrados:");
        libros.stream()
                .flatMap(l -> l.getAutores().stream())
                .distinct()
                .forEach(System.out::println);
    }

    private void mostrarAutoresVivos() {
        System.out.println("Escribe el año para filtrar autores vivos:");
        var anio = teclado.nextInt();
        teclado.nextLine();

        List<Libro> libros = libroRepository.findAll();
        System.out.println("Autores vivos en el año " + anio + ":");
        libros.stream()
                .flatMap(l -> l.getAutores().stream())
                .filter(a -> a.getFechaNacimiento() != null && (a.getFechaMuerte() == null || a.getFechaMuerte() > anio))
                .map(Autor::getNombre)
                .distinct()
                .forEach(System.out::println);
    }

    private void mostrarLibrosIdioma() {
        System.out.println("Escribe el código de idioma (ej: en) de los libros que deseas buscar:");
        var idioma = teclado.nextLine();

        List<Libro> libros = libroRepository.buscarPorIdioma(idioma);
        System.out.println("Libros en idioma " + idioma + ":");
        libros.forEach(System.out::println);
    }





}
