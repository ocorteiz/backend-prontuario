package com.octec.prontuario.controller;

import com.octec.prontuario.model.medico.dtos.RequestMedicoDTO;
import com.octec.prontuario.model.medico.dtos.ResponseMedicoDTO;
import com.octec.prontuario.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medico")
@CrossOrigin("*")
public class MedicoController {

    @Autowired
    private MedicoService service;

    @GetMapping
    public List<ResponseMedicoDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseMedicoDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ResponseMedicoDTO criar(@RequestBody RequestMedicoDTO dto) {
        return service.criar(dto);
    }

    @PutMapping("/{id}")
    public ResponseMedicoDTO atualizar(@PathVariable Long id, @RequestBody RequestMedicoDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

}
