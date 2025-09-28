package com.insalud.atencion.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.insalud.atencion.dto.AtencionDTO;
import com.insalud.atencion.dto.AtencionInputDTO;
import com.insalud.atencion.models.Atencion;
import com.insalud.atencion.service.AtencionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/atenciones")
public class AtencionController {

    @Autowired
    private AtencionService atencionService;

    @GetMapping
    private ResponseEntity<List<AtencionDTO>> getAllAtenciones  () {
        List<AtencionDTO> atenciones = atencionService.findAllDTO();
        return ResponseEntity.ok(atenciones);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AtencionDTO> getSomeAtencion(@PathVariable Long id) {
        Optional<AtencionDTO> at = atencionService.findDTOById(id);
        return ResponseEntity.ok(at.get());
    }

    @PostMapping(consumes = "application/json")
    public ResponseEntity<AtencionDTO> createAtencion(@RequestBody AtencionInputDTO inputDTO) {
        // Guardar la atención
        Atencion atencionGuardada = atencionService.saveByDTO(inputDTO);
        
        // Convertir a DTO de salida
        AtencionDTO atencionDTO = atencionService.convertToDto(atencionGuardada);
        
        // Retornar con estado 201 CREATED
        return ResponseEntity.status(HttpStatus.CREATED).body(atencionDTO);
    }
    
    
}
