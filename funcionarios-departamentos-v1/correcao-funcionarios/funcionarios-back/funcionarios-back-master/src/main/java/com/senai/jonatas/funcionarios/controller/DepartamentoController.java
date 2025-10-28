
package com.senai.jonatas.funcionarios.controller;

import com.senai.jonatas.funcionarios.dto.DepartamentoRequest;
import com.senai.jonatas.funcionarios.dto.DepartamentoResponse;
import com.senai.jonatas.funcionarios.service.DepartamentoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departamentos")
public class DepartamentoController {

    private final DepartamentoService service;

    public DepartamentoController(DepartamentoService service) { this.service = service; }

    @GetMapping
    public List<DepartamentoResponse> listar() { return service.listar(); }

    @GetMapping("/ativos")
    public List<DepartamentoResponse> listarAtivos() { return service.listarAtivos(); }

    @PostMapping
    public ResponseEntity<DepartamentoResponse> criar(@Valid @RequestBody DepartamentoRequest req) {
        return ResponseEntity.status(201).body(service.criar(req));
    }

    @PutMapping("/{id}")
    public DepartamentoResponse atualizar(@PathVariable Long id, @Valid @RequestBody DepartamentoRequest req) {
        return service.atualizar(id, req);
    }

    @PatchMapping("/{id}/inativar")
    public DepartamentoResponse inativar(@PathVariable Long id) { return service.inativar(id); }
}
