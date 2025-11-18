package com.coderhouse.services;

import com.coderhouse.dto.CitaRequestDTO;
import com.coderhouse.models.Cita;
import com.coderhouse.models.Medico;
import com.coderhouse.models.Paciente;
import com.coderhouse.repositories.CitaRepository;
import com.coderhouse.repositories.MedicoRepository;
import com.coderhouse.repositories.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Date;
import java.util.Map;
import java.util.Optional;

@Service
public class ClinicaService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private MedicoRepository medicoRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    @SuppressWarnings("unchecked")
    public Cita crearCita(CitaRequestDTO request) throws Exception {
        
        Optional<Paciente> pacienteOpt = pacienteRepository.findById(request.getPaciente().getId());
        if (pacienteOpt.isEmpty()) {
            throw new Exception("Error: El Paciente con ID " + request.getPaciente().getId() + " no existe.");
        }

        Optional<Medico> medicoOpt = medicoRepository.findById(request.getMedico().getId());
        if (medicoOpt.isEmpty()) {
            throw new Exception("Error: El Médico con ID " + request.getMedico().getId() + " no existe.");
        }

        Medico medico = medicoOpt.get();
        Paciente paciente = pacienteOpt.get();

        String fechaActual;
        try {
            String url = "http://worldclockapi.com/api/json/utc/now";
            
            Map<String, Object> respuesta = restTemplate.getForObject(url, Map.class);
            
            fechaActual = (String) respuesta.get("currentDateTime");
        } catch (Exception e) {
            fechaActual = new Date().toString();
            System.out.println("API Externa falló, usando fecha local.");
        }

        Double precioTotal = medico.getHonorario() * 1.15;

        Cita nuevaCita = new Cita();
        nuevaCita.setPaciente(paciente);
        nuevaCita.setMedico(medico);
        nuevaCita.setFechaCreacion(fechaActual);
        nuevaCita.setPrecioTotal(precioTotal);

        return citaRepository.save(nuevaCita);
    }
}