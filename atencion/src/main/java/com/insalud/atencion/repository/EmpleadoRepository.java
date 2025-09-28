package com.insalud.atencion.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.insalud.atencion.dto.EmpleadoAmpliadoDTO;
import com.insalud.atencion.models.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    

}
