package com.octec.prontuario.service;

import com.octec.prontuario.model.medico.Medico;
import com.octec.prontuario.model.medico.dtos.RequestMedicoDTO;
import com.octec.prontuario.model.medico.dtos.ResponseMedicoDTO;
import com.octec.prontuario.repository.MedicoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    public List<ResponseMedicoDTO> listar() {
        return medicoRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public ResponseMedicoDTO buscarPorId(Long id) {
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Medico não encontrado"));

        return toResponse(medico);
    }

    public ResponseMedicoDTO criar(RequestMedicoDTO dto) {
        Medico m = new Medico();
        m.setNome(dto.nome());
        m.setCrm(dto.crm());
        m.setEspecialidade(dto.especialidade());
        medicoRepository.save(m);
        return toResponse(m);
    }

    public ResponseMedicoDTO atualizar(Long id, RequestMedicoDTO dto) {
        Medico m = medicoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Medico não encontrado"));

        m.setNome(dto.nome());
        m.setCrm(dto.crm());
        m.setEspecialidade(dto.especialidade());

        medicoRepository.save(m);
        return toResponse(m);
    }

    public void deletar(Long id) {
        if (!medicoRepository.existsById(id)) {
            throw new EntityNotFoundException("Medico não encontrado");
        }
        medicoRepository.deleteById(id);
    }

    /**
     * Converte uma entidade Medico para ResponseMedicoDTO.
     * @param m Medico
     * @return ResponseMedicoDTO
     */
    private ResponseMedicoDTO toResponse(Medico m) {
        return new ResponseMedicoDTO(
                m.getId(),
                m.getNome(),
                m.getCrm(),
                m.getEspecialidade()
        );
    }
}
