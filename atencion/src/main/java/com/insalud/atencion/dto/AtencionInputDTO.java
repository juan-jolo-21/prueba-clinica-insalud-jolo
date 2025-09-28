package com.insalud.atencion.dto;

import lombok.Data;

@Data
public class AtencionInputDTO {
    private String fecha;
    private String motivo;
    private Long paciente_id;
    private Long medico_id;
}
