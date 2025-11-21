package com.octec.prontuario.controller;

import com.octec.prontuario.model.paciente.dtos.RequestPacienteDTO;
import com.octec.prontuario.model.paciente.dtos.ResponsePacienteDTO;
import com.octec.prontuario.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paciente")
@CrossOrigin("*")
public class PacienteController {

    @Autowired
    private PacienteService service;

    @GetMapping
    public List<ResponsePacienteDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponsePacienteDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ResponsePacienteDTO criar(@RequestBody RequestPacienteDTO dto) {
        return service.criar(dto);
    }

    @PutMapping("/{id}")
    public ResponsePacienteDTO atualizar(@PathVariable Long id, @RequestBody RequestPacienteDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
