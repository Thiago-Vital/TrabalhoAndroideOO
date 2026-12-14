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
import com.mycompany.trabalhoandroideoo.habilidades.AutoReparavel;
import com.mycompany.trabalhoandroideoo.habilidades.Autodidata;
import com.mycompany.trabalhoandroideoo.habilidades.Holografico;
import com.mycompany.trabalhoandroideoo.habilidades.Submersivel;
import com.mycompany.trabalhoandroideoo.habilidades.Voador;
import java.util.ArrayList;
import java.util.List;

public class UsoHabilidadeEspecial extends Atividade {

    private int opcaoHabilidade;
    private List<String> faixasAutodidataUsadas;

    public UsoHabilidadeEspecial(int opcaoHabilidade) {
        super("Usar Habilidade Especial");
        this.opcaoHabilidade = opcaoHabilidade;
        this.faixasAutodidataUsadas = new ArrayList<>();
    }

    @Override
    protected void validarRequisitos(Androide androide) throws AtividadeRecusadaException {
        boolean possuiAlguma = (androide instanceof Voador)
                || (androide instanceof Holografico)
                || (androide instanceof Submersivel)
                || (androide instanceof AutoReparavel)
                || (androide instanceof Autodidata);

        if (!possuiAlguma) {
            throw new AtividadeRecusadaException("Este modelo de androide nao possui habilidade especial.");
        }

        if (androide instanceof Autodidata && opcaoHabilidade == 2) {
            int faixa = androide.getNivel() / 10;
            String registro = androide.getNome() + "_" + faixa;
            if (faixasAutodidataUsadas.contains(registro)) {
                throw new AtividadeRecusadaException("Habilidade Autodidata ja utilizada nesta faixa de 10 niveis.");
            }
        }
    }

    @Override
    protected void aplicarEfeitos(Androide androide) {
        if (androide instanceof Autodidata && opcaoHabilidade == 2) {
            int faixa = androide.getNivel() / 10;
            String registro = androide.getNome() + "_" + faixa;
            faixasAutodidataUsadas.add(registro);
            ((Autodidata) androide).aprenderPorReforco();
        } else if (androide instanceof Voador) {
            ((Voador) androide).voar();
        } else if (androide instanceof Holografico) {
            ((Holografico) androide).projetarHolograma();
        } else if (androide instanceof Submersivel) {
            ((Submersivel) androide).submergir();
        } else if (androide instanceof AutoReparavel) {
            ((AutoReparavel) androide).executarAutoReparo();
        }
    }
}
