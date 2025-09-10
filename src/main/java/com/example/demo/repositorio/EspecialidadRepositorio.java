
package com.example.demo.repositorio;

import com.example.demo.modelo.Especialidad;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface EspecialidadRepositorio extends JpaRepository<Especialidad, UUID> {
}
