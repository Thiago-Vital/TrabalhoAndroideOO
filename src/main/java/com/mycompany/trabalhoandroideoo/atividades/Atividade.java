/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo.atividades;

import com.mycompany.trabalhoandroideoo.Androide;
import com.mycompany.trabalhoandroideoo.excecoes.AtividadeRecusadaException;

/**
 *
 * @author anton
 */
public abstract class Atividade {

    private final String nome;

    public Atividade(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public final void executar(Androide androide) throws AtividadeRecusadaException {
        if (androide == null) {
            throw new AtividadeRecusadaException("Androide invalido.");
        }
        if (!androide.estaAtivo()) {
            throw new AtividadeRecusadaException("Androide desativado nao pode executar atividades.");
        }
        validarRequisitos(androide);
        aplicarEfeitos(androide);
    }

    protected int calcularModificadorNivel(Androide androide) {
        return androide.getNivel() / 10;
    }

    protected abstract void validarRequisitos(Androide androide) throws AtividadeRecusadaException;

    protected abstract void aplicarEfeitos(Androide androide);
}