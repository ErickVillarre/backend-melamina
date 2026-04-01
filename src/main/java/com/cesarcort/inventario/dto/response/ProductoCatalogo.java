package com.cesarcort.inventario.dto.response;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoCatalogo {
    private Long id;
    private String nombre;
    private String descripcion;
    private String categoria;
    private Long categoriaId;

    // Atributos visibles para el cliente
    private BigDecimal precioVenta;
    private String imagenUrl;

    // Opcional: mostrar stock solo para "disponible" o "agotado"
    private boolean disponible;
}
