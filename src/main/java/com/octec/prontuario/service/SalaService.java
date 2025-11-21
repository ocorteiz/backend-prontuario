package com.octec.prontuario.service;

import com.octec.prontuario.model.sala.Sala;
import com.octec.prontuario.model.sala.dtos.RequestSalaDTO;
import com.octec.prontuario.model.sala.dtos.ResponseSalaDTO;
import com.octec.prontuario.repository.SalaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalaService {

    @Autowired
    private SalaRepository salaRepository;

    public List<ResponseSalaDTO> listar() {
        return salaRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public ResponseSalaDTO buscarPorId(Long id) {
        Sala sala = salaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sala não encontrada"));
        return toResponse(sala);
    }

    public ResponseSalaDTO criar(RequestSalaDTO dto) {
        Sala s = new Sala();
        s.setNumero(dto.numero());
        s.setSetor(dto.setor());
        salaRepository.save(s);
        return toResponse(s);
    }

    public ResponseSalaDTO atualizar(Long id, RequestSalaDTO dto) {
        Sala s = salaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sala não encontrada"));

        s.setNumero(dto.numero());
        s.setSetor(dto.setor());
        salaRepository.save(s);
        return toResponse(s);
    }

    public void deletar(Long id) {
        if (!salaRepository.existsById(id)) {
            throw new EntityNotFoundException("Sala não encontrada");
        }
        salaRepository.deleteById(id);
    }

    /**
     * Converte uma entidade Sala para ResponseSalaDTO.
     * @param s Sala
     * @return ResponseSalaDTO
     */
    private ResponseSalaDTO toResponse(Sala s) {
        return new ResponseSalaDTO(
                s.getId(),
                s.getNumero(),
                s.getSetor()
        );
    }
}
