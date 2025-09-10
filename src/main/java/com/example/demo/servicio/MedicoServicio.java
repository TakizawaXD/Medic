
package com.example.demo.servicio;

import com.example.demo.modelo.Medico;
import com.example.demo.repositorio.MedicoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class MedicoServicio {

    private final MedicoRepositorio medicoRepositorio;

    @Autowired
    public MedicoServicio(MedicoRepositorio medicoRepositorio) {
        this.medicoRepositorio = medicoRepositorio;
    }

    public Medico crearMedico(Medico medico) {
        return medicoRepositorio.save(medico);
    }

    public Optional<Medico> obtenerMedicoPorId(UUID id) {
        return medicoRepositorio.findById(id);
    }

    public List<Medico> obtenerTodosLosMedicos() {
        return medicoRepositorio.findAll();
    }

    public Medico actualizarMedico(UUID id, Medico detallesMedico) {
        Medico medico = medicoRepositorio.findById(id).orElseThrow(() -> new RuntimeException("Medico no encontrado"));
        medico.setCalificaciones(detallesMedico.getCalificaciones());
        return medicoRepositorio.save(medico);
    }

    public void eliminarMedico(UUID id) {
        medicoRepositorio.deleteById(id);
    }
}
