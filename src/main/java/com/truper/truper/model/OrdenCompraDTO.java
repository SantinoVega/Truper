package com.truper.truper.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrdenCompraDTO {
    private Long id;
    private String  fecha;
    private Double total;
    private SucursalDTO sucursal;
    private List<ProductoDTO> listaProducto = new ArrayList<>();
}
