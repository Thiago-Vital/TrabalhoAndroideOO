/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo.atividades;

/**
 *
 * @author anton
 */
import com.mycompany.trabalhoandroideoo.Androide;
import com.mycompany.trabalhoandroideoo.excecoes.AtividadeRecusadaException;
import com.mycompany.trabalhoandroideoo.modelos.Falcao;
import com.mycompany.trabalhoandroideoo.modelos.Holo;
import com.mycompany.trabalhoandroideoo.modelos.Nautilus;
import com.mycompany.trabalhoandroideoo.modelos.Sentinela;
import com.mycompany.trabalhoandroideoo.modelos.Tita;
import java.util.ArrayList;
import java.util.List;

public class Recarga extends Atividade {

    private List<Androide> recarregadosPorUltimo;

    public Recarga() {
        super("Recarregar");
        this.recarregadosPorUltimo = new ArrayList<>();
    }

    public void registrarOutraAtividade(Androide androide) {
        recarregadosPorUltimo.remove(androide);
    }

    @Override
    protected void validarRequisitos(Androide androide) throws AtividadeRecusadaException {
        if (recarregadosPorUltimo.contains(androide)) {
            throw new AtividadeRecusadaException("O mesmo androide nao pode recarregar duas vezes seguidas.");
        }
        if (androide.getBateria() >= 80) {
            throw new AtividadeRecusadaException("Bateria deve ser menor que 80 para recarregar.");
        }
        if (androide.getIntegridade() < 40) {
            throw new AtividadeRecusadaException("Integridade deve ser pelo menos 40 para recarregar.");
        }
    }

    @Override
    protected void aplicarEfeitos(Androide androide) {
        if (androide instanceof Falcao) {
            androide.setBateria(30);
        } else if (androide instanceof Holo) {
            androide.setBateria(40);
        } else if (androide instanceof Sentinela) {
            androide.setBateria(20);
        } else if (androide instanceof Nautilus) {
            androide.setBateria(35);
        } else if (androide instanceof Tita) {
            androide.setBateria(20);
        }
        if (!recarregadosPorUltimo.contains(androide)) {
            recarregadosPorUltimo.add(androide);
        }
    }
}
