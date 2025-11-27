/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.casacultural.cinemareview_solid.modelo;

import java.util.ArrayList;
import java.util.List;

public class Filme {
    private Long id;
    private String titulo;
    private int anoLancamento;
    private String diretor;
    private List<Analise> analises = new ArrayList<>();

    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public int getAnoLancamento() { return anoLancamento; }
    public void setAnoLancamento(int anoLancamento) { this.anoLancamento = anoLancamento; }
    public String getDiretor() { return diretor; }
    public void setDiretor(String diretor) { this.diretor = diretor; }
    public List<Analise> getAnalises() { return analises; }
    public void setAnalises(List<Analise> analises) { this.analises = analises; }

    
    public double getMediaNota() {
        if (analises.isEmpty()) { return 0.0; }
        double soma = analises.stream().mapToDouble(Analise::getNota).sum();
        
        return Math.round((soma / analises.size()) * 10.0) / 10.0;
    }
}