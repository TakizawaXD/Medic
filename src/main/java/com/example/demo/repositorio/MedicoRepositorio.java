
package com.example.demo.repositorio;

import com.example.demo.modelo.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface MedicoRepositorio extends JpaRepository<Medico, UUID> {
}
