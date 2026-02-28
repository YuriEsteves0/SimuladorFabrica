package org.example.Model;

import org.example.Enum.NomeFuncionario;

public class Funcionario {
    private int idFuncionario;
    private NomeFuncionario nomeFuncionario;
    private float estresse; // Maximo 1.0f
    private static int contadorID = 0;

    public Funcionario() {
        this.idFuncionario = ++contadorID;
    }

    public Funcionario(NomeFuncionario nomeFuncionario) {
        this.idFuncionario = ++contadorID;
        this.nomeFuncionario = nomeFuncionario;
        this.estresse = 0.0f;
    }

//    public void imprimirInfo() {
//        System.out.println("Nome: " + nomeFuncionario);
//        System.out.println("Estresse: " + estresse);
//        System.out.println("---------------------------");
//    }

    public NomeFuncionario getNomeFuncionario() {
        return nomeFuncionario;
    }

    public static int getContadorID() {
        return contadorID;
    }

    public static void setContadorID(int contadorID) {
        Funcionario.contadorID = contadorID;
    }

    public int getIdFuncionario() {
        return idFuncionario;
    }

    public void setIdFuncionario(int idFuncionario) {
        this.idFuncionario = idFuncionario;
    }

    public void setNomeFuncionario(NomeFuncionario nomeFuncionario) {
        this.nomeFuncionario = nomeFuncionario;
    }

    public float getEstresse() {
        return estresse;
    }

    public void setEstresse(float estresse) {
        this.estresse = estresse;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "idFuncionario=" + idFuncionario +
                ", nomeFuncionario=" + nomeFuncionario +
                ", estresse=" + estresse +
                '}';
    }
}

