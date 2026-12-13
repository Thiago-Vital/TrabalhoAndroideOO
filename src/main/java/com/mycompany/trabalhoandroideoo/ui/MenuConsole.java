/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo.ui;

import com.mycompany.trabalhoandroideoo.Androide;
import com.mycompany.trabalhoandroideoo.Frota;
import com.mycompany.trabalhoandroideoo.almoxarifado.Almoxarifado;
import com.mycompany.trabalhoandroideoo.almoxarifado.Insumo;
import com.mycompany.trabalhoandroideoo.io.GerenciadorCSV;
import com.mycompany.trabalhoandroideoo.modelos.*;
// PESSOA 2: importar aqui a classe de controle de tempo/oficina e habilidades (se necessário)

import java.util.Scanner;

/**
 * @author Thiago Pereira Vital 202576027
 */
public class MenuConsole{

    private final Frota frota = new Frota();
    private final Almoxarifado almoxarifado = new Almoxarifado();
    private final Scanner scanner = new Scanner(System.in);
    // PESSOA 2: instanciar aqui o controlador de tempo/atividades (ex.: private final ControladorTempo tempo = new ControladorTempo();)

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
                        // PESSOA 1/2: selecionar androide da frota e chamar androide.informacoes();
                        break;
                    case 5:
                        // PESSOA 1/2: selecionar androide da frota e chamar androide.estadoAtual();
                        break;
                    case 6:
                        // PESSOA 2: selecionar androide e chamar método de Treinar no Circuito + avançar tempo (2 unidades)
                        break;
                    case 7:
                        // PESSOA 2: selecionar androide e chamar método de Mapear Setor + avançar tempo (3 unidades)
                        break;
                    case 8:
                        // PESSOA 2: selecionar androide e chamar método de Executar Diagnóstico + avançar tempo (1 unidade)
                        break;
                    case 9:
                        lerLubrificacao();
                        break;
                    case 10:
                        frota.listar();
                        System.out.print("Indice do androide: ");
                        Androide paraRecarregar = frota.buscar(lerInteiro());
                        if(paraRecarregar != null){
                            paraRecarregar.recarregar();
                            // PESSOA 2: avançar 1 unidade de tempo após recarregar com sucesso
                        }
                        break;
                    case 11:
                        // PESSOA 2: selecionar androide e chamar método de Disputar Competição + avançar tempo (3 unidades)
                        break;
                    case 12:
                        // PESSOA 1/2: selecionar androide, verificar interface de habilidade (instanceof) e executar habilidade
                        break;
                    case 13:
                        almoxarifado.repor();
                        break;
                    case 14:
                        // PESSOA 2: substituir os argumentos (1, 0) pelos getters reais de turnoAtual e tempoNoTurno
                        for(String linha : frota.gerarEstatisticas(almoxarifado, 1, 0)){
                            System.out.println(linha);
                        }
                        break;
                    case 15:
                        // PESSOA 2: substituir os argumentos (1, 0) pelos getters reais de turnoAtual e tempoNoTurno
                        GerenciadorCSV.exportarEstatisticas(frota.gerarEstatisticas(almoxarifado, 1, 0));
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
            selecionado.lubrificar(insumos[indiceInsumo], almoxarifado);
            // PESSOA 2: avançar 1 unidade de tempo após lubrificar com sucesso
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
