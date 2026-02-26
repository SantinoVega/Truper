package com.truper.truper.model;

import com.truper.truper.entity.OrdenEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductoDTO {
    private Long id;
    private String codigo;
    private String descripcion;
    private Double precio;
    private OrdenCompraDTO orden;
}
