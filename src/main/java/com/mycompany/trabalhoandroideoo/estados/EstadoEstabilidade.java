/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo.estados;

/**
 *
 * @author Gabriel Pereira Mendonça 202576020
 */
public enum EstadoEstabilidade {
    INSTAVEL("Instavel"),
    ESTAVEL("Estavel");
    
    private final String descricao;
     
    EstadoEstabilidade(String descricao){
        this.descricao = descricao;
    }
    
    public String getDescricao(){
        return this.descricao;
    }
    
    public static EstadoEstabilidade classificar(int estabilidade){
        if(estabilidade < 50){
            return INSTAVEL;
        }
        return ESTAVEL;
    }
    
    
    
}
