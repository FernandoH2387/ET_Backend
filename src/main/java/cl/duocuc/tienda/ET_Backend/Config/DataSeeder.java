package cl.duocuc.tienda.ET_Backend.Config;

import cl.duocuc.tienda.ET_Backend.Model.Product_Model;
import cl.duocuc.tienda.ET_Backend.Repository.Product_Repository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initProducts(Product_Repository productRepository) {
        return args -> {
            List<Product_Model> seedProducts = List.of(
                    new Product_Model(
                            "Teclado Mecánico RGB TKL",
                            "Switches táctiles, retroiluminación RGB y cable mallado desmontable.",
                            "Periféricos",
                            54990,
                            15,
                            "/img/perifericos/Teclado_RGB_TKL.png"
                    ),
                    new Product_Model(
                            "Mouse Gamer Inalámbrico 25K",
                            "Sensor óptico de alta precisión, baja latencia y batería recargable.",
                            "Periféricos",
                            42990,
                            20,
                            "/img/perifericos/Mouse_Inalambrico.png"
                    ),
                    new Product_Model(
                            "PlayStation 5",
                            "Consola de nueva generación con SSD ultrarrápido, audio 3D y soporte 4K.",
                            "Consolas",
                            599990,
                            8,
                            "/img/consolas/PlayStation_5.png"
                    ),
                    new Product_Model(
                            "Nintendo Switch 2",
                            "Consola híbrida de nueva generación con pantalla de alta definición y controles desmontables.",
                            "Consolas",
                            549990,
                            10,
                            "/img/consolas/Nintendo_Switch_2.webp"
                    ),
                    new Product_Model(
                            "Nintendo Switch",
                            "Consola híbrida portátil y de sobremesa con Joy-Con inalámbricos.",
                            "Consolas",
                            319990,
                            12,
                            "/img/consolas/Nintendo_Switch.png"
                    ),
                    new Product_Model(
                            "PlayStation 2 (PS2)",
                            "Consola clásica de sobremesa con lector de DVD y catálogo retro emblemático.",
                            "Consolas",
                            89990,
                            5,
                            "/img/consolas/Ps2.png"
                    ),
                    new Product_Model(
                            "PlayStation 4 Fat",
                            "Modelo original de PlayStation 4 con amplio catálogo de juegos.",
                            "Consolas",
                            249990,
                            7,
                            "/img/consolas/PS4_Fat.png"
                    ),
                    new Product_Model(
                            "PlayStation 4 Slim",
                            "Versión compacta y silenciosa de PlayStation 4.",
                            "Consolas",
                            269990,
                            9,
                            "/img/consolas/PS4_Slim.png"
                    ),
                    new Product_Model(
                            "PC GAMER AMD RYZEN 5 5500 / RTX 5060 / 16GB RAM 3200 Mhz / 1TB SSD M.2",
                            "AMD Ryzen 5 5500, RTX 5060, 16GB RAM 3200 MHz y 1TB SSD M.2 NVMe.",
                            "PC Gamer",
                            849990,
                            6,
                            "/img/pc_gamer/PC_GAMER_AMD_RYZEN_5_5500.jpg"
                    ),
                    new Product_Model(
                            "PC GAMER - AMD Ryzen 5 5500 - RTX 3050 LP 6GB - RAM 16GB DDR4 - SSD M.2 512GB",
                            "AMD Ryzen 5 5500, RTX 3050 LP 6GB, 16GB RAM DDR4 y SSD M.2 512GB.",
                            "PC Gamer",
                            649990,
                            8,
                            "/img/pc_gamer/PC_GAMER_AMD_RYZEN_5.webp"
                    ),
                    new Product_Model(
                            "Pc Gamer Ryzen 7 5700G | 16GB | 500GB SSD | A520 | Win11",
                            "AMD Ryzen 7 5700G, placa A520, 16GB RAM, 500GB SSD y Windows 11.",
                            "PC Gamer",
                            579990,
                            7,
                            "/img/pc_gamer/PC_Gamer_Ryzen_7_5700G.jpg"
                    ),
                    new Product_Model(
                            "PC Gamer Intel i3 12100F | RTX 3050 | 16GB RAM | 500GB SSD | Windows 11",
                            "Intel Core i3-12100F, RTX 3050, 16GB RAM, 500GB SSD y Windows 11.",
                            "PC Gamer",
                            619990,
                            9,
                            "/img/pc_gamer/PC_Gamer_Inntel_i3_12100F.jpg"
                    ),
                    new Product_Model(
                            "Kingston Fury Beast RGB DDR4 8GB 3200MHz Memoria RAM Gamer Desktop",
                            "Memoria RAM DDR4 de 8GB a 3200MHz con iluminación RGB para PC de escritorio.",
                            "Componentes",
                            29990,
                            20,
                            "/img/componentes/Kingstone_Fury_Beast.webp"
                    ),
                    new Product_Model(
                            "Memoria Ram Corsair Vengeance Rgb 32gb (2x16gb) Ddr4 3200mhz",
                            "Kit dual channel 32GB (2x16GB) DDR4 3200MHz con iluminación RGB dinámica.",
                            "Componentes",
                            89990,
                            14,
                            "/img/componentes/Vengance_RGB_Pro.webp"
                    ),
                    new Product_Model(
                            "Memoria RAM X-Micro 16 GB DDR4 3200 MHz U-DIMM Heatsink",
                            "Módulo DDR4 de 16GB a 3200MHz U-DIMM con disipador térmico.",
                            "Componentes",
                            44990,
                            18,
                            "/img/componentes/X-Micro_16GB.avif"
                    ),
                    new Product_Model(
                            "CPU AMD Ryzen 9 9900X (AM5)",
                            "Procesador de alto rendimiento socket AM5 para gaming y creación de contenido.",
                            "Componentes",
                            469990,
                            8,
                            "/img/componentes/AMD_CPU_Ryzen9.jpg"
                    ),
                    new Product_Model(
                            "Procesador Intel Core I3-10100F",
                            "Procesador de 4 núcleos / 8 hilos para socket LGA1200 (requiere tarjeta gráfica dedicada).",
                            "Componentes",
                            79990,
                            15,
                            "/img/componentes/Intel_Core_I3.jpg"
                    ),
                    new Product_Model(
                            "Procesador de escritorio Intel Core i9-10900KF 10 núcleos hasta 5,3 GHz desbloqueado sin procesador Gráficos LGA1200 (chipset Intel serie 400) 125W",
                            "10 núcleos, hasta 5.3 GHz, multiplicador desbloqueado, LGA1200, chipset serie 400, 125W.",
                            "Componentes",
                            389990,
                            6,
                            "/img/componentes/Intel_Core_i9.jpg"
                    ),
                    new Product_Model(
                            "Procesador Intel Core 2 Duo E7500 (LGA775, Dual Core, 2.93GHz)",
                            "Procesador clásico Dual Core a 2.93GHz para plataforma LGA775.",
                            "Componentes",
                            19990,
                            10,
                            "/img/componentes/Intel_Core_2_Duo.webp"
                    ),
                    new Product_Model(
                            "MSI GeForce RTX 5070 12G VENTUS 2X | Tarjeta Gráfica",
                            "Tarjeta gráfica MSI GeForce RTX 5070 12GB GDDR7 con refrigeración dual fan Ventus 2X.",
                            "Componentes",
                            679990,
                            7,
                            "/img/componentes/MSI_GeForce_RTX.avif"
                    ),
                    new Product_Model(
                            "AsRock X570 Phantom Gaming-ITX/TB3",
                            "Placa madre mini-ITX AMD X570 con soporte Thunderbolt 3 y conectividad de alta velocidad.",
                            "Componentes",
                            239990,
                            5,
                            "/img/componentes/AsRock_X570.webp"
                    ),
                    new Product_Model(
                            "Headset Gaming Surround 7.1",
                            "Almohadillas respirables, micrófono con cancelación de ruido y sonido envolvente.",
                            "Audio",
                            39990,
                            18,
                            "/img/Logo.png"
                    ),
                    new Product_Model(
                            "Resident Evil Requiem (PS5)",
                            "Survival horror en nueva generación con gráficos de alta fidelidad y audio 3D.",
                            "Juegos",
                            64990,
                            12,
                            "/img/juegos/RE_Requiem_Ps5.jpg"
                    ),
                    new Product_Model(
                            "Resident Evil Requiem (Xbox)",
                            "Edición para Xbox con rendimiento optimizado y atmósfera de terror intensiva.",
                            "Juegos",
                            64990,
                            10,
                            "/img/juegos/RE_Requiem_Xbox.jpg"
                    ),
                    new Product_Model(
                            "Resident Evil 4 (PS2)",
                            "Clásico de acción y survival horror que marcó un antes y un después en la saga.",
                            "Juegos",
                            24990,
                            8,
                            "/img/juegos/Re4_PS2.webp"
                    ),
                    new Product_Model(
                            "Resident Evil 7 Biohazard (PS4)",
                            "Terror en primera persona en una mansión abandonada con tensión constante.",
                            "Juegos",
                            29990,
                            14,
                            "/img/juegos/Resident_evil_7_PS4.jpg"
                    ),
                    new Product_Model(
                            "Silent Hill 2 (PS2)",
                            "Clásico psicológico de terror y misterio con banda sonora icónica.",
                            "Juegos",
                            27990,
                            7,
                            "/img/juegos/Silent_Hill_2_ps2.jpg"
                    ),
                    new Product_Model(
                            "Silent Hill 2 Remake",
                            "Reconstrucción moderna con iluminación renovada, cámara inmersiva y terror psicológico.",
                            "Juegos",
                            59990,
                            11,
                            "/img/juegos/Silent_Hill_2_Remake.jpg"
                    ),
                    new Product_Model(
                            "Super Mario Odyssey",
                            "Aventura de plataformas 3D llena de mundos creativos y mecánicas variadas.",
                            "Juegos",
                            54990,
                            16,
                            "/img/juegos/Super_Mario_Odyssey.jpg"
                    ),
                    new Product_Model(
                            "The Legend of Zelda: Ocarina of Time Remake",
                            "Aventura épica de exploración, mazmorras y puzzles en un mundo clásico reinventado.",
                            "Juegos",
                            59990,
                            9,
                            "/img/juegos/Zelda_OOT_Remake.webp"
                    ),
                    new Product_Model(
                            "The Legend of Zelda: Tears of the Kingdom (S2)",
                            "Exploración libre por cielos, superficie y subsuelo con construcción creativa.",
                            "Juegos",
                            64990,
                            13,
                            "/img/juegos/Zelda_TOTK_S2.webp"
                    ),
                    new Product_Model(
                            "The Legend of Zelda: Tears of the Kingdom (Switch)",
                            "La secuela de Breath of the Wild para Nintendo Switch con libertad total de juego.",
                            "Juegos",
                            59990,
                            15,
                            "/img/juegos/Zelda_TOTK_Switch.webp"
                    )
            );

            Map<String, Product_Model> existingByName = productRepository.findAll().stream()
                    .filter(p -> p.getName() != null)
                    .collect(Collectors.toMap(
                            p -> p.getName().trim().toLowerCase(),
                            p -> p,
                            (first, second) -> first
                    ));

            for (Product_Model item : seedProducts) {
                Product_Model existing = existingByName.get(item.getName().trim().toLowerCase());
                if (existing != null) {
                    existing.setDescription(item.getDescription());
                    existing.setCategory(item.getCategory());
                    existing.setPrice(item.getPrice());
                    existing.setImageUrl(item.getImageUrl());
                    productRepository.save(existing);
                } else {
                    productRepository.save(item);
                }
            }
        };
    }
}