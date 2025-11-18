package com.coderhouse.dto;

public class CitaRequestDTO {
    
    private PacienteDTO paciente;
    private MedicoDTO medico;

    public PacienteDTO getPaciente() { return paciente; }
    public void setPaciente(PacienteDTO paciente) { this.paciente = paciente; }

    public MedicoDTO getMedico() { return medico; }
    public void setMedico(MedicoDTO medico) { this.medico = medico; }

    public static class PacienteDTO {
        private Long id;
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
    }

    public static class MedicoDTO {
        private Long id;
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
    }
}