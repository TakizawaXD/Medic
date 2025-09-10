
package com.example.demo.servicio;

import com.example.demo.modelo.Usuario;
import com.example.demo.repositorio.UsuarioRepositorio;
import com.example.demo.repositorio.RolRepositorio;
import com.example.demo.modelo.Rol;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UsuarioServicio {

    private final UsuarioRepositorio usuarioRepositorio;
    private final RolRepositorio rolRepositorio;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UsuarioServicio(UsuarioRepositorio usuarioRepositorio, RolRepositorio rolRepositorio, PasswordEncoder passwordEncoder) {
        this.usuarioRepositorio = usuarioRepositorio;
        this.rolRepositorio = rolRepositorio;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario crearUsuario(Usuario usuario) {
        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        return usuarioRepositorio.save(usuario);
    }

    public Optional<Usuario> obtenerUsuarioPorId(UUID id) {
        return usuarioRepositorio.findById(id);
    }

    public Optional<Usuario> obtenerUsuarioPorEmail(String email) {
        return usuarioRepositorio.findByEmail(email);
    }

    public List<Usuario> obtenerTodosLosUsuarios() {
        return usuarioRepositorio.findAll();
    }

    public Usuario actualizarUsuario(UUID id, Usuario detallesUsuario) {
        Usuario usuario = usuarioRepositorio.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        usuario.setNombre(detallesUsuario.getNombre());
        // TODO: add other fields
        return usuarioRepositorio.save(usuario);
    }

    public void eliminarUsuario(UUID id) {
        usuarioRepositorio.deleteById(id);
    }

    public Usuario asignarRolAUsuario(UUID usuarioId, Integer rolId) {
        Usuario usuario = usuarioRepositorio.findById(usuarioId).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Rol rol = rolRepositorio.findById(rolId).orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        // TODO: fix this
        // usuario.getRoles().add(rol);
        return usuarioRepositorio.save(usuario);
    }
}
