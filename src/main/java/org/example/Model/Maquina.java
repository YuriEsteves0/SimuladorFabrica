package org.example.Model;

import org.example.Enum.StatusMaquina;
import org.example.Enum.TipoMaquina;

public abstract class Maquina {
    protected int id;
    protected TipoMaquina tipoMaquina;
    protected Funcionario funcionario;
    protected Produto produtoAtual;
    protected int tempoProcessamento;
    protected float saudeMaquina;
    protected StatusMaquina statusMaquina;
    private boolean consumiuRecursos;
    protected static int contadorID = 0;

    public Maquina() {
    }

    public Maquina(int id, TipoMaquina tipoMaquina, Funcionario funcionario, int tempoProcessamento, StatusMaquina statusMaquina, boolean consumiuRecursos, Produto produtoAtual) {
        this.id = id;
        this.tipoMaquina = tipoMaquina;
        this.saudeMaquina = 1.0f;
        this.funcionario = funcionario;
        this.tempoProcessamento = tempoProcessamento;
        this.statusMaquina = statusMaquina;
        this.consumiuRecursos = consumiuRecursos;
        this.produtoAtual = produtoAtual;
    }

    public abstract Produto executar(int insumo, Produto produto);

    public TipoMaquina getTipoMaquina() {
        return tipoMaquina;
    }

    public boolean isConsumiuRecursos() {
        return consumiuRecursos;
    }

    public void setConsumiuRecursos(boolean consumiuRecursos) {
        this.consumiuRecursos = consumiuRecursos;
    }

    public void setTipoMaquina(TipoMaquina tipoMaquina) {
        this.tipoMaquina = tipoMaquina;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public float getSaudeMaquina() {
        return saudeMaquina;
    }

    public void setSaudeMaquina(float saudeMaquina) {
        this.saudeMaquina = saudeMaquina;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public int getTempoProcessamento() {
        return tempoProcessamento;
    }

    public void setTempoProcessamento(int tempoProcessamento) {
        this.tempoProcessamento = tempoProcessamento;
    }

    public StatusMaquina getStatusMaquina() {
        return statusMaquina;
    }

    public void setStatusMaquina(StatusMaquina statusMaquina) {
        this.statusMaquina = statusMaquina;
    }

    public Produto getProdutoAtual() {
        return produtoAtual;
    }

    public void setProdutoAtual(Produto produtoAtual) {
        this.produtoAtual = produtoAtual;
    }

    @Override
    public String toString() {
        return "Maquina{" +
                "id=" + id +
                ", tipoMaquina=" + tipoMaquina +
                ", funcionario=" + funcionario +
                ", produtoAtual=" + produtoAtual +
                ", tempoProcessamento=" + tempoProcessamento +
                ", saudeMaquina=" + saudeMaquina +
                ", statusMaquina=" + statusMaquina +
                ", consumiuRecursos=" + consumiuRecursos +
                '}';
    }
}
