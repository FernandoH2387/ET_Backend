package cl.duocuc.tienda.tienda_backend.Swagger;

import cl.duocuc.tienda.tienda_backend.Model.categoria_model;
import cl.duocuc.tienda.tienda_backend.Model.producto_model;
import cl.duocuc.tienda.tienda_backend.Model.rol_model;
import cl.duocuc.tienda.tienda_backend.Model.usuario_model;
import cl.duocuc.tienda.tienda_backend.Repository.categoria_repository;
import cl.duocuc.tienda.tienda_backend.Repository.producto_repository;
import cl.duocuc.tienda.tienda_backend.Repository.usuario_repository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final usuario_repository usuarioRepository;
    private final categoria_repository categoriaRepository;
    private final producto_repository productoRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() == 0) {
            usuarioRepository.save(new usuario_model(null, "Administrador Retro", "admin@retro.cl", passwordEncoder.encode("admin123"), rol_model.ADMIN));
            usuarioRepository.save(new usuario_model(null, "Vendedor Tienda", "vendedor@retro.cl", passwordEncoder.encode("vendedor123"), rol_model.VENDEDOR));
            usuarioRepository.save(new usuario_model(null, "Cliente Gamer", "cliente@retro.cl", passwordEncoder.encode("cliente123"), rol_model.CLIENTE));
        }

        if (categoriaRepository.count() == 0) {
            categoria_model consolas = categoriaRepository.save(new categoria_model(null, "Consolas", "Consolas retro y clásicas de colección"));
            categoria_model componentes = categoriaRepository.save(new categoria_model(null, "Componentes", "Controles, accesorios y periféricos"));

            if (productoRepository.count() == 0) {
                productoRepository.saveAll(List.of(
                        new producto_model(null, "Atari-2600", "Consola clásica Atari 2600 Wood 4Sw", 135000, 5, "/img/Consolas/Atari-2600-Wood-4Sw-Set.png", consolas),
                        new producto_model(null, "Nintendo Famicom", "Consola NES / Famicom original", 90000, 5, "/img/Consolas/NES-Console-Set.png", consolas),
                        new producto_model(null, "GameBoy", "Consola portátil Nintendo GameBoy clásica", 75000, 5, "/img/Consolas/Game-Boy-FL.png", consolas),
                        new producto_model(null, "GameBoy Color", "Consola portátil GameBoy Color", 80000, 5, "/img/Consolas/Nintendo-Game-Boy-Color-FL.png", consolas),
                        new producto_model(null, "Super Nintendo", "Consola SNES Modelo 1 completa", 80000, 5, "/img/Consolas/SNES-Mod1-Console-Set.png", consolas),
                        new producto_model(null, "PlayStation", "Consola PSX original con control", 46000, 5, "/img/Consolas/PSX-Console-wController.png", consolas),
                        new producto_model(null, "PlayStation Portable", "Consola portátil PSP-1000", 60000, 5, "/img/Consolas/PSP-1000.png", consolas),
                        new producto_model(null, "PlayStation Vita", "Consola portátil PS Vita Slim", 140000, 5, "/img/Consolas/PlayStation_Vita_Slim.png", consolas),
                        new producto_model(null, "PlayStation 3", "Consola Sony PlayStation 3", 120000, 5, "/img/Consolas/PS3.png", consolas),
                        new producto_model(null, "Sega Dreamcast", "Consola Sega Dreamcast Set", 140000, 5, "/img/Consolas/Sega-dreamcast-set.png", consolas),
                        new producto_model(null, "Sega Mega Drive", "Consola Sega Mega Drive JP Mk1", 70000, 5, "/img/Consolas/Sega-Mega-Drive-JP-Mk1-Console-Set.png", consolas),
                        new producto_model(null, "Nintendo Switch", "Consola Nintendo Switch con Joy-Cons", 300000, 5, "/img/Consolas/Nintendo-Switch-wJoyCons-BlRd-Standing-FL.png", consolas),
                        new producto_model(null, "Nintendo Wii", "Consola Nintendo Wii", 80000, 5, "/img/Consolas/Wii_console.png", consolas),
                        new producto_model(null, "Maquinas Arcade", "Máquina Arcade multijuegos retro", 280000, 5, "/img/Consolas/Arcade.png", consolas),
                        new producto_model(null, "Xbox", "Consola Microsoft Xbox clásica", 70000, 5, "/img/Consolas/Xbox-Console-Set.png", consolas),

                        new producto_model(null, "PlayStation 3 Dualshock", "Control inalámbrico DualShock 3", 9990, 5, "/img/Componentes/PlayStation3-DualShock3.png", componentes),
                        new producto_model(null, "PlayStation 2 Dualshock", "Control original DualShock 2", 4990, 5, "/img/Componentes/PlayStation2-DualShock2.png", componentes),
                        new producto_model(null, "Nintendo Switch Controller", "Control Pro para Nintendo Switch", 18990, 5, "/img/Componentes/Nintendo-Switch-Pro-Controller.png", componentes),
                        new producto_model(null, "PlayStation VR", "Visor de realidad virtual PSVR", 120000, 5, "/img/Componentes/psvr-product-thumbnail-01-en-14sep21.webp", componentes),
                        new producto_model(null, "PlayStation VR2", "Visor de realidad virtual PSVR2", 450000, 5, "/img/Componentes/PSVR2-thumbnail-01-en-22feb22.webp", componentes),
                        new producto_model(null, "PlayStation 4 Dualshock", "Control inalámbrico DualShock 4", 34990, 5, "/img/Componentes/ds4_controller.png", componentes),
                        new producto_model(null, "PlayStation 5 DualSense", "Control inalámbrico PS5 DualSense", 66900, 5, "/img/Componentes/PS5DUALSENSEMB.webp", componentes),
                        new producto_model(null, "Mando SNES", "Control clásico Super Nintendo", 12990, 5, "/img/Componentes/snes-controller.png", componentes),
                        new producto_model(null, "PlayStation Original Controller", "Control clásico PS1", 14990, 5, "/img/Componentes/PSX-Original-Controller.png", componentes),
                        new producto_model(null, "Cámara PlayStation 4", "Cámara periférica PS4 V2", 22990, 5, "/img/Componentes/PS4CAMERAV2_1.webp", componentes)
                ));
            }
        }
    }
}