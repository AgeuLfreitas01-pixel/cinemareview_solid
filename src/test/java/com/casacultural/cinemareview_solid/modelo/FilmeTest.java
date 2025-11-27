/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.casacultural.cinemareview_solid.modelo;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para a classe Filme, focados no cálculo da média de notas.
 * Garante que a lógica de cálculo (responsabilidade do Modelo) está correta.
 */
public class FilmeTest {

    // Teste 1: Testa o cenário de sucesso com notas 5 e 3.
    @Test
    void testGetMediaNotaComAnalisesValidas() {
        Filme filme = new Filme();

        // 1. ARRANGE (Configurar): Cria e configura os dados
        Analise analise1 = new Analise();
        analise1.setNota(5);

        Analise analise2 = new Analise();
        analise2.setNota(3);

        filme.setAnalises(Arrays.asList(analise1, analise2));

        // 2. ACT (Executar): Executa o método
        double resultadoObtido = filme.getMediaNota();

        // 3. ASSERT (Verificar): Verifica o resultado (Média = 4.0)
        // O delta 0.001 é usado para comparação de números com ponto flutuante.
        assertEquals(4.0, resultadoObtido, 0.001, "A média de notas deve ser 4.0");
    }

    // Teste 2: Testa o cenário onde não há análises.
    @Test
    void testGetMediaNotaComListaVazia() {
        Filme filme = new Filme();
        filme.setAnalises(Collections.emptyList()); // Garante que a lista está vazia
        
        // 1. ACT: Executa o método
        double resultadoObtido = filme.getMediaNota();

        // 2. ASSERT: Verifica o resultado
        assertEquals(0.0, resultadoObtido, "A média deve ser 0.0 se não houver análises");
    }
}