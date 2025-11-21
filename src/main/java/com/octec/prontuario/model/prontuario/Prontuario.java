package com.octec.prontuario.model.prontuario;

import com.octec.prontuario.model.medico.Medico;
import com.octec.prontuario.model.paciente.Paciente;
import com.octec.prontuario.model.sala.Sala;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Prontuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String queixaPrincipal;

    private String historicoDoenca;

    private String antecedentes;

    private String examesSolicitados;

    private String observacoes;

    @Column(nullable = false)
    private LocalDateTime dataAtendimento;

    @ManyToOne
    @JoinColumn(name = "paciente_id", nullable = false)
    private Paciente paciente;

    @ManyToOne
    @JoinColumn(name = "medico_id", nullable = false)
    private Medico medico;

    @ManyToOne
    @JoinColumn(name = "sala_id", nullable = false)
    private Sala sala;

}
