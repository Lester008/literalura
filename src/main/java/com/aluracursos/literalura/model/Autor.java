package com.aluracursos.literalura.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Autor {

    private String nombre;
    private Integer fechaNacimiento;
    private Integer fechaMuerte;

    @Override
    public String toString() {
        return nombre;
    }
}
