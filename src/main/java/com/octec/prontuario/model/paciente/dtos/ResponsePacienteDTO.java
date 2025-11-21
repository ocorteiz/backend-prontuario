package com.octec.prontuario.model.paciente.dtos;

public record ResponsePacienteDTO(

        Long id,
        String nome,
        String cpf,
        String dataNascimento,
        String telefone,
        String endereco,
        String situacao

) {
}
