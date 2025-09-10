
package com.example.demo.servicio;

import com.example.demo.modelo.Cita;
import com.example.demo.repositorio.CitaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CitaServicio {

    private final CitaRepositorio citaRepositorio;

    @Autowired
    public CitaServicio(CitaRepositorio citaRepositorio) {
        this.citaRepositorio = citaRepositorio;
    }

    public Cita crearCita(Cita cita) {
        return citaRepositorio.save(cita);
    }

    public Optional<Cita> obtenerCitaPorId(UUID id) {
        return citaRepositorio.findById(id);
    }

    public List<Cita> obtenerTodasLasCitas() {
        return citaRepositorio.findAll();
    }

    public Cita actualizarCita(UUID id, Cita detallesCita) {
        Cita cita = citaRepositorio.findById(id).orElseThrow(() -> new RuntimeException("Cita no encontrada"));
        cita.setFechaCita(detallesCita.getFechaCita());
        cita.setMotivo(detallesCita.getMotivo());
        cita.setEstado(detallesCita.getEstado());
        return citaRepositorio.save(cita);
    }

    public void eliminarCita(UUID id) {
        citaRepositorio.deleteById(id);
    }
}
