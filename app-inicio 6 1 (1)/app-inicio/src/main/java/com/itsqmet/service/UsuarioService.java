package com.itsqmet.service;

import com.itsqmet.entity.Usuario;
import com.itsqmet.repostitory.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // LISTAR usuarios
    public List<Usuario> mostrarUsuario() {
        return usuarioRepository.findAll();
    }

    // BUSCAR por ID
    public Optional<Usuario> buscarUsuarioById(Long id) {
        return usuarioRepository.findById(id);
    }

    // BUSCAR por username (LOGIN)
    public Optional<Usuario> buscarPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }

    // GUARDAR usuario
    public Usuario guardarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    // ACTUALIZAR usuario
    public Usuario actualizarUsuario(Long id, Usuario usuario) {
        Usuario usuarioExistente = buscarUsuarioById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Usuario no existe"));

        usuarioExistente.setUsername(usuario.getUsername());
        usuarioExistente.setUsername(usuario.getUsername());
        usuarioExistente.setPassword(usuario.getPassword());
        usuarioExistente.setRol(usuario.getRol());

        return usuarioRepository.save(usuarioExistente);
    }

    // ELIMINAR usuario
    public void eliminarUsuario(Long id) {
        Usuario usuario = buscarUsuarioById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Usuario no existe"));
        usuarioRepository.delete(usuario);
    }
}
