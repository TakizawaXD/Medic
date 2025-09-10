package com.example.demo.repositorio;

import com.example.demo.modelo.ExpedienteMedico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ExpedienteMedicoRepositorio extends JpaRepository<ExpedienteMedico, UUID> {
}
