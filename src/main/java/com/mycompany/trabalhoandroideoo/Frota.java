/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo;

import com.mycompany.trabalhoandroideoo.almoxarifado.Almoxarifado;
import com.mycompany.trabalhoandroideoo.almoxarifado.Insumo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author Thiago Pereira Vital 202576027
 */
public class Frota{

    private final List<Androide> androides = new ArrayList<>();
    private int totalCriados = 0;

    public boolean cadastrar(Androide novo){
        if(novo == null || androides.contains(novo)){
            return false;
        }
        androides.add(novo);
        totalCriados++;
        return true;
    }

    public boolean remover(int indice){
        if(indice < 0 || indice >= androides.size()){
            return false;
        }
        androides.remove(indice);
        return true;
    }

    public Androide buscar(int indice){
        if(indice < 0 || indice >= androides.size()){
            return null;
        }
        return androides.get(indice);
    }

    public void listar(){
        for(int i = 0; i < androides.size(); i++){
            Androide androide = androides.get(i);
            System.out.println(i + " - " + androide.getNome() + " [" + androide.getClass().getSimpleName() + "] Nível: " + androide.getNivel());
        }
    }

    public void adicionarImportados(List<Androide> importados){
        for(Androide androide : importados){
            cadastrar(androide);
        }
    }

    public List<String> gerarEstatisticas(Almoxarifado almoxarifado, int turno, int tempo){
        List<String> linhas = new ArrayList<>();
        linhas.add("total_androides_criados;" + totalCriados);

        String[] modelos = {"Falcao", "FalcaoOrbital", "Holo", "Sentinela", "Nautilus", "Tita"};
        for(String modelo : modelos){
            int qtd = 0;
            for(Androide androide : androides){
                if(androide.getClass().getSimpleName().equals(modelo)){
                    qtd++;
                }
            }
            linhas.add("modelo_" + modelo + ";" + qtd);
        }

        int ativos = 0;
        String maiorNivel = "N/A";
        String menorNivel = "N/A";

        if(androides.isEmpty() == false){
            Androide maior = androides.get(0);
            Androide menor = maior;

            for(Androide androide : androides){
                if(androide.estaAtivo()){
                    ativos++;
                }
                if(androide.getNivel() > maior.getNivel()){
                    maior = androide;
                }
                if(androide.getNivel() < menor.getNivel()){
                    menor = androide;
                }
            }

            maiorNivel = maior.getNome() + " (" + maior.getNivel() + ")";
            menorNivel = menor.getNome() + " (" + menor.getNivel() + ")";
        }

        linhas.add("maior_nivel;" + maiorNivel);
        linhas.add("menor_nivel;" + menorNivel);
        linhas.add("androides_ativos;" + ativos);
        linhas.add("androides_desativados;" + (androides.size() - ativos));
        linhas.add("turno_atual;" + turno);
        linhas.add("tempo_no_turno;" + tempo);

        for(Insumo insumo : Insumo.values()){
            linhas.add("estoque_" + insumo.name() + ";" + almoxarifado.getQuantidade(insumo));
        }

        return linhas;
    }

    public List<Androide> getAndroides(){
        return Collections.unmodifiableList(androides);
    }

    public int getTotalCriados(){
        return totalCriados;
    }
}