package com.pagoflex.compromisos.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.pagoflex.compromisos.dto.PagoRequestDTO;
import com.pagoflex.compromisos.dto.PagoResponseDTO;
import com.pagoflex.compromisos.mapper.PagoMapper;
import com.pagoflex.compromisos.model.Compromiso;
import com.pagoflex.compromisos.model.EstadoCompromiso;
import com.pagoflex.compromisos.model.Pago;
import com.pagoflex.compromisos.repository.CompromisoRepository;
import com.pagoflex.compromisos.repository.PagoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PagoService {
    private final PagoRepository repository;
    private final CompromisoRepository compromisoRepository;
    private final PagoMapper mapper;

    public List<PagoResponseDTO> listar() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    public PagoResponseDTO buscarPorId(Long id){
        Pago pago = repository.findById(id).orElseThrow(() -> new RuntimeException("Pago no encontrado."));

        return mapper.toDTO(pago);
    }

    public PagoResponseDTO crear(PagoRequestDTO request){
        Compromiso compromiso = compromisoRepository.findById(request.getCompromisoId()).orElseThrow(() -> new RuntimeException("Compromiso no encontrado."));

        if(compromiso.getEstado() == EstadoCompromiso.PAGADO){
            throw new RuntimeException("El compromiso ya fue pagado.");
        }

        Pago pago = mapper.toEntity(request);

        pago.setCompromiso(compromiso);

        pago.setFechaHora(LocalDateTime.now());

        compromiso.setEstado(EstadoCompromiso.PAGADO);

        compromisoRepository.save(compromiso);

        Pago guardado = repository.save(pago);

        return mapper.toDTO(guardado);
    }

    public PagoResponseDTO actualizar(Long id, PagoRequestDTO request){
        Pago pago = repository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro ese pago."));

        pago.setMontoPagado(request.getMontoPagado());
        pago.setFechaHora(request.getFechaHora());
        pago.setMedioId(request.getMedioId());

        Pago actualizado = repository.save(pago);

        return mapper.toDTO(actualizado);
    }

    public void eliminar(Long id){
        if(!repository.existsById(id)){
            throw new RuntimeException("Pago no encontrado.");
        }

        repository.deleteById(id);
    }
}
