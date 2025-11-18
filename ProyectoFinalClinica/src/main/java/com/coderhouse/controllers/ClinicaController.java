package com.coderhouse.controllers;

import com.coderhouse.dto.CitaRequestDTO;
import com.coderhouse.models.Cita;
import com.coderhouse.models.Medico;
import com.coderhouse.models.Paciente;
import com.coderhouse.repositories.MedicoRepository;
import com.coderhouse.repositories.PacienteRepository;
import com.coderhouse.services.ClinicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ClinicaController {

    @Autowired
    private ClinicaService clinicaService;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private MedicoRepository medicoRepository;

    @PostMapping("/citas")
    public ResponseEntity<?> crearCita(@RequestBody CitaRequestDTO request) {
        try {
            Cita citaCreada = clinicaService.crearCita(request);
            return ResponseEntity.ok(citaCreada);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("mensaje", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @PostMapping("/pacientes")
    public ResponseEntity<Paciente> crearPaciente(@RequestBody Paciente paciente) {
        return ResponseEntity.ok(pacienteRepository.save(paciente));
    }

    @PostMapping("/medicos")
    public ResponseEntity<Medico> crearMedico(@RequestBody Medico medico) {
        return ResponseEntity.ok(medicoRepository.save(medico));
    }
    
    @GetMapping("/medicos")
    public List<Medico> listarMedicos() {
        return medicoRepository.findAll();
    }
}