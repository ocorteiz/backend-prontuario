package com.octec.prontuario.model.prontuario.dtos;

import com.octec.prontuario.model.medico.dtos.ResponseMedicoDTO;
import com.octec.prontuario.model.paciente.dtos.ResponsePacienteDTO;
import com.octec.prontuario.model.sala.dtos.ResponseSalaDTO;

import java.time.LocalDateTime;

public record ResponseProntuarioDTO(

        Long id,
        String queixaPrincipal,
        String historicoDoenca,
        String antecedentes,
        String examesSolicitados,
        String observacoes,
        LocalDateTime dataAtendimento,
        ResponsePacienteDTO paciente,
        ResponseMedicoDTO medico,
        ResponseSalaDTO sala

) {
}
