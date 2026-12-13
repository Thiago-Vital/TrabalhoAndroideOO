/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo.modelos;

/**
 *
 * @author Gabriel Pereira Mendonça 202576020
 */
import com.mycompany.trabalhoandroideoo.habilidades.Autodidata;
public class FalcaoOrbital extends Falcao implements Autodidata {

    private boolean[] faixasTreinadas;

    public FalcaoOrbital(String nome, int idade) {
        super(nome, idade);
        this.faixasTreinadas = new boolean[10];
    }

    public FalcaoOrbital(String nome, int idade, int nivel, int experiencia, int bateria, int lubrificacao, int estabilidade) {
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
        this.faixasTreinadas = new boolean[10];
    }

    @Override
    public void aprenderPorReforco() {
        if (!estaAtivo()) {
            System.out.println("Androide Inativo");
            return;
        }
        int faixaAtual = getNivel() / 10;
        if (faixasTreinadas[faixaAtual]) {
            System.out.println("Falcao Orbital ja utilizou aprenderPorReforco nesta faixa de nivel");
            return;
        }

        faixasTreinadas[faixaAtual] = true;
        aumentaXP(40);
    }
}
