package cl.duocuc.tienda.tienda_backend.Service;

import cl.duocuc.tienda.tienda_backend.Model.rol_model;
import cl.duocuc.tienda.tienda_backend.Model.usuario_model;
import cl.duocuc.tienda.tienda_backend.Repository.usuario_repository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class usuario_service {

    private final usuario_repository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public List<usuario_model> listarTodos() {
        return usuarioRepository.findAll();
    }

    public usuario_model obtenerPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));
    }

    public usuario_model crearUsuarioConRol(String nombre, String correo, String password, rol_model rol) {
        if (usuarioRepository.existsByCorreo(correo)) {
            throw new RuntimeException("El correo ya está registrado");
        }
        usuario_model usuario = new usuario_model();
        usuario.setNombre(nombre);
        usuario.setCorreo(correo);
        usuario.setPassword(passwordEncoder.encode(password));
        usuario.setRol(rol);
        return usuarioRepository.save(usuario);
    }

    public usuario_model cambiarRol(Long id, rol_model nuevoRol) {
        usuario_model usuario = obtenerPorId(id);
        usuario.setRol(nuevoRol);
        return usuarioRepository.save(usuario);
    }

    public void eliminar(Long id) {
        usuario_model usuario = obtenerPorId(id);
        usuarioRepository.delete(usuario);
    }
}