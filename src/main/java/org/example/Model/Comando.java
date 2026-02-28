package org.example.Model;

public class Comando {
    private String hora;
    private String acao;

    public Comando(String hora, String acao) {
        this.hora = hora;
        this.acao = acao;
    }

    @Override
    public String toString() {
        return "[" + hora + "] " + acao;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getAcao() {
        return acao;
    }

    public void setAcao(String acao) {
        this.acao = acao;
    }
}
