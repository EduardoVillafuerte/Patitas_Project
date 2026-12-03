package com.patitas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MascotaMapaDto {
    private final Long id;
    private final String nombre;
    private final String especie;
    private final String raza;
    /** Edad ya redactada: "2 años y 3 meses". */
    private final String edad;
}
