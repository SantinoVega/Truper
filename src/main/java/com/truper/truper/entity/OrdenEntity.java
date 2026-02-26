package com.truper.truper.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class OrdenEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "orden_id", nullable = false)
    private Long id;

    @Column(name = "fecha")
    private Date fecha;

    @Column(name = "total")
    private Double total;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "sucursal_id")
    private SucursalEntity sucursal;

    @OneToMany(mappedBy = "orden", cascade = CascadeType.ALL)
    private List<ProductoEntity> listaProducto = new ArrayList<>();

}
