/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo.tempo;
import com.mycompany.trabalhoandroideoo.Androide;
import com.mycompany.trabalhoandroideoo.Frota;
import com.mycompany.trabalhoandroideoo.modelos.Falcao;
import com.mycompany.trabalhoandroideoo.modelos.Holo;
import com.mycompany.trabalhoandroideoo.modelos.Nautilus;
import com.mycompany.trabalhoandroideoo.modelos.Sentinela;
import com.mycompany.trabalhoandroideoo.modelos.Tita;

/**
 *
 * @author anton
 */


public class GerenciadorTempo {

    private int turnoAtual;
    private int tempoNoTurno;

    public GerenciadorTempo() {
        this.turnoAtual = 1;
        this.tempoNoTurno = 0;
    }

    public int getTurnoAtual() {
        return turnoAtual;
    }

    public int getTempoNoTurno() {
        return tempoNoTurno;
    }

    public void avancarTempo(Frota frota) {
        tempoNoTurno++;
        if (tempoNoTurno >= 5) {
            tempoNoTurno = 0;
            turnoAtual++;
            aplicarDesgasteNatural(frota);
        }
    }

    private void aplicarDesgasteNatural(Frota frota) {
        if (frota == null) {
            return;
        }
        for (Androide androide : frota.getAndroides()) {
            if (!androide.estaAtivo()) {
                continue;
            }
            if (androide instanceof Falcao) {
                androide.setBateria(-5);
                androide.setLubrificacao(-4);
                androide.setEstabilidade(-2);
            } else if (androide instanceof Holo) {
                androide.setBateria(-8);
                androide.setLubrificacao(-2);
                androide.setEstabilidade(-3);
            } else if (androide instanceof Sentinela) {
                androide.setBateria(-2);
                androide.setLubrificacao(-2);
                androide.setEstabilidade(-2);
            } else if (androide instanceof Nautilus) {
                androide.setBateria(-4);
                androide.setLubrificacao(-3);
                androide.setEstabilidade(-2);
            } else if (androide instanceof Tita) {
                androide.setBateria(-3);
                androide.setLubrificacao(-6);
                androide.setEstabilidade(-1);
            }
        }
    }
}
