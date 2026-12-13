/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhoandroideoo;
import com.mycompany.trabalhoandroideoo.almoxarifado.Almoxarifado;
import com.mycompany.trabalhoandroideoo.almoxarifado.Insumo;
import com.mycompany.trabalhoandroideoo.estados.EstadoBateria;
import com.mycompany.trabalhoandroideoo.estados.EstadoEstabilidade;
import com.mycompany.trabalhoandroideoo.estados.EstadoIntegridade;
import com.mycompany.trabalhoandroideoo.estados.EstadoLubrificacao;
import java.util.Objects;
/**
 *
 * @author Gabriel Pereira Mendonça 202576020
 */
public abstract class Androide {
    private String nome;
    private int idade;
    private int nivel;
    private int experiencia;
    private int bateria;
    private int lubrificacao;
    private int estabilidade;
    private int integridade;
    
    
    public Androide(String nome, int idade) {
        this.nome = nome;
        setIdade(idade);
        this.nivel = 0;
        this.experiencia = 0;
        this.bateria = 80;
        this.lubrificacao = 80;
        this.estabilidade = 80;
        setIntegridade();
        
    }
    
    
    
    public Androide(String nome, int idade, int nivel, int experiencia ,int bateria, int lubrificacao, int estabilidade) {
        this.nome = nome;
        setIdade(idade);
        setNivel(nivel);
        setExperiencia(experiencia);
        this.bateria = 0;
        setBateria(bateria);
        this.lubrificacao = 0;
        setLubrificacao(lubrificacao);
        this.estabilidade = 0;
        setEstabilidade(estabilidade);
        setIntegridade();
    }

    public String getNome() {
        return this.nome;
    }

    public int getIdade() {
        return this.idade;
    }

    public int getNivel() {
        return this.nivel;
    }

    public int getExperiencia() {
        return this.experiencia;
    }

    public int getBateria() {
        return this.bateria;
    }
    
    public EstadoBateria getEstadoBateria(){
        return EstadoBateria.classificar(this.bateria);
    }

    public int getLubrificacao() {
        return this.lubrificacao;
    }
    
    public EstadoLubrificacao getEstadoLubrificacao(){
        return EstadoLubrificacao.classificar(this.lubrificacao);
    }

    public int getEstabilidade() {
        return this.estabilidade;
    }
    
    public EstadoEstabilidade getEstadoEstabilidade() {
        return EstadoEstabilidade.classificar(this.estabilidade);
    }

    public int getIntegridade() {
        return this.integridade;
    }
    
    public EstadoIntegridade getEstadoIntegridade() {
        return EstadoIntegridade.classificar(this.integridade);
    }
    
    public boolean estaAtivo(){
        return getEstadoIntegridade() != EstadoIntegridade.DESATIVADO;
    }

    public void setBateria(int bateria) {
        if(this.bateria + bateria >= 0 && this.bateria + bateria <= 99){
            this.bateria = this.bateria + bateria;
        }
        else if(this.bateria + bateria > 99){
            this.bateria = 99;
        }
        else if(this.bateria + bateria < 0){
             this.bateria = 0;
        }
        this.setIntegridade();
    }

    public void setLubrificacao(int lubrificacao) {
        if(this.lubrificacao + lubrificacao >= 0 && this.lubrificacao + lubrificacao <= 99){
            this.lubrificacao = this.lubrificacao + lubrificacao;
        }
        else if(this.lubrificacao + lubrificacao > 99){
            this.lubrificacao = 99;
        }
        else if(this.lubrificacao + lubrificacao < 0){
             this.lubrificacao = 0;
        }
        this.setIntegridade();
    }
            

    public void setEstabilidade(int estabilidade) {
        if(this.estabilidade + estabilidade >= 0 && this.estabilidade + estabilidade <= 99){
            this.estabilidade = this.estabilidade + estabilidade;
        }
        else if(this.estabilidade + estabilidade > 99){
            this.estabilidade = 99;
        }
        else if(this.estabilidade + estabilidade < 0){
             this.estabilidade = 0;
        }
        this.setIntegridade();
    }
    
  
   
       
    private void setIntegridade(){
        if(this.bateria == 0 || this.lubrificacao == 0 || this.estabilidade == 0){
            this.integridade = 0;
            
            return;
        }
        
        this.integridade = (this.bateria + this.lubrificacao + this.estabilidade)/3;
        
     
    }
    
    public void aumentaXP(int quantidade){
        if(!estaAtivo()){
            System.out.println("Androide Inativo");
            return;
        }
        
        if(quantidade >= 0){
        this.experiencia = this.experiencia + quantidade;
           while(this.experiencia >= 100){
               if(this.nivel < 99){
                    this.experiencia = this.experiencia - 100;
                    this.nivel++;
                    beneficioNovoNivel();    
               }
               else if(this.nivel == 99){
                   this.experiencia = 99;
                   return;
               }
           }
           return;
        }
        
        System.out.println("Valor invalido");
    }
    
    
    
    protected abstract void beneficioNovoNivel();
    
    private void setNivel(int nivel){
        if(nivel >= 0 && nivel <= 99){
            this.nivel = nivel;
        }
        else if(nivel > 99){
            this.nivel = 99;
        }
        else{
            this.nivel = 0;
        }
    }
     
    private void setIdade(int idade){
        if(idade > 0){
            this.idade = idade;
            return;
        }
        this.idade = 0;
    
    }
    
    private void setExperiencia(int quantidade){
        if(quantidade >= 0 && quantidade <= 99){
            this.experiencia = quantidade;
        }
        else if(quantidade > 99){
            this.experiencia = 99;
        }
        else{
            this.experiencia = 0;
        }
    }
    
 
    public void lubrificar(Insumo insumo, Almoxarifado almoxarifado){
        if(estaAtivo() == false){
            throw new IllegalStateException("Androide desativado não pode ser lubrificado.");
        }
        if(insumo == null || almoxarifado == null){
            throw new IllegalArgumentException("Insumo ou almoxarifado inválido.");
        }
        if(insumo.ehCompativel(this) == false){
            throw new IllegalArgumentException("Insumo " + insumo + " não é compatível com o modelo " + this.getClass().getSimpleName() + ".");
        }
        almoxarifado.retirar(insumo);
        this.setLubrificacao(insumo.getLubrificacao());
    }
    
    @Override
    public boolean equals(Object objeto){
        if(this == objeto){
            return true;
        }
        if(objeto == null || getClass() != objeto.getClass()){
            return false;
        }
        Androide androide = (Androide) objeto;
       
        return (Objects.equals(this.getNome(), androide.getNome())
                && this.getIdade() == androide.getIdade() 
                && this.getNivel() == androide.getNivel() 
                && this.getExperiencia() == androide.getExperiencia()
                && this.getBateria() == androide.getBateria()
                && this.getLubrificacao() == androide.getLubrificacao()
                && this.getEstabilidade() == androide.getEstabilidade()
                && this.getIntegridade() == androide.getIntegridade());
    }

    @Override
    public int hashCode() {
    return Objects.hash(getClass(), nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade, integridade);
}
    
    
    
    public void estadoAtual() {
    System.out.println("Androide: " + getNome() );
    System.out.println("Integridade: " + getEstadoIntegridade().getDescricao());
    System.out.println("Bateria: " + getEstadoBateria().getDescricao());
    System.out.println("Lubrificação: " + getEstadoLubrificacao().getDescricao());
    System.out.println("Estabilidade: " + getEstadoEstabilidade().getDescricao());
    }
    
    public void informacoes(){
        System.out.println("Androide: " + getNome());
        System.out.println("Idade " + getIdade());
        System.out.println("Nivel: " + getNivel());
        System.out.println("Experiencia: " + getExperiencia());
        System.out.println("Bateria: " + getBateria());
        System.out.println("Lubrificacao: " + getLubrificacao());
        System.out.println("Estabilidade: " + getEstabilidade());
        System.out.println("Integridade: " + getIntegridade());
    }
}
    
   
    
 
    
