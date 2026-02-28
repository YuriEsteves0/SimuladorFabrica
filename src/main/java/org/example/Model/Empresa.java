package org.example.Model;

import java.util.*;

public class Empresa {
    public String nomeEmpresa;
    public Float dinheiro;
    public int tamanhoEsteira;
    public int totalTicks;
    public Queue<Produto> produtos = new ArrayDeque<>();
    public Queue<Produto> filaCNC = new ArrayDeque<>();
    public Queue<Produto> filaLSR = new ArrayDeque<>();
    public Queue<Produto> filaQLTY = new ArrayDeque<>();
    public int totalPedidosGerados = 0;
    public List<Produto> produtosEmProcessamento = new ArrayList<>();
    public List<Funcionario> funcionarios = new ArrayList<>();
    public List<Recurso> recursos = new ArrayList<>();
    public List<Maquina> maquinas = new ArrayList<>();
    public int produtosFeitos = 0;
    public List<Log> logs = new ArrayList<>();
    public Stack<Comando> historicoComandos = new Stack<>();

    public Empresa() {
        this.totalTicks = 0;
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
        this.totalTicks = 0;
    }

    public void adicionarComando(String comandoStr, String hora) {
        Comando comando = new Comando(hora, comandoStr);
        this.historicoComandos.push(comando);
    }

    public boolean manusearDinheiro(boolean somar, float quantidade){
        if(somar){
            this.dinheiro += quantidade;

            return true;
        }else{
            if(this.dinheiro < quantidade){
                return false;
            }
            this.dinheiro -= quantidade;
            return true;
        }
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

    public void adicionarFilaCNC(Produto produto){
        this.filaCNC.add(produto);
    }

    public void adicionarFilaQLT(Produto produto){
        this.filaQLTY.add(produto);
    }

    public Stack<Comando> getHistoricoComandos() {
        return historicoComandos;
    }

    public void setHistoricoComandos(Stack<Comando> historicoComandos) {
        this.historicoComandos = historicoComandos;
    }

    public Queue<Produto> getFilaCNC() {
        return filaCNC;
    }

    public void setFilaCNC(Queue<Produto> filaCNC) {
        this.filaCNC = filaCNC;
    }

    public Queue<Produto> getFilaLSR() {
        return filaLSR;
    }

    public Queue<Produto> getFilaQLTY() {
        return filaQLTY;
    }

    public void setFilaQLTY(Queue<Produto> filaQLTY) {
        this.filaQLTY = filaQLTY;
    }

    public void setFilaLSR(Queue<Produto> filaLSR) {
        this.filaLSR = filaLSR;
    }

    public void adicionarFilaLSR(Produto produto){
        this.filaLSR.add(produto);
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
