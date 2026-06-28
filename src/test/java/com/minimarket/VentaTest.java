package com.minimarket;

import com.minimarket.entity.Usuario;
import com.minimarket.entity.Venta;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class VentaTest {

    @Test
    void crearVentaCorrectamente() {

        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUsername("cajero1");

        Date fecha = new Date();

        Venta venta = new Venta();
        venta.setUsuario(usuario);
        venta.setFecha(fecha);
        venta.setDetalles(new ArrayList<>());

        assertEquals(1L, venta.getUsuario().getId());
        assertEquals("cajero1", venta.getUsuario().getUsername());
        assertEquals(fecha, venta.getFecha());
        assertNotNull(venta.getDetalles());
        assertTrue(venta.getDetalles().isEmpty());
    }
}