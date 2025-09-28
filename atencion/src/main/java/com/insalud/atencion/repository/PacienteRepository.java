package com.insalud.atencion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insalud.atencion.models.Paciente;

public interface PacienteRepository extends JpaRepository <Paciente,Long>{

}
