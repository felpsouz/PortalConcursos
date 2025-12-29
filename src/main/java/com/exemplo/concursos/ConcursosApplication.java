package com.exemplo.concursos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ConcursosApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(ConcursosApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("🚀 Aplicação iniciada com sucesso!");
        System.out.println("📡 API disponível em: http://localhost:8080");
        System.out.println("🗄️  Console H2: http://localhost:8080/h2-console");
        System.out.println("==============================================\n");
    }
}