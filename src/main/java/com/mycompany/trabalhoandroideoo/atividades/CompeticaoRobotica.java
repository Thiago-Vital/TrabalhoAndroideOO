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
import java.util.ArrayList;
import java.util.List;

public class CompeticaoRobotica extends Atividade {

    private List<String> historicoMarcos;

    public CompeticaoRobotica() {
        super("Disputar Competicao de Robotica");
        this.historicoMarcos = new ArrayList<>();
    }

    @Override
    protected void validarRequisitos(Androide androide) throws AtividadeRecusadaException {
        int nivel = androide.getNivel();
        if (nivel < 15 || nivel % 15 != 0) {
            throw new AtividadeRecusadaException("Competicao disponivel apenas em niveis multiplos de 15 (15, 30, 45, 60, 75, 90).");
        }
        String registro = androide.getNome() + "_" + nivel;
        if (historicoMarcos.contains(registro)) {
            throw new AtividadeRecusadaException("Este androide ja disputou a competicao no nivel " + nivel + ".");
        }
        if (androide.getIntegridade() <= 70) {
            throw new AtividadeRecusadaException("Integridade deve ser maior que 70 para disputar competicao.");
        }
        if (androide.getBateria() < 60) {
            throw new AtividadeRecusadaException("Bateria deve ser pelo menos 60 para disputar competicao.");
        }
        if (androide.getLubrificacao() < 60) {
            throw new AtividadeRecusadaException("Lubrificacao deve ser pelo menos 60 para disputar competicao.");
        }
        if (androide.getEstabilidade() < 60) {
            throw new AtividadeRecusadaException("Estabilidade deve ser pelo menos 60 para disputar competicao.");
        }
    }

    @Override
    protected void aplicarEfeitos(Androide androide) {
        String registro = androide.getNome() + "_" + androide.getNivel();
        historicoMarcos.add(registro);
        androide.setBateria(-30);
        androide.setLubrificacao(-20);
        androide.setEstabilidade(10);
        androide.aumentaXP(70);
    }
}
