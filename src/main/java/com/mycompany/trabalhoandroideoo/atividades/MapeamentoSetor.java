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

public class MapeamentoSetor extends Atividade {

    public MapeamentoSetor() {
        super("Mapear Setor");
    }

    @Override
    protected void validarRequisitos(Androide androide) throws AtividadeRecusadaException {
        if (androide.getIntegridade() <= 20) {
            throw new AtividadeRecusadaException("Integridade deve ser maior que 20 para mapear setor.");
        }
        if (androide.getBateria() < 15) {
            throw new AtividadeRecusadaException("Bateria deve ser pelo menos 15 para mapear setor.");
        }
        if (androide.getLubrificacao() < 15) {
            throw new AtividadeRecusadaException("Lubrificacao deve ser pelo menos 15 para mapear setor.");
        }
    }

    @Override
    protected void aplicarEfeitos(Androide androide) {
        int mod = calcularModificadorNivel(androide);
        int xpBase = 0;
        int gastoBat = 0;
        int gastoLub = 0;
        int deltaEst = 0;

        if (androide instanceof Falcao) {
            xpBase = 25;
            gastoBat = 15;
            gastoLub = 10;
            deltaEst = 5;
        } else if (androide instanceof Holo) {
            xpBase = 20;
            gastoBat = 20;
            gastoLub = 5;
            deltaEst = 10;
        } else if (androide instanceof Sentinela) {
            xpBase = 15;
            gastoBat = 5;
            gastoLub = 5;
            deltaEst = 5;
        } else if (androide instanceof Nautilus) {
            xpBase = 20;
            gastoBat = 10;
            gastoLub = 10;
            deltaEst = 5;
        } else if (androide instanceof Tita) {
            xpBase = 25;
            gastoBat = 10;
            gastoLub = 15;
            deltaEst = -5;
        }

        int xpFinal = xpBase - mod;
        if (xpFinal < 0) {
            xpFinal = 0;
        }

        androide.setBateria(-(gastoBat + mod));
        androide.setLubrificacao(-(gastoLub + mod));
        androide.setEstabilidade(deltaEst);
        androide.aumentaXP(xpFinal);
    }
}
