package org.example.Model;

public class Log {
    private String hora;
    private String mensagem;

    public Log(String hora, String mensagem) {
        this.hora = hora;
        this.mensagem = mensagem;
    }

    public Log() {
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}
