package com.example.demo.servicio;

import com.example.demo.modelo.ExpedienteMedico;
import com.example.demo.repositorio.ExpedienteMedicoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ExpedienteMedicoServicio {

    private final ExpedienteMedicoRepositorio expedienteMedicoRepositorio;

    @Autowired
    public ExpedienteMedicoServicio(ExpedienteMedicoRepositorio expedienteMedicoRepositorio) {
        this.expedienteMedicoRepositorio = expedienteMedicoRepositorio;
    }

    public ExpedienteMedico crearExpedienteMedico(ExpedienteMedico expedienteMedico) {
        return expedienteMedicoRepositorio.save(expedienteMedico);
    }

    public Optional<ExpedienteMedico> obtenerExpedienteMedicoPorId(UUID id) {
        return expedienteMedicoRepositorio.findById(id);
    }

    public List<ExpedienteMedico> obtenerTodosLosExpedientesMedicos() {
        return expedienteMedicoRepositorio.findAll();
    }

    public ExpedienteMedico actualizarExpedienteMedico(UUID id, ExpedienteMedico detallesExpedienteMedico) {
        ExpedienteMedico expedienteMedico = expedienteMedicoRepositorio.findById(id).orElseThrow(() -> new RuntimeException("Expediente medico no encontrado"));
        expedienteMedico.setDiagnostico(detallesExpedienteMedico.getDiagnostico());
        expedienteMedico.setPrescripcion(detallesExpedienteMedico.getPrescripcion());
        expedienteMedico.setNotas(detallesExpedienteMedico.getNotas());
        return expedienteMedicoRepositorio.save(expedienteMedico);
    }

    public void eliminarExpedienteMedico(UUID id) {
        expedienteMedicoRepositorio.deleteById(id);
    }
}
