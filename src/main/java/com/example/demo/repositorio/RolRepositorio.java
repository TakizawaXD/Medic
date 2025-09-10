
package com.example.demo.repositorio;

import com.example.demo.modelo.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RolRepositorio extends JpaRepository<Rol, Integer> {
    Optional<Rol> findByName(String name);
}
