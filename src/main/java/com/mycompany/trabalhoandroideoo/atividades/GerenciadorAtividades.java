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
import com.mycompany.trabalhoandroideoo.Frota;
import com.mycompany.trabalhoandroideoo.almoxarifado.Almoxarifado;
import com.mycompany.trabalhoandroideoo.almoxarifado.Insumo;
import com.mycompany.trabalhoandroideoo.excecoes.AtividadeRecusadaException;
import com.mycompany.trabalhoandroideoo.tempo.GerenciadorTempo;

public class GerenciadorAtividades {

    private TreinamentoCircuito treinamento;
    private MapeamentoSetor mapeamento;
    private Diagnostico diagnostico;
    private Recarga recarga;
    private CompeticaoRobotica competicao;
    private UsoHabilidadeEspecial habilidadePadrao;
    private UsoHabilidadeEspecial habilidadeAutodidata;

    public GerenciadorAtividades() {
        this.treinamento = new TreinamentoCircuito();
        this.mapeamento = new MapeamentoSetor();
        this.diagnostico = new Diagnostico();
        this.recarga = new Recarga();
        this.competicao = new CompeticaoRobotica();
        this.habilidadePadrao = new UsoHabilidadeEspecial(1);
        this.habilidadeAutodidata = new UsoHabilidadeEspecial(2);
    }

    public void treinarNoCircuito(Androide androide, Frota frota, GerenciadorTempo tempo) throws AtividadeRecusadaException {
        treinamento.executar(androide);
        recarga.registrarOutraAtividade(androide);
        tempo.avancarTempo(frota);
    }

    public void mapearSetor(Androide androide, Frota frota, GerenciadorTempo tempo) throws AtividadeRecusadaException {
        mapeamento.executar(androide);
        recarga.registrarOutraAtividade(androide);
        tempo.avancarTempo(frota);
    }

    public void executarDiagnostico(Androide androide, Frota frota, GerenciadorTempo tempo) throws AtividadeRecusadaException {
        diagnostico.executar(androide);
        recarga.registrarOutraAtividade(androide);
        tempo.avancarTempo(frota);
    }

    public void lubrificar(Androide androide, Insumo insumo, Almoxarifado almoxarifado, Frota frota, GerenciadorTempo tempo) throws AtividadeRecusadaException {
        if (androide == null) {
            throw new AtividadeRecusadaException("Androide invalido.");
        }
        if (!androide.estaAtivo()) {
            throw new AtividadeRecusadaException("Androide desativado nao pode ser lubrificado.");
        }
        if (androide.getLubrificacao() >= 90) {
            throw new AtividadeRecusadaException("Lubrificacao deve ser menor que 90 para lubrificar.");
        }
        androide.lubrificar(insumo, almoxarifado);
        recarga.registrarOutraAtividade(androide);
        tempo.avancarTempo(frota);
    }

    public void recarregar(Androide androide, Frota frota, GerenciadorTempo tempo) throws AtividadeRecusadaException {
        recarga.executar(androide);
        tempo.avancarTempo(frota);
    }

    public void disputarCompeticao(Androide androide, Frota frota, GerenciadorTempo tempo) throws AtividadeRecusadaException {
        competicao.executar(androide);
        recarga.registrarOutraAtividade(androide);
        tempo.avancarTempo(frota);
    }

    public void usarHabilidadeEspecial(Androide androide, int opcaoHabilidade, Frota frota, GerenciadorTempo tempo) throws AtividadeRecusadaException {
        if (opcaoHabilidade == 2) {
            habilidadeAutodidata.executar(androide);
        } else {
            habilidadePadrao.executar(androide);
        }
        recarga.registrarOutraAtividade(androide);
        tempo.avancarTempo(frota);
    }
}