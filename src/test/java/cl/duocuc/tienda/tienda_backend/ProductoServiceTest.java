package cl.duocuc.tienda.tienda_backend;

import cl.duocuc.tienda.tienda_backend.Model.categoria_model;
import cl.duocuc.tienda.tienda_backend.Model.producto_model;
import cl.duocuc.tienda.tienda_backend.Repository.categoria_repository;
import cl.duocuc.tienda.tienda_backend.Repository.producto_repository;
import cl.duocuc.tienda.tienda_backend.Service.producto_service;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private producto_repository productoRepository;

    @Mock
    private categoria_repository categoriaRepository;

    @InjectMocks
    private producto_service productoService;

    @Test
    void listarProductos_debeRetornarListaDeProductos() {
        producto_model p1 = new producto_model();
        p1.setId(1L);
        p1.setNombre("PlayStation 2");
        p1.setPrecio(350000);
        p1.setStock(5);

        when(productoRepository.findAll()).thenReturn(List.of(p1));

        List<producto_model> resultado = productoService.listarTodos();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("PlayStation 2", resultado.get(0).getNombre());
        verify(productoRepository, times(1)).findAll();
    }

    @Test
    void buscarPorId_cuandoNoExiste_debeLanzarExcepcion() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> productoService.obtenerPorId(99L));
    }
}