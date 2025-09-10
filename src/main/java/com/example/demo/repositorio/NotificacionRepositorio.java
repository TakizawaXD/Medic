
package com.example.demo.repositorio;

import com.example.demo.modelo.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface NotificacionRepositorio extends JpaRepository<Notificacion, UUID> {
}
