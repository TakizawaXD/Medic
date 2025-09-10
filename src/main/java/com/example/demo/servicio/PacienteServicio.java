
package com.example.demo.servicio;

import com.example.demo.modelo.Paciente;
import com.example.demo.repositorio.PacienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PacienteServicio {

    private final PacienteRepositorio pacienteRepositorio;

    @Autowired
    public PacienteServicio(PacienteRepositorio pacienteRepositorio) {
        this.pacienteRepositorio = pacienteRepositorio;
    }

    public Paciente crearPaciente(Paciente paciente) {
        return pacienteRepositorio.save(paciente);
    }

    public Optional<Paciente> obtenerPacientePorId(UUID id) {
        return pacienteRepositorio.findById(id);
    }

    public List<Paciente> obtenerTodosLosPacientes() {
        return pacienteRepositorio.findAll();
    }

    public Paciente actualizarPaciente(UUID id, Paciente detallesPaciente) {
        Paciente paciente = pacienteRepositorio.findById(id).orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        paciente.setHistorialMedico(detallesPaciente.getHistorialMedico());
        return pacienteRepositorio.save(paciente);
    }

    public void eliminarPaciente(UUID id) {
        pacienteRepositorio.deleteById(id);
    }
}
