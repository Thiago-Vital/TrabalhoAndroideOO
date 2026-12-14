/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo.ui;

import com.mycompany.trabalhoandroideoo.Androide;
import com.mycompany.trabalhoandroideoo.Frota;
import com.mycompany.trabalhoandroideoo.almoxarifado.Almoxarifado;
import com.mycompany.trabalhoandroideoo.almoxarifado.Insumo;
import com.mycompany.trabalhoandroideoo.atividades.GerenciadorAtividades;
import com.mycompany.trabalhoandroideoo.habilidades.Autodidata;
import com.mycompany.trabalhoandroideoo.io.GerenciadorCSV;
import com.mycompany.trabalhoandroideoo.modelos.*;
import com.mycompany.trabalhoandroideoo.tempo.GerenciadorTempo;

import java.util.Scanner;

/**
 * @author Thiago Pereira Vital 202576027
 */
public class MenuConsole{

    private final Frota frota = new Frota();
    private final Almoxarifado almoxarifado = new Almoxarifado();
    private final Scanner scanner = new Scanner(System.in);
    private final GerenciadorTempo tempo = new GerenciadorTempo();
    private final GerenciadorAtividades gerenciadorAtividades = new GerenciadorAtividades();

    private void menu(){
        System.out.println("\n=== OFICINA DE ANDROIDES ===");
        System.out.println("1. Cadastrar Androide");
        System.out.println("2. Listar Androides Cadastrados");
        System.out.println("3. Remover Androide");
        System.out.println("4. Exibir Informacoes do Androide");
        System.out.println("5. Exibir Estado Atual do Androide");
        System.out.println("6. Treinar no Circuito");
        System.out.println("7. Mapear Setor");
        System.out.println("8. Executar Diagnostico");
        System.out.println("9. Lubrificar");
        System.out.println("10. Recarregar");
        System.out.println("11. Disputar Competicao de Robotica");
        System.out.println("12. Usar Habilidade Especial");
        System.out.println("13. Repor Almoxarifado");
        System.out.println("14. Exibir Estatisticas");
        System.out.println("15. Exportar Estatisticas (CSV)");
        System.out.println("16. Importar Androides (CSV)");
        System.out.println("17. Exportar Androides (CSV)");
        System.out.println("18. Encerrar Sistema");
    }

    public void iniciar(){
        GerenciadorCSV.carregarEstoque("dados/estoque.csv", almoxarifado);
        frota.adicionarImportados(GerenciadorCSV.importarAndroides("dados/androides.csv"));

        int input = 0;
        while(input != 18){
            menu();
            System.out.print("Escolha uma opcao: ");
            input = lerInteiro();

            try{
                switch(input){
                    case 1:
                        lerCadastro();
                        break;
                    case 2:
                        frota.listar();
                        break;
                    case 3:
                        frota.listar();
                        System.out.print("Indice: ");
                        frota.remover(lerInteiro());
                        break;
                    case 4:
                        frota.listar();
                        System.out.print("Indice do androide: ");
                        Androide androideInfo = frota.buscar(lerInteiro());
                        if(androideInfo != null){
                            androideInfo.informacoes();
                        }
                        break;
                    case 5:
                        frota.listar();
                        System.out.print("Indice do androide: ");
                        Androide androideEstado = frota.buscar(lerInteiro());
                        if(androideEstado != null){
                            androideEstado.estadoAtual();
                        }
                        break;
                    case 6:
                        frota.listar();
                        System.out.print("Indice do androide: ");
                        Androide androideTreino = frota.buscar(lerInteiro());
                        if(androideTreino != null){
                            gerenciadorAtividades.treinarNoCircuito(androideTreino, frota, tempo);
                        }
                        break;
                    case 7:
                        frota.listar();
                        System.out.print("Indice do androide: ");
                        Androide androideMapa = frota.buscar(lerInteiro());
                        if(androideMapa != null){
                            gerenciadorAtividades.mapearSetor(androideMapa, frota, tempo);
                        }
                        break;
                    case 8:
                        frota.listar();
                        System.out.print("Indice do androide: ");
                        Androide androideDiag = frota.buscar(lerInteiro());
                        if(androideDiag != null){
                            gerenciadorAtividades.executarDiagnostico(androideDiag, frota, tempo);
                        }
                        break;
                    case 9:
                        lerLubrificacao();
                        break;
                    case 10:
                        frota.listar();
                        System.out.print("Indice do androide: ");
                        Androide androideRecarga = frota.buscar(lerInteiro());
                        if(androideRecarga != null){
                            gerenciadorAtividades.recarregar(androideRecarga, frota, tempo);
                        }
                        break;
                    case 11:
                        frota.listar();
                        System.out.print("Indice do androide: ");
                        Androide androideComp = frota.buscar(lerInteiro());
                        if(androideComp != null){
                            gerenciadorAtividades.disputarCompeticao(androideComp, frota, tempo);
                        }
                        break;
                    case 12:
                        frota.listar();
                        System.out.print("Indice do androide: ");
                        Androide androideHab = frota.buscar(lerInteiro());
                        if(androideHab != null){
                            int opcaoHab = 1;
                            if(androideHab instanceof Autodidata){
                                System.out.println("1 - Voar | 2 - Aprender por Reforco");
                                System.out.print("Opcao: ");
                                opcaoHab = lerInteiro();
                            }
                            gerenciadorAtividades.usarHabilidadeEspecial(androideHab, opcaoHab, frota, tempo);
                        }
                        break;
                    case 13:
                        almoxarifado.repor();
                        break;
                    case 14:
                        for(String linha : frota.gerarEstatisticas(almoxarifado, tempo.getTurnoAtual(), tempo.getTempoNoTurno())){
                            System.out.println(linha);
                        }
                        break;
                    case 15:
                        GerenciadorCSV.exportarEstatisticas(frota.gerarEstatisticas(almoxarifado, tempo.getTurnoAtual(), tempo.getTempoNoTurno()));
                        break;
                    case 16:
                        System.out.print("Caminho do arquivo CSV: ");
                        frota.adicionarImportados(GerenciadorCSV.importarAndroides(scanner.nextLine()));
                        break;
                    case 17:
                        GerenciadorCSV.exportarAndroides(frota.getAndroides());
                        break;
                    case 18:
                        System.out.println("Encerrando o sistema...");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                        break;
                }
            }catch(Exception e){
                System.out.println("Operação não realizada: " + e.getMessage());
            }
        }
    }

    private void lerCadastro(){
        System.out.println("Modelos: 1-Falcão | 2-Falcão Orbital | 3-Holo | 4-Sentinela | 5-Nautilus | 6-Titã");
        System.out.print("Modelo: ");
        int tipo = lerInteiro();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Idade: ");
        int idade = lerInteiro();

        if(nome.isEmpty() || idade < 0){
            System.out.println("Dados inválidos.");
            return;
        }

        Androide novo = null;
        switch(tipo){
            case 1:
                novo = new Falcao(nome, idade);
                break;
            case 2:
                novo = new FalcaoOrbital(nome, idade);
                break;
            case 3:
                novo = new Holo(nome, idade);
                break;
            case 4:
                novo = new Sentinela(nome, idade);
                break;
            case 5:
                novo = new Nautilus(nome, idade);
                break;
            case 6:
                novo = new Tita(nome, idade);
                break;
            default:
                System.out.println("Modelo inválido.");
                return;
        }

        if(frota.cadastrar(novo) == false){
            System.out.println("Androide duplicado não permitido.");
        }
    }

    private void lerLubrificacao(){
        frota.listar();
        System.out.print("Índice do androide: ");
        Androide selecionado = frota.buscar(lerInteiro());
        if(selecionado == null){
            return;
        }

        Insumo[] insumos = Insumo.values();
        for(int i = 0; i < insumos.length; i++){
            System.out.println(i + " - " + insumos[i].name() + " (Estoque: " + almoxarifado.getQuantidade(insumos[i]) + ")");
        }

        System.out.print("Índice do insumo: ");
        int indiceInsumo = lerInteiro();
        if(indiceInsumo >= 0 && indiceInsumo < insumos.length){
            try{
                gerenciadorAtividades.lubrificar(selecionado, insumos[indiceInsumo], almoxarifado, frota, tempo);
            }catch(Exception e){
                System.out.println("Operação não realizada: " + e.getMessage());
            }
        }
    }

    private int lerInteiro(){
        while(true){
            try{
                return Integer.parseInt(scanner.nextLine());
            }catch(NumberFormatException e){
                System.out.print("Entrada inválida. Digite um número inteiro: ");
            }
        }
    }
}