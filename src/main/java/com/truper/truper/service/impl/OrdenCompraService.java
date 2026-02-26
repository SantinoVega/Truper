package com.truper.truper.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.truper.truper.entity.OrdenEntity;
import com.truper.truper.entity.ProductoEntity;
import com.truper.truper.entity.SucursalEntity;
import com.truper.truper.model.*;
import com.truper.truper.model.OrdenCompraDTO;
import com.truper.truper.model.ProductoDTO;
import com.truper.truper.repository.OrdenRepostory;
import com.truper.truper.service.IOrdenCompraService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@Slf4j
//@RequiredArgsConstructor
public class OrdenCompraService implements IOrdenCompraService {

//    private final
    @Autowired
    OrdenRepostory ordenRepostory;

    @Transactional
    @Override
    public OrdenCompraDTO guardar(OrdenCompraDTO request) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        log.info(objectMapper.writeValueAsString(request));
        SucursalEntity sucursal = new SucursalEntity();
        sucursal.setNombre(request.getSucursal().getNombre());

        List<ProductoDTO> listaProducto = request.getListaProducto();
        List<ProductoEntity> listaProductosEntity = new ArrayList<>();

        for(ProductoDTO item : listaProducto ){
            ProductoEntity producto = ProductoEntity.builder()
                    .codigo(item.getCodigo())
                    .descripcion(item.getDescripcion())
                    .precio(item.getPrecio())
                    .build();
            listaProductosEntity.add(producto);
        }


        OrdenEntity orden = OrdenEntity.builder()
                .fecha(new Date(request.getFecha()))
                .total(request.getTotal())
                .sucursal(sucursal)
                .listaProducto(listaProductosEntity)
                .build();

        OrdenEntity data = ordenRepostory.save(orden);

        return request;
    }

    public OrdenCompraDTO getOrden(Long id){
        OrdenEntity data =  ordenRepostory.findById(id).get();
        OrdenCompraDTO respuesta = OrdenCompraDTO.builder()
                .id(data.getId())
                .fecha(data.getFecha().toString())
                .sucursal(SucursalDTO.builder()
                        .nombre(data.getSucursal().getNombre())
                        .build())
                .total(data.getTotal())
                .build();
        return respuesta;
    }

    @Override
    public OrdenCompraDTO update(OrdenCompraDTO request) {

        return null;
    }

}
