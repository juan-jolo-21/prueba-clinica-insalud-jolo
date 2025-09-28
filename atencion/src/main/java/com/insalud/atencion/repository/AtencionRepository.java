package com.insalud.atencion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insalud.atencion.models.Atencion;

public interface AtencionRepository extends JpaRepository<Atencion,Long>{

}
