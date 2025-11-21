package com.octec.prontuario.model.medico.dtos;

public record ResponseMedicoDTO (

        Long id,
        String nome,
        String crm,
        String especialidade

) {
}
