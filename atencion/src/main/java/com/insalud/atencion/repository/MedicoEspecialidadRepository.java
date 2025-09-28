package com.insalud.atencion.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.insalud.atencion.dto.EmpleadoAmpliadoDTO;
import com.insalud.atencion.models.MedicoEspecialidad;

public interface MedicoEspecialidadRepository extends JpaRepository<MedicoEspecialidad, Long> {
    @Query("""
                SELECT me.especialidad.nombre
                FROM MedicoEspecialidad me
                WHERE me.empleado.id = :empleadoId
            """)
    String findEspecialidadByEmpleadoId(@Param("empleadoId") Long empleadoId);
}
