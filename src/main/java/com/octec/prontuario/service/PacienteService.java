package com.octec.prontuario.service;

import com.octec.prontuario.model.paciente.Paciente;
import com.octec.prontuario.model.paciente.dtos.RequestPacienteDTO;
import com.octec.prontuario.model.paciente.dtos.ResponsePacienteDTO;
import com.octec.prontuario.repository.PacienteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public List<ResponsePacienteDTO> listar() {
        return pacienteRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public ResponsePacienteDTO buscarPorId(Long id) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Paciente não encontrado"));
        return toResponse(paciente);
    }

    public ResponsePacienteDTO criar(RequestPacienteDTO dto) {
        Paciente paciente = new Paciente();
        paciente.setNome(dto.nome());
        paciente.setCpf(dto.cpf());
        paciente.setDataNascimento(dto.dataNascimento());
        paciente.setTelefone(dto.telefone());
        paciente.setEndereco(dto.endereco());

        pacienteRepository.save(paciente);
        return toResponse(paciente);
    }

    public ResponsePacienteDTO atualizar(Long id, RequestPacienteDTO dto) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Paciente não encontrado"));

        paciente.setNome(dto.nome());
        paciente.setCpf(dto.cpf());
        paciente.setDataNascimento(dto.dataNascimento());
        paciente.setTelefone(dto.telefone());
        paciente.setEndereco(dto.endereco());

        pacienteRepository.save(paciente);
        return toResponse(paciente);
    }

    public void deletar(Long id) {
        if (!pacienteRepository.existsById(id)) {
            throw new EntityNotFoundException("Paciente não encontrado");
        }
        pacienteRepository.deleteById(id);
    }

    /**
     * Converte uma entidade Paciente para ResponsePacienteDTO.
     * @param p Paciente
     * @return ResponsePacienteDTO
     */
    private ResponsePacienteDTO toResponse(Paciente p) {
        return new ResponsePacienteDTO(
                p.getId(),
                p.getNome(),
                p.getCpf(),
                p.getDataNascimento(),
                p.getTelefone(),
                p.getEndereco(),
                p.getSituacao()
        );
    }
}
