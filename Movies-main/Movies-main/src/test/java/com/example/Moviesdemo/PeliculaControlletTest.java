package com.example.Moviesdemo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.Moviesdemo.controller.PeliculaController;
import com.example.Moviesdemo.model.Pelicula;
import com.example.Moviesdemo.service.PeliculaService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PeliculaControlletTest {

    @Mock
    private PeliculaService peliculaService;

    @InjectMocks
    private PeliculaController peliculaController;

    @Test
    void crearPelicula_retorna201_cuandoExistePelicula(){
        // Arrange - Preparar datos
        // ✅ CORRECTO: Long id, String titulo, Integer anio, Integer duracion, String genero, String sinopsis, Integer fechaEstreno, List<Resena> (null)
        Pelicula pelicula = new Pelicula(
            1L,                    // Long id
            "Memento",            // String titulo
            2000,                 // Integer anio
            113,                  // Integer duracion
            "Thriller",           // String genero
            "Un hombre persigue al asesino de su esposa", // String sinopsis
            2000,                 // Integer fechaEstreno
            null                  // List<Resena> (puede ser null o new ArrayList<>())
        );

        // Mock del servicio
        when(peliculaService.agregarPelicula(pelicula)).thenReturn(pelicula);

        // Act - Ejecutar
        ResponseEntity<Pelicula> respuesta = peliculaController.agregarPelicula(pelicula);

        // Assert - Verificar
        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertNotNull(respuesta.getBody());
        assertEquals("Memento", respuesta.getBody().getTitulo());
        assertEquals(113, respuesta.getBody().getDuracion());
    }
}