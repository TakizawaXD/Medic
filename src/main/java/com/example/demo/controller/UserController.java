
package com.example.demo.controller;

import com.example.demo.modelo.Usuario;
import com.example.demo.servicio.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UsuarioServicio usuarioServicio;

    @Autowired
    public UserController(UsuarioServicio usuarioServicio) {
        this.usuarioServicio = usuarioServicio;
    }

    @PostMapping
    public Usuario createUser(@RequestBody Usuario user) {
        return usuarioServicio.crearUsuario(user);
    }

    @GetMapping
    public List<Usuario> getAllUsers() {
        return usuarioServicio.obtenerTodosLosUsuarios();
    }

    @GetMapping("/{id}")
    public Usuario getUserById(@PathVariable UUID id) {
        return usuarioServicio.obtenerUsuarioPorId(id).orElse(null);
    }
}
