/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo.io;

import com.mycompany.trabalhoandroideoo.Androide;
import com.mycompany.trabalhoandroideoo.almoxarifado.Almoxarifado;
import com.mycompany.trabalhoandroideoo.almoxarifado.Insumo;
import com.mycompany.trabalhoandroideoo.modelos.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Thiago Pereira Vital 202576027
 */
public class GerenciadorCSV{

    public static void carregarEstoque(String caminho, Almoxarifado almoxarifado){
        try(BufferedReader leitor = new BufferedReader(new FileReader(caminho, StandardCharsets.UTF_8))){
            leitor.readLine();
            int linha = 2;

            for(String texto = leitor.readLine(); texto != null; texto = leitor.readLine(), linha++){
                String[] colunas = texto.split(";");

                if(colunas.length != 2){
                    System.out.println("Linha " + linha + " ignorada: esperado 2 colunas.");
                    continue;
                }

                try{
                    Insumo insumo = Insumo.valueOf(colunas[0].toUpperCase());
                    int qtd = Integer.parseInt(colunas[1]);
                    almoxarifado.definirQuantidade(insumo, qtd);
                }catch(IllegalArgumentException e){
                    System.out.println("Linha " + linha + " ignorada: insumo desconhecido ou quantidade inválida.");
                }
            }
        }catch(IOException e){
            System.out.println("Erro ao ler arquivo de estoque: " + e.getMessage());
        }
    }

    public static List<Androide> importarAndroides(String caminho){
        List<Androide> lista = new ArrayList<>();

        try(BufferedReader leitor = new BufferedReader(new FileReader(caminho, StandardCharsets.UTF_8))){
            leitor.readLine();
            int linha = 2;

            for(String texto = leitor.readLine(); texto != null; texto = leitor.readLine(), linha++){
                String[] colunas = texto.split(";");

                if(colunas.length != 8){
                    System.out.println("Linha " + linha + " ignorada: esperado 8 colunas.");
                    continue;
                }

                try{
                    String modelo = colunas[0].toUpperCase();
                    String nome = colunas[1];
                    int idade = Integer.parseInt(colunas[2]);
                    int nivel = Integer.parseInt(colunas[3]);
                    int xp = Integer.parseInt(colunas[4]);
                    int bat = Integer.parseInt(colunas[5]);
                    int lub = Integer.parseInt(colunas[6]);
                    int est = Integer.parseInt(colunas[7]);

                    if(dadosValidos(nome, idade, nivel, xp, bat, lub, est) == false){
                        System.out.println("Linha " + linha + " ignorada: valores fora dos limites.");
                        continue;
                    }

                    Androide novo = criarAndroide(modelo, nome, idade, nivel, xp, bat, lub, est);
                    if(lista.contains(novo) == false){
                        lista.add(novo);
                    }
                }catch(IllegalArgumentException e){
                    System.out.println("Linha " + linha + " ignorada: " + e.getMessage());
                }
            }
        }catch(IOException e){
            System.out.println("Erro ao ler arquivo de androides: " + e.getMessage());
        }

        return lista;
    }

    public static void exportarAndroides(List<Androide> androides){
        File pasta = new File("saida");
        pasta.mkdirs();
        String dataHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        File arquivo = gerarArquivoUnico(pasta, "androides_" + dataHora);

        try(PrintWriter escritor = new PrintWriter(arquivo, StandardCharsets.UTF_8)){
            escritor.println("modelo;nome;idade;nivel;experiencia;bateria;lubrificacao;estabilidade");

            for(Androide androide : androides){
                escritor.println(codigoModelo(androide) + ";" + androide.getNome() + ";" + androide.getIdade() + ";"
                        + androide.getNivel() + ";" + androide.getExperiencia() + ";" + androide.getBateria() + ";"
                        + androide.getLubrificacao() + ";" + androide.getEstabilidade());
            }

            System.out.println("Salvo em: " + arquivo.getPath());
        }catch(IOException e){
            System.out.println("Erro ao exportar androides: " + e.getMessage());
        }
    }

    public static void exportarEstatisticas(List<String> estatisticas){
        File pasta = new File("saida");
        pasta.mkdirs();
        String dataHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        File arquivo = gerarArquivoUnico(pasta, "estatisticas_" + dataHora);

        try(PrintWriter escritor = new PrintWriter(arquivo, StandardCharsets.UTF_8)){
            escritor.println("indicador;valor");

            for(String linha : estatisticas){
                escritor.println(linha);
            }

            System.out.println("Salvo em: " + arquivo.getPath());
        }catch(IOException e){
            System.out.println("Erro ao exportar estatísticas: " + e.getMessage());
        }
    }

    private static File gerarArquivoUnico(File pasta, String nomeBase){
        File arquivo = new File(pasta, nomeBase + ".csv");
        int contador = 2;
        while(arquivo.exists()){
            arquivo = new File(pasta, nomeBase + "_" + contador + ".csv");
            contador++;
        }
        return arquivo;
    }

    private static boolean dadosValidos(String nome, int idade, int... atributos){
        if(nome.isEmpty()){
            return false;
        }
        if(idade < 0){
            return false;
        }
        for(int valor : atributos){
            if(valor < 0 || valor > 99){
                return false;
            }
        }
        return true;
    }

    private static Androide criarAndroide(String modelo, String nome, int idade, int nivel, int xp, int bat, int lub, int est){
        return switch(modelo){
            case "FALCAO" -> new Falcao(nome, idade, nivel, xp, bat, lub, est);
            case "FALCAO_ORBITAL" -> new FalcaoOrbital(nome, idade, nivel, xp, bat, lub, est);
            case "HOLO" -> new Holo(nome, idade, nivel, xp, bat, lub, est);
            case "SENTINELA" -> new Sentinela(nome, idade, nivel, xp, bat, lub, est);
            case "NAUTILUS" -> new Nautilus(nome, idade, nivel, xp, bat, lub, est);
            case "TITA" -> new Tita(nome, idade, nivel, xp, bat, lub, est);
            default -> throw new IllegalArgumentException("modelo desconhecido: " + modelo);
        };
    }

    private static String codigoModelo(Androide androide){
        if(androide instanceof FalcaoOrbital) return "FALCAO_ORBITAL";
        if(androide instanceof Falcao) return "FALCAO";
        if(androide instanceof Holo) return "HOLO";
        if(androide instanceof Sentinela) return "SENTINELA";
        if(androide instanceof Nautilus) return "NAUTILUS";
        return "TITA";
    }
}
