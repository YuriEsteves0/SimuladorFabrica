package org.example.Model;

import org.example.Enum.EtapasMaquinas;

public class Produto {
    protected int id;
    private String nome;
    private float porcentagemCompleto;
    private EtapasMaquinas etapaAtual;
    private boolean danificado;
    protected static int contadorID = 0;
    private boolean disponivel = true;

    public Produto() {
        this.id = ++contadorID;
    }

    public Produto(String nome, float porcentagemCompleto, EtapasMaquinas etapaAtual) {
        this.id = ++contadorID;
        this.nome = nome;
        this.porcentagemCompleto = porcentagemCompleto;
        this.etapaAtual = etapaAtual;
        this.danificado = false;
    }

    public boolean isDanificado() {
        return danificado;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public static int getContadorID() {
        return contadorID;
    }

    public static void setContadorID(int contadorID) {
        Produto.contadorID = contadorID;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public void setDanificado(boolean danificado) {
        this.danificado = danificado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getPorcentagemCompleto() {
        return porcentagemCompleto;
    }

    public void setPorcentagemCompleto(float porcentagemCompleto) {
        this.porcentagemCompleto = porcentagemCompleto;
    }

    public EtapasMaquinas getEtapaAtual() {
        return etapaAtual;
    }

    public void setEtapaAtual(EtapasMaquinas etapaAtual) {
        this.etapaAtual = etapaAtual;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", porcentagemCompleto=" + porcentagemCompleto +
                ", etapaAtual=" + etapaAtual +
                ", danificado=" + danificado +
                '}';
    }
}
