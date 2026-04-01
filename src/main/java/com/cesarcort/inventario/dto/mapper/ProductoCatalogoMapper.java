package com.cesarcort.inventario.dto.mapper;

import org.springframework.stereotype.Component;

import com.cesarcort.inventario.dto.response.ProductoCatalogo;
import com.cesarcort.inventario.entidades.Producto;

@Component
public class ProductoCatalogoMapper {

    public ProductoCatalogo toCatalogo(Producto producto) {

        Integer stockActual = 0;

        if (producto.getInventario() != null) {
            stockActual = producto.getInventario().getCantidadActual();
        }

        return ProductoCatalogo.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .descripcion(producto.getDescripcion())
                .categoria(
                        producto.getCategoria() != null 
                            ? producto.getCategoria().getNombre() 
                            : null
                )
                .categoriaId(
                        producto.getCategoria() != null 
                            ? producto.getCategoria().getId() 
                            : null
                )
                .precioVenta(producto.getPrecioVenta())

                .imagenUrl(producto.getImagenUrl())
                
                .disponible(stockActual != null && stockActual > 0)

                .build();
    }
}
