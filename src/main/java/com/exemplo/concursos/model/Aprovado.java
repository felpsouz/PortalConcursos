package com.exemplo.concursos.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "aprovados")
public class Aprovado {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String nome;
    
    @Column(nullable = false)
    private String email;
    
    @Column(nullable = false)
    private String telefone;
    
    @Column(nullable = false, length = 1000)
    private String concursos;
    
    @Lob
    @Column(columnDefinition = "CLOB")
    private String imagemBase64;
    
    private LocalDateTime dataCadastro;
    
    @PrePersist
    protected void onCreate() {
        dataCadastro = LocalDateTime.now();
    }
    
    // Construtores
    public Aprovado() {}
    
    public Aprovado(String nome, String email, String telefone, String concursos, String imagemBase64) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.concursos = concursos;
        this.imagemBase64 = imagemBase64;
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getTelefone() {
        return telefone;
    }
    
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    public String getConcursos() {
        return concursos;
    }
    
    public void setConcursos(String concursos) {
        this.concursos = concursos;
    }
    
    public String getImagemBase64() {
        return imagemBase64;
    }
    
    public void setImagemBase64(String imagemBase64) {
        this.imagemBase64 = imagemBase64;
    }
    
    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }
    
    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}