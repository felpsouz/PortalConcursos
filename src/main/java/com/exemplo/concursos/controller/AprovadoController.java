package com.exemplo.concursos.controller;

import com.exemplo.concursos.model.Aprovado;
import com.exemplo.concursos.repository.AprovadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aprovados")
@CrossOrigin(origins = "*")
public class AprovadoController {
    
    @Autowired
    private AprovadoRepository aprovadoRepository;
    
    @PostMapping
    public ResponseEntity<Aprovado> criar(@RequestBody Aprovado aprovado) {
        try {
            Aprovado novoAprovado = aprovadoRepository.save(aprovado);
            return new ResponseEntity<>(novoAprovado, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Aprovado>> listarTodos() {
        try {
            List<Aprovado> aprovados = aprovadoRepository.findAll();
            return new ResponseEntity<>(aprovados, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Aprovado> buscarPorId(@PathVariable Long id) {
        return aprovadoRepository.findById(id)
                .map(aprovado -> new ResponseEntity<>(aprovado, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deletar(@PathVariable Long id) {
        try {
            aprovadoRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}