package com.octec.prontuario.controller;

import com.octec.prontuario.model.sala.dtos.RequestSalaDTO;
import com.octec.prontuario.model.sala.dtos.ResponseSalaDTO;
import com.octec.prontuario.service.SalaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sala")
@CrossOrigin("*")
public class SalaController {

    @Autowired
    private SalaService service;

    @GetMapping
    public List<ResponseSalaDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseSalaDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ResponseSalaDTO criar(@RequestBody RequestSalaDTO dto) {
        return service.criar(dto);
    }

    @PutMapping("/{id}")
    public ResponseSalaDTO atualizar(@PathVariable Long id, @RequestBody RequestSalaDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

}
