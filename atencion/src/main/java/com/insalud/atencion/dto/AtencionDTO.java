package com.insalud.atencion.dto;

import lombok.Data;

@Data
public class AtencionDTO {
    private Long id;
    private String fecha;
    private String motivo;
    private PacienteDTO paciente;
    private EmpleadoAmpliadoDTO medico;
    private String estado;
}
