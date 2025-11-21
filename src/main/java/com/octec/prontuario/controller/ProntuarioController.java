package com.octec.prontuario.controller;

import com.octec.prontuario.model.prontuario.dtos.RequestProntuarioDTO;
import com.octec.prontuario.model.prontuario.dtos.ResponseProntuarioDTO;
import com.octec.prontuario.service.ProntuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prontuario")
@CrossOrigin("*")
public class ProntuarioController {

    @Autowired
    private ProntuarioService service;

    @GetMapping
    public List<ResponseProntuarioDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseProntuarioDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ResponseProntuarioDTO criar(@RequestBody RequestProntuarioDTO dto) {
        return service.criar(dto);
    }

    @PutMapping("/{id}")
    public ResponseProntuarioDTO atualizar(@PathVariable Long id, @RequestBody RequestProntuarioDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

}
