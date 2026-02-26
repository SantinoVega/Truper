package com.truper.truper.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.truper.truper.model.OrdenCompraDTO;
import com.truper.truper.service.IOrdenCompraService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("truper")
//@RequiredArgsConstructor
public class OrdenCompraController {

    @Autowired
    IOrdenCompraService ordenCompraService;

    @Operation(summary = "Endpoint que guarda una orden de compra de una sucursal, con productos")
    @PostMapping
    public ResponseEntity<OrdenCompraDTO> guardar(@RequestBody OrdenCompraDTO request) throws JsonProcessingException {
        OrdenCompraDTO respuesta = ordenCompraService.guardar(request);

        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    @Operation(summary = "Endpoint que consulta una orden de compra de una sucursal, con productos")
    @GetMapping("/{id}")
    public ResponseEntity<OrdenCompraDTO> get(@PathVariable Long id) throws JsonProcessingException {
        OrdenCompraDTO respuesta = ordenCompraService.getOrden(id);

        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    @Operation(summary = "Endpoint que actualiza una orden de compra de una sucursal, con productos")
    @PutMapping
    public ResponseEntity<OrdenCompraDTO> update(@RequestBody OrdenCompraDTO request) throws JsonProcessingException {
        OrdenCompraDTO respuesta = ordenCompraService.update(request);

        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

}
