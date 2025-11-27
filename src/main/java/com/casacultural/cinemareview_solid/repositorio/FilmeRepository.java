/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.casacultural.cinemareview_solid.repositorio;

import com.casacultural.cinemareview_solid.modelo.Filme;
import com.casacultural.cinemareview_solid.modelo.Analise;
import java.util.List;
import java.util.Optional;


public interface FilmeRepository {
    Filme salvar(Filme filme);
    Optional<Filme> buscarPorId(Long id);
    List<Filme> buscarTodos();
    void deletar(Long id);
    void adicionarAnalise(Long filmeId, Analise analise);
}