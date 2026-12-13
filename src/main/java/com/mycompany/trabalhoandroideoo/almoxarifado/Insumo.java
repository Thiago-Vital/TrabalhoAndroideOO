/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo.almoxarifado;

import com.mycompany.trabalhoandroideoo.Androide;
import java.util.Set;

/**
 * @author Thiago Pereira Vital 202576027
 */
public enum Insumo{
    OLEO_SINTETICO(20, Set.of("Falcao", "Sentinela")),
    OLEO_AVIACAO(35, Set.of("Falcao", "FalcaoOrbital")),
    LUBRIFICANTE_GRAFITE(20, Set.of("Holo", "FalcaoOrbital")),
    OLEO_SILICONE(35, Set.of("Holo", "Nautilus")),
    GRAXA_LITIO(20, Set.of("Sentinela", "Tita")),
    GRAXA_ALTA_PRESSAO(35, Set.of("Tita", "Nautilus")),
    KIT_MANUTENCAO(50, Set.of("Falcao", "FalcaoOrbital", "Holo", "Sentinela", "Nautilus", "Tita"));

    private final int lubrificacao;
    private final Set<String> modelosCompativeis;

    Insumo(int lubrificacao, Set<String> modelosCompativeis){
        this.lubrificacao = lubrificacao;
        this.modelosCompativeis = modelosCompativeis;
    }

    public int getLubrificacao(){
        return this.lubrificacao;
    }

    public boolean ehCompativel(Androide androide){
        if(androide == null){
            return false;
        }
        return modelosCompativeis.contains(androide.getClass().getSimpleName());
    }
}
