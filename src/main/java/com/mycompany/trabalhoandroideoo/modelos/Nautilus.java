/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo.modelos;

/**
 *
 *@author Gabriel Pereira Mendonça 202576020
 */
import com.mycompany.trabalhoandroideoo.Androide;
import com.mycompany.trabalhoandroideoo.habilidades.Submersivel;
public class Nautilus extends Androide implements Submersivel {

    public Nautilus(String nome, int idade) {
        super(nome, idade);
    }
    
    public Nautilus(String nome, int idade, int nivel, int experiencia, int bateria, int lubrificacao, int estabilidade) {
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
    }

    @Override
    protected void beneficioNovoNivel() {
        setBateria(3);
        setEstabilidade(3);
    }

    @Override
    public void submergir() {
        if (!estaAtivo()) {
            System.out.println("Androide Inativo");
            return;
        }
        setEstabilidade(10);
    }
}
    

