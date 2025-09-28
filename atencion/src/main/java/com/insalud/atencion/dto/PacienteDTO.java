package com.insalud.atencion.dto;

import lombok.Data;

@Data
public class PacienteDTO {
    private Long id;
    private PersonaDTO persona;
    private String estado;
}
