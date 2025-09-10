
package com.example.demo.repositorio;

import com.example.demo.modelo.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface CitaRepositorio extends JpaRepository<Cita, UUID> {
}
