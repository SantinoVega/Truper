package com.truper.truper.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.truper.truper.model.OrdenCompraDTO;

public interface IOrdenCompraService {

    OrdenCompraDTO guardar(OrdenCompraDTO request) throws JsonProcessingException;

    OrdenCompraDTO getOrden(Long id);

    OrdenCompraDTO update(OrdenCompraDTO request);
}
