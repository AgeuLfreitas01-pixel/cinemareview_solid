/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.casacultural.cinemareview_solid.repositorio;

import com.casacultural.cinemareview_solid.modelo.Filme;
import com.casacultural.cinemareview_solid.modelo.Analise;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class FilmeRepositoryImpl implements FilmeRepository {
    private final List<Filme> bancoDeDadosSimulado = new ArrayList<>();
    private Long nextId = 1L;

    public FilmeRepositoryImpl() {

        Filme f1 = new Filme();
        f1.setId(nextId++);
        f1.setTitulo("Interestelar");
        f1.setAnoLancamento(2014);
        bancoDeDadosSimulado.add(f1);
    }
    
    @Override
    public Filme salvar(Filme filme) {
        if (filme.getId() == null) {
            filme.setId(nextId++);
            bancoDeDadosSimulado.add(filme);
        }
        return filme;
    }

    @Override
    public Optional<Filme> buscarPorId(Long id) {
        return bancoDeDadosSimulado.stream()
                .filter(f -> f.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Filme> buscarTodos() { return new ArrayList<>(bancoDeDadosSimulado); }

    @Override
    public void deletar(Long id) { bancoDeDadosSimulado.removeIf(f -> f.getId().equals(id)); }

    @Override
    public void adicionarAnalise(Long filmeId, Analise analise) {
        buscarPorId(filmeId).ifPresent(filme -> {
            filme.getAnalises().add(analise);
        });
    }
}