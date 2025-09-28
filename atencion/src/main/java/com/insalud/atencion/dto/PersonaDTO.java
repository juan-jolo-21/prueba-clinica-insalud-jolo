package com.insalud.atencion.dto;

import lombok.Data;

@Data
public class PersonaDTO {
    private String nombres;
    private String apellido_paterno;
    private String apellido_materno;
    private String email;
    private String celular;
}
