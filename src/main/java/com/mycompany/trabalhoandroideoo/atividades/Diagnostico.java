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

public class Diagnostico extends Atividade {

    public Diagnostico() {
        super("Executar Diagnostico");
    }

    @Override
    protected void validarRequisitos(Androide androide) throws AtividadeRecusadaException {
        if (androide.getIntegridade() <= 20) {
            throw new AtividadeRecusadaException("Integridade deve ser maior que 20 para executar diagnostico.");
        }
        if (androide.getBateria() < 50) {
            throw new AtividadeRecusadaException("Bateria deve ser pelo menos 50 para executar diagnostico.");
        }
        if (androide.getLubrificacao() < 50) {
            throw new AtividadeRecusadaException("Lubrificacao deve ser pelo menos 50 para executar diagnostico.");
        }
    }

    @Override
    protected void aplicarEfeitos(Androide androide) {
        if (androide instanceof Falcao) {
            androide.setEstabilidade(20);
            androide.setBateria(-10);
            androide.setLubrificacao(-5);
        } else if (androide instanceof Holo) {
            androide.setEstabilidade(35);
            androide.setBateria(-10);
            androide.setLubrificacao(-5);
        } else if (androide instanceof Sentinela) {
            androide.setEstabilidade(15);
            androide.setBateria(-5);
            androide.setLubrificacao(-5);
        } else if (androide instanceof Nautilus) {
            androide.setEstabilidade(25);
            androide.setBateria(-10);
            androide.setLubrificacao(-5);
        } else if (androide instanceof Tita) {
            androide.setEstabilidade(15);
            androide.setBateria(-5);
            androide.setLubrificacao(-10);
        }
    }
}
