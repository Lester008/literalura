package com.aluracursos.literalura.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
import java.util.Optional;

@JsonIgnoreProperties(ignoreUnknown = true)

public record DatosLibro(@JsonAlias("id") Integer id,
                         @JsonAlias("title") String titulo,
                         @JsonAlias("authors") List<DatosAutor> autores,
                         @JsonAlias("summaries") List<String> resumen,
                         @JsonAlias("languages") List<String> idioma,
                         @JsonAlias("download_count") Integer downloadCount) {
}
