package org.example.Model;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class Empresa {
    public String nomeEmpresa;
    public Float dinheiro;
    public int tamanhoEsteira;
    public int totalTicks;
    public Queue<Produto> produtos = new ArrayDeque<>();
    public int totalPedidosGerados = 0;
    public List<Produto> produtosEmProcessamento = new ArrayList<>();
    public List<Funcionario> funcionarios = new ArrayList<>();
    public List<Recurso> recursos = new ArrayList<>();
    public List<Maquina> maquinas = new ArrayList<>();
    public int produtosFeitos = 0;
    public List<Log> logs = new ArrayList<>();

    public Empresa() {
        this.totalTicks = 1;
        this.tamanhoEsteira = 5;
    }

    public Empresa(String nomeEmpresa, Float dinheiro, Queue<Produto> produtos, List<Maquina> maquinas, int produtosFeitos, List<Recurso> recursos, List<Log> logs) {
        this.nomeEmpresa = nomeEmpresa;
        this.dinheiro = dinheiro;
        this.produtos = produtos;
        this.maquinas = maquinas;
        this.produtosFeitos = produtosFeitos;
        this.recursos = recursos;
        this.logs = logs;
        this.tamanhoEsteira = 5;
        this.totalTicks = 1;
    }

    public void adicionarRecurso(Recurso recurso) {
        this.recursos.add(recurso);
    }

    public void adicionarLog(Log log) {
        this.logs.add(log);
    }

    public void adicionarMaquina(Maquina maquina) {
        this.maquinas.add(maquina);
    }

    public void adicionarProdutoEmProcessamento(Produto produto){
        this.produtosEmProcessamento.add(produto);
    }

    public int getTotalTicks() {
        return totalTicks;
    }

    public int getTotalPedidosGerados() {
        return totalPedidosGerados;
    }

    public List<Produto> getProdutosEmProcessamento() {
        return produtosEmProcessamento;
    }

    public void setProdutosEmProcessamento(List<Produto> produtosEmProcessamento) {
        this.produtosEmProcessamento = produtosEmProcessamento;
    }

    public void setTotalPedidosGerados(int totalPedidosGerados) {
        this.totalPedidosGerados = totalPedidosGerados;
    }

    public void setTotalTicks(int totalTicks) {
        this.totalTicks = totalTicks;
    }

    public void adicionarProdutos(Produto produto){
        this.produtos.add(produto);
    }

    public void adicionarFuncionario(Funcionario funcionario){
        this.funcionarios.add(funcionario);
    }

    public int getTamanhoEsteira() {
        return tamanhoEsteira;
    }

    public void setTamanhoEsteira(int tamanhoEsteira) {
        this.tamanhoEsteira = tamanhoEsteira;
    }

    public String getNomeEmpresa() {
        return nomeEmpresa;
    }

    public List<Log> getLogs() {
        return logs;
    }

    public void setLogs(List<Log> logs) {
        this.logs = logs;
    }

    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }

    public Float getDinheiro() {
        return dinheiro;
    }

    public void setDinheiro(Float dinheiro) {
        this.dinheiro = dinheiro;
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public void setFuncionarios(List<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    public Queue<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(Queue<Produto> produtos) {
        this.produtos = produtos;
    }

    //    public List<Produto> getProdutos() {
//        return produtos;
//    }
//
//    public void setProdutos(List<Produto> produtos) {
//        this.produtos = produtos;
//    }

    public List<Maquina> getMaquinas() {
        return maquinas;
    }

    public void setMaquinas(List<Maquina> maquinas) {
        this.maquinas = maquinas;
    }

    public int getProdutosFeitos() {
        return produtosFeitos;
    }

    public void setProdutosFeitos(int produtosFeitos) {
        this.produtosFeitos = produtosFeitos;
    }

    public List<Recurso> getRecursos() {
        return recursos;
    }

    public void setRecursos(List<Recurso> recursos) {
        this.recursos = recursos;
    }
}
