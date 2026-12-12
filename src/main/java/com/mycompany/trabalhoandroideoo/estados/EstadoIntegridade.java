/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo.estados;

/**
 *
 * @author Gabriel Pereira Mendonça 202576020
 */
public enum EstadoIntegridade {
    OPERACIONAL("Operacional"),
    ATENCAO("Atencao"),
    CRITICO("Critico"),
    DESATIVADO("Desativado");
    
    private final String descricao;
    
    EstadoIntegridade(String descricao){
        this.descricao = descricao;
       }
    
    public String getDescricao(){
        return this.descricao;
    }
    
    public static EstadoIntegridade classificar(int integridade){
        if(integridade > 70){
            return OPERACIONAL;
        }
        else if(integridade <= 70 && integridade >= 40){
            return ATENCAO;
        }
        else if(integridade < 40 && integridade > 0){
            return CRITICO;
        }
        
        return DESATIVADO;
        
    
    }
}
