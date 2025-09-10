
package com.example.demo.config;

import com.example.demo.modelo.Especialidad;
import com.example.demo.modelo.Medico;
import com.example.demo.modelo.Rol;
import com.example.demo.modelo.Usuario;
import com.example.demo.repositorio.EspecialidadRepositorio;
import com.example.demo.repositorio.MedicoRepositorio;
import com.example.demo.repositorio.RolRepositorio;
import com.example.demo.repositorio.UsuarioRepositorio;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Component
public class DataLoader implements CommandLineRunner {

    private final UsuarioRepositorio usuarioRepositorio;
    private final RolRepositorio rolRepositorio;
    private final MedicoRepositorio medicoRepositorio;
    private final EspecialidadRepositorio especialidadRepositorio;

    public DataLoader(UsuarioRepositorio usuarioRepositorio, RolRepositorio rolRepositorio,
                      MedicoRepositorio medicoRepositorio, EspecialidadRepositorio especialidadRepositorio) {
        this.usuarioRepositorio = usuarioRepositorio;
        this.rolRepositorio = rolRepositorio;
        this.medicoRepositorio = medicoRepositorio;
        this.especialidadRepositorio = especialidadRepositorio;
    }

    @Override
    public void run(String... args) throws Exception {
        // Crear roles
        Rol rolAdmin = new Rol();
        rolAdmin.setNombre("ADMIN");
        rolRepositorio.save(rolAdmin);

        Rol rolMedico = new Rol();
        rolMedico.setNombre("MEDICO");
        rolRepositorio.save(rolMedico);

        Rol rolPaciente = new Rol();
        rolPaciente.setNombre("PACIENTE");
        rolRepositorio.save(rolPaciente);

        // Crear usuario administrador
        Usuario admin = new Usuario();
        admin.setNombre("Admin User");
        admin.setEmail("admin@example.com");
        admin.setContrasena("password"); // En una aplicación real, esto debería estar encriptado
        admin.setRol(rolAdmin);
        usuarioRepositorio.save(admin);

        // Crear especialidades
        Especialidad cardiologia = new Especialidad();
        cardiologia.setNombre("Cardiología");
        especialidadRepositorio.save(cardiologia);

        Especialidad dermatologia = new Especialidad();
        dermatologia.setNombre("Dermatología");
        especialidadRepositorio.save(dermatologia);

        // Crear médico 1
        Usuario usuarioMedico1 = new Usuario();
        usuarioMedico1.setNombre("Dr. Juan Perez");
        usuarioMedico1.setEmail("juan.perez@example.com");
        usuarioMedico1.setContrasena("password");
        usuarioMedico1.setRol(rolMedico);
        usuarioRepositorio.save(usuarioMedico1);

        Medico medico1 = new Medico();
        medico1.setUsuario(usuarioMedico1);
        medico1.setCedulaProfesional("12345");
        medico1.setEspecialidades(Collections.singleton(cardiologia));
        medicoRepositorio.save(medico1);

        // Crear médico 2
        Usuario usuarioMedico2 = new Usuario();
        usuarioMedico2.setNombre("Dra. Ana Gomez");
        usuarioMedico2.setEmail("ana.gomez@example.com");
        usuarioMedico2.setContrasena("password");
        usuarioMedico2.setRol(rolMedico);
        usuarioRepositorio.save(usuarioMedico2);
        
        Set<Especialidad> especialidadesDermatologia = new HashSet<>();
        especialidadesDermatologia.add(dermatologia);

        Medico medico2 = new Medico();
        medico2.setUsuario(usuarioMedico2);
        medico2.setCedulaProfesional("67890");
        medico2.setEspecialidades(especialidadesDermatologia);
        medicoRepositorio.save(medico2);

        System.out.println("Datos de ejemplo cargados.");
    }
}
