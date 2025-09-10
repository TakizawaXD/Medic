
package com.example.demo.repositorio;

import com.example.demo.modelo.Archivo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface ArchivoRepositorio extends JpaRepository<Archivo, UUID> {
}
