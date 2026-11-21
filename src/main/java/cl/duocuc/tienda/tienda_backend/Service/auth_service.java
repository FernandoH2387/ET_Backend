package cl.duocuc.tienda.tienda_backend.Service;

import cl.duocuc.tienda.tienda_backend.DTO.auth_response;
import cl.duocuc.tienda.tienda_backend.DTO.login_request;
import cl.duocuc.tienda.tienda_backend.DTO.registro_request;
import cl.duocuc.tienda.tienda_backend.Model.rol_model;
import cl.duocuc.tienda.tienda_backend.Model.usuario_model;
import cl.duocuc.tienda.tienda_backend.Repository.usuario_repository;
import cl.duocuc.tienda.tienda_backend.Security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class auth_service {

    private final usuario_repository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public auth_response login(login_request request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getCorreo(), request.getPassword())
        );

        usuario_model usuario = usuarioRepository.findByCorreo(request.getCorreo())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        String token = jwtUtil.generateToken(usuario.getCorreo(), usuario.getRol().name());

        return new auth_response(
                token,
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getRol().name()
        );
    }

    public auth_response registrar(registro_request request) {
        if (usuarioRepository.existsByCorreo(request.getCorreo())) {
            throw new RuntimeException("El correo ya está registrado");
        }

        usuario_model nuevoUsuario = new usuario_model();
        nuevoUsuario.setNombre(request.getNombre());
        nuevoUsuario.setCorreo(request.getCorreo());
        nuevoUsuario.setPassword(passwordEncoder.encode(request.getPassword()));
        nuevoUsuario.setRol(rol_model.CLIENTE);

        usuario_model guardado = usuarioRepository.save(nuevoUsuario);
        String token = jwtUtil.generateToken(guardado.getCorreo(), guardado.getRol().name());

        return new auth_response(
                token,
                guardado.getId(),
                guardado.getNombre(),
                guardado.getCorreo(),
                guardado.getRol().name()
        );
    }
}