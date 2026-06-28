package com.minimarket;

import com.minimarket.entity.Inventario;
import com.minimarket.entity.Producto;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class InventarioTest {

    @Test
    void registrarMovimientoInventarioCorrectamente() {

        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Bebida");
        producto.setPrecio(1200.0);
        producto.setStock(10);

        Date fecha = new Date();

        Inventario inventario = new Inventario();
        inventario.setProducto(producto);
        inventario.setCantidad(5);
        inventario.setTipoMovimiento("Entrada");
        inventario.setFechaMovimiento(fecha);

        assertEquals(1L, inventario.getProducto().getId());
        assertEquals("Bebida", inventario.getProducto().getNombre());
        assertEquals(5, inventario.getCantidad());
        assertEquals("Entrada", inventario.getTipoMovimiento());
        assertEquals(fecha, inventario.getFechaMovimiento());
    }
}