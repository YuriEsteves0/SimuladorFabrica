package org.example.Model;

import org.example.Enum.TipoRecurso;

public class Recurso {
    TipoRecurso nomeRecurso;
    int quantidade;

    public Recurso() {
    }

    public Recurso(TipoRecurso nomeRecurso) {
        this.nomeRecurso = nomeRecurso;
        this.quantidade = 200;
    }

    public TipoRecurso getNomeRecurso() {
        return nomeRecurso;
    }

    public void setNomeRecurso(TipoRecurso nomeRecurso) {
        this.nomeRecurso = nomeRecurso;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}
