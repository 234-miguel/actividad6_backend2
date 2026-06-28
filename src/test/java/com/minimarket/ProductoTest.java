package com.minimarket;

import com.minimarket.entity.Categoria;
import com.minimarket.entity.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    @Test
    void crearProductoCorrectamente() {

        Categoria categoria = new Categoria();
        categoria.setId(1L);

        Producto producto = new Producto();
        producto.setNombre("Arroz");
        producto.setPrecio(1500.0);
        producto.setStock(20);
        producto.setCategoria(categoria);

        assertEquals("Arroz", producto.getNombre());
        assertEquals(1500.0, producto.getPrecio());
        assertEquals(20, producto.getStock());
        assertEquals(1L, producto.getCategoria().getId());
    }
}