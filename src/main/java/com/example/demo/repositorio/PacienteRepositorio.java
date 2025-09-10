
package com.example.demo.repositorio;

import com.example.demo.modelo.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface PacienteRepositorio extends JpaRepository<Paciente, UUID> {
}
