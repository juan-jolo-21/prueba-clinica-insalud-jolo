package com.insalud.atencion.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmpleadoAmpliadoDTO {

    private Long id;
    private PersonaDTO persona;
    private String especialidad;
}
