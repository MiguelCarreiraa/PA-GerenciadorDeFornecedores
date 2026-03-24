package com.Carreira.PA_GerenciadorDeFornecedores.controllers;


import com.Carreira.PA_GerenciadorDeFornecedores.models.FornecedorModel;
import com.Carreira.PA_GerenciadorDeFornecedores.repositories.FornecedorRepository;
import com.Carreira.PA_GerenciadorDeFornecedores.services.FornecedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping(path = "/fornecedores")
public class FornecedorController {

    @Autowired
    private FornecedorService fornecedorService;

    @GetMapping
    public ResponseEntity<List<FornecedorModel>> findAllFornecedor(){
        return ResponseEntity.ok(fornecedorService.findAll());
    }

    @PostMapping
    public ResponseEntity<FornecedorModel> criarFornecedor(@RequestBody FornecedorModel fornecedorModel){
        FornecedorModel novo = fornecedorService.criar(fornecedorModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FornecedorModel> buscarFornecedor(@PathVariable Long id){
        Optional<FornecedorModel> fornecedor = fornecedorService.buscarPorId(id);

        if (fornecedor.isPresent()) {
            return ResponseEntity.ok(fornecedor.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<FornecedorModel> atualizarFornecedor(@PathVariable Long id,
                                                               @RequestBody FornecedorModel fornecedorModel){
        Optional<FornecedorModel> existente = fornecedorService.buscarPorId(id);

        if (existente.isPresent()) {
            FornecedorModel atualizado = fornecedorService.atualizar(id, fornecedorModel);
            return ResponseEntity.ok(atualizado);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarFornecedor(@PathVariable Long id){
        Optional<FornecedorModel> existente = fornecedorService.buscarPorId(id);

        if (existente.isPresent()) {
            fornecedorService.deletar(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}

