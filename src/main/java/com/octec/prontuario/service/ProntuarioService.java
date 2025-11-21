package com.octec.prontuario.service;

import com.octec.prontuario.model.medico.dtos.ResponseMedicoDTO;
import com.octec.prontuario.model.paciente.dtos.ResponsePacienteDTO;
import com.octec.prontuario.model.prontuario.Prontuario;
import com.octec.prontuario.model.prontuario.dtos.RequestProntuarioDTO;
import com.octec.prontuario.model.prontuario.dtos.ResponseProntuarioDTO;
import com.octec.prontuario.model.sala.dtos.ResponseSalaDTO;
import com.octec.prontuario.repository.MedicoRepository;
import com.octec.prontuario.repository.PacienteRepository;
import com.octec.prontuario.repository.ProntuarioRepository;
import com.octec.prontuario.repository.SalaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProntuarioService {

    @Autowired private ProntuarioRepository prontuarioRepo;
    @Autowired private PacienteRepository pacienteRepo;
    @Autowired private MedicoRepository medicoRepo;
    @Autowired private SalaRepository salaRepo;

    public List<ResponseProntuarioDTO> listar() {
        return prontuarioRepo.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public ResponseProntuarioDTO buscarPorId(Long id) {
        Prontuario p = prontuarioRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Prontuario não encontrado"));
        return toResponse(p);
    }

    public ResponseProntuarioDTO criar(RequestProntuarioDTO dto) {

        Prontuario p = new Prontuario();
        p.setQueixaPrincipal(dto.queixaPrincipal());
        p.setDataAtendimento(dto.dataAtendimento());
        p.setAntecedentes(dto.antecedentes());
        p.setExamesSolicitados(dto.examesSolicitados());
        p.setHistoricoDoenca(dto.historicoDoenca());
        p.setObservacoes(dto.observacoes());

        p.setPaciente(pacienteRepo.findById(dto.pacienteId())
                .orElseThrow(() -> new EntityNotFoundException("Paciente inválido")));

        p.setMedico(medicoRepo.findById(dto.medicoId())
                .orElseThrow(() -> new EntityNotFoundException("Medico inválido")));

        p.setSala(salaRepo.findById(dto.salaId())
                .orElseThrow(() -> new EntityNotFoundException("Sala inválida")));

        prontuarioRepo.save(p);
        return toResponse(p);
    }

    public ResponseProntuarioDTO atualizar(Long id, RequestProntuarioDTO dto) {

        Prontuario p = prontuarioRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Prontuario não encontrado"));

        p.setQueixaPrincipal(dto.queixaPrincipal());
        p.setDataAtendimento(dto.dataAtendimento());
        p.setAntecedentes(dto.antecedentes());
        p.setExamesSolicitados(dto.examesSolicitados());
        p.setHistoricoDoenca(dto.historicoDoenca());
        p.setObservacoes(dto.observacoes());

        p.setPaciente(pacienteRepo.findById(dto.pacienteId())
                .orElseThrow(() -> new EntityNotFoundException("Paciente inválido")));

        p.setMedico(medicoRepo.findById(dto.medicoId())
                .orElseThrow(() -> new EntityNotFoundException("Medico inválido")));

        p.setSala(salaRepo.findById(dto.salaId())
                .orElseThrow(() -> new EntityNotFoundException("Sala inválida")));

        prontuarioRepo.save(p);
        return toResponse(p);
    }

    public void deletar(Long id) {
        if (!prontuarioRepo.existsById(id)) {
            throw new EntityNotFoundException("Prontuario não encontrado");
        }
        prontuarioRepo.deleteById(id);
    }

    /**
     * Converte uma entidade Prontuario para ResponseProntuarioDTO.
     * @param p Prontuario
     * @return ResponseProntuarioDTO
     */
    private ResponseProntuarioDTO toResponse(Prontuario p) {
        return new ResponseProntuarioDTO(
                p.getId(),
                p.getQueixaPrincipal(),
                p.getHistoricoDoenca(),
                p.getAntecedentes(),
                p.getExamesSolicitados(),
                p.getObservacoes(),
                p.getDataAtendimento(),
                new ResponsePacienteDTO(
                        p.getPaciente().getId(),
                        p.getPaciente().getNome(),
                        p.getPaciente().getCpf(),
                        p.getPaciente().getDataNascimento(),
                        p.getPaciente().getTelefone(),
                        p.getPaciente().getEndereco(),
                        p.getPaciente().getSituacao()
                ),
                new ResponseMedicoDTO(
                        p.getMedico().getId(),
                        p.getMedico().getNome(),
                        p.getMedico().getCrm(),
                        p.getMedico().getEspecialidade()
                ),
                new ResponseSalaDTO(
                        p.getSala().getId(),
                        p.getSala().getNumero(),
                        p.getSala().getSetor()
                )
        );
    }
}
