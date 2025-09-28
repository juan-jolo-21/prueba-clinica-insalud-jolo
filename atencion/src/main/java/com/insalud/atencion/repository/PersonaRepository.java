package com.insalud.atencion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insalud.atencion.models.Persona;

public interface PersonaRepository extends JpaRepository<Persona,Long>{

}
