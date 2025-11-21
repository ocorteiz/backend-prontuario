package com.octec.prontuario.model.prontuario.dtos;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record RequestProntuarioDTO(

        String queixaPrincipal,

        String historicoDoenca,

        String antecedentes,

        String examesSolicitados,

        String observacoes,

        @NotNull(message = "A data de atendimento é obrigatória")
        LocalDateTime dataAtendimento,

        @NotNull(message = "O ID do paciente é obrigatório")
        Long pacienteId,

        @NotNull(message = "O ID do médico é obrigatório")
        Long medicoId,

        @NotNull(message = "O ID da sala é obrigatório")
        Long salaId

) {
}
