/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo.estados;

/**
 *
 * @author Gabriel Pereira Mendonça 202576020
 */
public enum EstadoLubrificacao {
    RESSECADO("Ressecado"),
    LUBRIFICADO("Lubrificado");
    
    private final String descricao;
    
    EstadoLubrificacao(String descricao){
        this.descricao = descricao;
    }
    
    public String getDescricao(){
        return this.descricao;
    }
    
    public static EstadoLubrificacao classificar(int lubrificacao){
        if(lubrificacao < 50){
            return RESSECADO;
        }
        return LUBRIFICADO;
    }
    
    
}
