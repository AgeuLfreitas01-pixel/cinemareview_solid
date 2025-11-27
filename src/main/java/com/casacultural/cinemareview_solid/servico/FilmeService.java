/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.casacultural.cinemareview_solid.servico;

import com.casacultural.cinemareview_solid.modelo.Filme;
import com.casacultural.cinemareview_solid.modelo.Analise;
import com.casacultural.cinemareview_solid.repositorio.FilmeRepository;
import java.util.List;
import java.util.Optional;


public class FilmeService {
    
   
    private final FilmeRepository filmeRepository;

    public FilmeService(FilmeRepository filmeRepository) {
        this.filmeRepository = filmeRepository;
    }

    
    private boolean validarCamposObrigatorios(Filme filme) {
        return filme.getTitulo() != null && !filme.getTitulo().trim().isEmpty() && filme.getAnoLancamento() > 1900;
    }

    public boolean salvarFilme(Filme filme) {
        if (!validarCamposObrigatorios(filme)) {
            System.err.println("ERRO de Negócio: O filme deve ter título e ano válidos.");
            return false;
        }
       
        filmeRepository.salvar(filme);
        return true;
    }
    
    
    public List<Filme> buscarTodos() { return filmeRepository.buscarTodos(); }
    
    public Optional<Filme> buscarPorId(Long id) { return filmeRepository.buscarPorId(id); }
    
    public void deletarFilme(Long id) { filmeRepository.deletar(id); }
    
    public boolean adicionarNovaAnalise(Long filmeId, int nota, String comentario) {
        if (nota < 1 || nota > 5) {
            System.err.println("ERRO de Negócio: Nota deve ser entre 1 e 5.");
            return false;
        }
        
        Analise novaAnalise = new Analise();
        novaAnalise.setNota(nota);
        novaAnalise.setComentario(comentario);
        
        
        filmeRepository.adicionarAnalise(filmeId, novaAnalise);
        return true;
    }
}