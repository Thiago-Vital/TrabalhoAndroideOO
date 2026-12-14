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

public class TreinamentoCircuito extends Atividade {

    public TreinamentoCircuito() {
        super("Treinar no Circuito");
    }

    @Override
    protected void validarRequisitos(Androide androide) throws AtividadeRecusadaException {
        if (androide.getIntegridade() <= 40) {
            throw new AtividadeRecusadaException("Integridade deve ser maior que 40 para treinar no circuito.");
        }
        if (androide.getBateria() < 20) {
            throw new AtividadeRecusadaException("Bateria deve ser pelo menos 20 para treinar no circuito.");
        }
        if (androide.getLubrificacao() < 20) {
            throw new AtividadeRecusadaException("Lubrificacao deve ser pelo menos 20 para treinar no circuito.");
        }
    }

    @Override
    protected void aplicarEfeitos(Androide androide) {
        int mod = calcularModificadorNivel(androide);
        int xpBase = 0;
        int gastoBat = 0;
        int gastoLub = 0;

        if (androide instanceof Falcao) {
            xpBase = 45;
            gastoBat = 25;
            gastoLub = 15;
        } else if (androide instanceof Holo) {
            xpBase = 35;
            gastoBat = 25;
            gastoLub = 10;
        } else if (androide instanceof Sentinela) {
            xpBase = 25;
            gastoBat = 10;
            gastoLub = 10;
        } else if (androide instanceof Nautilus) {
            xpBase = 35;
            gastoBat = 15;
            gastoLub = 15;
        } else if (androide instanceof Tita) {
            xpBase = 40;
            gastoBat = 15;
            gastoLub = 25;
        }

        int xpFinal = xpBase - mod;
        if (xpFinal < 0) {
            xpFinal = 0;
        }

        androide.setBateria(-(gastoBat + mod));
        androide.setLubrificacao(-(gastoLub + mod));
        androide.aumentaXP(xpFinal);
    }
}
