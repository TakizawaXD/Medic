
package com.example.demo.repositorio;

import com.example.demo.modelo.HistoriaClinica;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface HistoriaClinicaRepositorio extends JpaRepository<HistoriaClinica, UUID> {
}
