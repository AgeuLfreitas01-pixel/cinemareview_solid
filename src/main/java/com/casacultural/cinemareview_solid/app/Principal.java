/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.casacultural.cinemareview_solid.app;

import com.casacultural.cinemareview_solid.modelo.Filme;
import com.casacultural.cinemareview_solid.repositorio.FilmeRepositoryImpl;
import com.casacultural.cinemareview_solid.servico.FilmeService;

public class Principal {
    public static void main(String[] args) {
        System.out.println("--- Teste da Arquitetura SOLID (Etapa 6) ---");
        
        
        FilmeService service = new FilmeService(new FilmeRepositoryImpl()); 
        
        
        Filme novoFilme = new Filme();
        novoFilme.setTitulo("A Refatoração");
        novoFilme.setAnoLancamento(2025);
        
        if(service.salvarFilme(novoFilme)) {
            System.out.println("SUCESSO: Filme salvo e validado.");
        }
        
       
        service.adicionarNovaAnalise(1L, 5, "Perfeito!");
        service.adicionarNovaAnalise(1L, 3, "Razoável.");

       
        service.buscarPorId(1L).ifPresent(filme -> {
            System.out.println("\nFilme: " + filme.getTitulo());
            System.out.println("Média Calculada: " + filme.getMediaNota());
        });
        
        Filme filmeInvalido = new Filme();
        filmeInvalido.setTitulo("");
        System.out.print("\nTentando salvar filme inválido... Resultado: ");
        if (!service.salvarFilme(filmeInvalido)) {
             System.out.println("Bloqueado (Service funcionou).");
        }
    }
}