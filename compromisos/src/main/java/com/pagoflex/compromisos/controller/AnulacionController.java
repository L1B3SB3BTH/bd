package com.pagoflex.compromisos.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pagoflex.compromisos.dto.AnulacionRequestDTO;
import com.pagoflex.compromisos.dto.AnulacionResponseDTO;
import com.pagoflex.compromisos.service.AnulacionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/anulaciones")
@RequiredArgsConstructor
@Tag(name = "anulaciones", description = "Gestión de anulaciones")
public class AnulacionController {
    private final AnulacionService service;

    @GetMapping
    @Operation(summary = "Listar todas las anulaciones")
    public ResponseEntity<List<AnulacionResponseDTO>> listar(){
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar anulacion por id")
    public ResponseEntity<AnulacionResponseDTO> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear una anulación")
    public ResponseEntity<AnulacionResponseDTO> crear(@RequestBody AnulacionRequestDTO request){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una anulación")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }

}