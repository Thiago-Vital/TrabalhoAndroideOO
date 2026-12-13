/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo.almoxarifado;

import java.util.EnumMap;
import java.util.Map;

/**
 *
 * @author Thiago Pereira Vital 202576027
 */
public class Almoxarifado{
    private final Map<Insumo, Integer> estoque;
    
    public Almoxarifado(){
        this.estoque = new EnumMap<>(Insumo.class);
        for (Insumo insumo : Insumo.values()) {
            this.estoque.put(insumo, 0);
        }
    }
    
    public void definirQuantidade(Insumo insumo, int quantidade){
        if (insumo == null || quantidade < 0){
            throw new IllegalArgumentException("Insumo não encontrado ou valor inválido.");
        }
        this.estoque.put(insumo, quantidade);
    }
    public int getQuantidade(Insumo insumo){
        return this.estoque.getOrDefault(insumo, 0);
    }
    public void retirar(Insumo insumo){
        if (getQuantidade(insumo) <= 0){
            throw new IllegalStateException("Quantidade Insuficiente.");
        }
        this.estoque.put(insumo, getQuantidade(insumo) - 1);
    }
    public void repor(){
        for (Insumo insumo : Insumo.values()){
            if (getQuantidade(insumo) < 3){
                this.estoque.put(insumo, getQuantidade(insumo) + 5);
            }
        }
    }
    public Map<Insumo, Integer> getEstoque(){
        return new EnumMap<>(this.estoque);
    }
}
