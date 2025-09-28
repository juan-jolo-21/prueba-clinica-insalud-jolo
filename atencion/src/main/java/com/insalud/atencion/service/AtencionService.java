package com.insalud.atencion.service;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
import org.springframework.stereotype.Service;

import com.insalud.atencion.dto.AtencionDTO;
import com.insalud.atencion.dto.AtencionInputDTO;
import com.insalud.atencion.dto.EmpleadoAmpliadoDTO;
import com.insalud.atencion.dto.PacienteDTO;
import com.insalud.atencion.dto.PersonaDTO;
import com.insalud.atencion.models.Atencion;
import com.insalud.atencion.models.Empleado;
import com.insalud.atencion.models.Paciente;
import com.insalud.atencion.models.Persona;
import com.insalud.atencion.repository.AtencionRepository;
import com.insalud.atencion.repository.EmpleadoRepository;
import com.insalud.atencion.repository.MedicoEspecialidadRepository;
import com.insalud.atencion.repository.PacienteRepository;

@Service
public class AtencionService implements AtencionRepository {

    @Autowired
    private AtencionRepository atencionRepository;

    @Autowired
    private MedicoEspecialidadRepository medicoEspecialidadRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> ids) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteAllByIdInBatch'");
    }

    @Override
    public void deleteAllInBatch() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteAllInBatch'");
    }

    @Override
    public void deleteAllInBatch(Iterable<Atencion> entities) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteAllInBatch'");
    }

    @Override
    public <S extends Atencion> List<S> findAll(Example<S> example) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public <S extends Atencion> List<S> findAll(Example<S> example, Sort sort) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public void flush() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'flush'");
    }

    @Override
    public Atencion getById(Long arg0) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getById'");
    }

    @Override
    public Atencion getOne(Long arg0) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getOne'");
    }

    @Override
    public Atencion getReferenceById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getReferenceById'");
    }

    @Override
    public <S extends Atencion> List<S> saveAllAndFlush(Iterable<S> entities) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveAllAndFlush'");
    }

    @Override
    public <S extends Atencion> S saveAndFlush(S entity) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveAndFlush'");
    }

    @Override
    public List<Atencion> findAll() {
        throw new  UnsupportedOperationException("Unimplemented method 'findALL()'");
    }


    public List<AtencionDTO> findAllDTO() {
        return atencionRepository.findAll()
                                .stream()
                                .map(this::convertToDto)
                                .toList();

    }

    public Optional<AtencionDTO> findDTOById(Long id){
        return atencionRepository.findById(id).map(this::convertToDto);
    }

    public AtencionDTO convertToDto(Atencion at) {
        if (at == null)
            return null;

        // Mapeo del paciente
        Paciente paciente = at.getPaciente();
        PacienteDTO pacienteDTO = new PacienteDTO();
        pacienteDTO.setId(paciente.getId());

        Persona personaPaciente = paciente.getPersona();
        PersonaDTO personaDTO = new PersonaDTO();
        personaDTO.setNombres(personaPaciente.getNombres());
        personaDTO.setApellido_paterno(personaPaciente.getApellidoPaterno());
        personaDTO.setApellido_materno(personaPaciente.getApellidoMaterno());
        personaDTO.setEmail(personaPaciente.getEmail());
        personaDTO.setCelular(personaPaciente.getCelular());
        pacienteDTO.setPersona(personaDTO);
        pacienteDTO.setEstado(paciente.getEstado());

        // Mapeo del empleado
        Empleado empleado = at.getEmpleado();
        EmpleadoAmpliadoDTO empleadoDTO = new EmpleadoAmpliadoDTO();
        empleadoDTO.setId(empleado.getId());

        Persona personaEmpleado = empleado.getPersona();
        PersonaDTO medicoEmpleadoDTO = new PersonaDTO();
        medicoEmpleadoDTO.setNombres(personaEmpleado.getNombres());
        medicoEmpleadoDTO.setApellido_paterno(personaEmpleado.getApellidoPaterno());
        medicoEmpleadoDTO.setApellido_materno(personaEmpleado.getApellidoMaterno());
        medicoEmpleadoDTO.setEmail(personaEmpleado.getEmail());
        medicoEmpleadoDTO.setCelular(personaEmpleado.getCelular());

        empleadoDTO.setPersona(medicoEmpleadoDTO);
        String especialidad = medicoEspecialidadRepository.findEspecialidadByEmpleadoId(empleado.getId());
        empleadoDTO.setEspecialidad(especialidad);

        // Mapeo final de AtencionDTO
        AtencionDTO dto = new AtencionDTO();
        dto.setId(at.getId());
        dto.setFecha(at.getFecha());
        dto.setMotivo(at.getMotivo());
        dto.setPaciente(pacienteDTO);
        dto.setMedico(empleadoDTO);
        dto.setEstado(at.getEstado());

        return dto;
    }

    @Override
    public List<Atencion> findAllById(Iterable<Long> ids) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAllById'");
    }

    @Override
    public <S extends Atencion> List<S> saveAll(Iterable<S> entities) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveAll'");
    }

    @Override
    public long count() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'count'");
    }

    @Override
    public void delete(Atencion entity) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public void deleteAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteAll'");
    }

    @Override
    public void deleteAll(Iterable<? extends Atencion> entities) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteAll'");
    }

    @Override
    public void deleteAllById(Iterable<? extends Long> ids) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteAllById'");
    }

    @Override
    public void deleteById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public boolean existsById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'existsById'");
    }

    @Override
    public Optional<Atencion> findById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public <S extends Atencion> S save(S entity) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'save'");
    }

    public Atencion saveByDTO (AtencionInputDTO atencionInputDTO){
        Atencion atencion = new Atencion();
        atencion.setFecha(atencionInputDTO.getFecha());
        atencion.setMotivo(atencionInputDTO.getMotivo());

        Paciente paciente = pacienteRepository.findById(atencionInputDTO.getPaciente_id())
        .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        Empleado medico = empleadoRepository.findById(atencionInputDTO.getMedico_id())
        .orElseThrow(() -> new RuntimeException("Medico no encontrado"));

        atencion.setPaciente(paciente);
        atencion.setEmpleado(medico);
        
        atencion.setEstado("programado");
        return atencionRepository.save(atencion);
    }

    @Override
    public List<Atencion> findAll(Sort sort) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public Page<Atencion> findAll(Pageable pageable) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public <S extends Atencion> long count(Example<S> example) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'count'");
    }

    @Override
    public <S extends Atencion> boolean exists(Example<S> example) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'exists'");
    }

    @Override
    public <S extends Atencion> Page<S> findAll(Example<S> example, Pageable pageable) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public <S extends Atencion, R> R findBy(Example<S> example, Function<FetchableFluentQuery<S>, R> queryFunction) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findBy'");
    }

    @Override
    public <S extends Atencion> Optional<S> findOne(Example<S> example) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findOne'");
    }

}
