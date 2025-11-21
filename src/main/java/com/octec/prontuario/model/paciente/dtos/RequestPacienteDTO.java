package com.octec.prontuario.model.paciente.dtos;

import jakarta.validation.constraints.NotBlank;

public record RequestPacienteDTO(

        @NotBlank(message = "Nome é obrigatório")
        String nome,
        String cpf,
        String dataNascimento,
        String telefone,
        String endereco

) {
}
