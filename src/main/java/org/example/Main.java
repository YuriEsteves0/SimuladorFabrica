package org.example;


import org.example.Enum.*;
import org.example.Helper.Helper;
import org.example.Model.*;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        String nomeEmpresaConfig = config();
        Empresa empresa = criarEmpresa(nomeEmpresaConfig);

        while(true){
            terminal(empresa);

            Scanner scanner = new Scanner(System.in);
            String comando = scanner.nextLine();

            Helper.verifComando(comando, empresa);
        }
    }

    public static Empresa criarEmpresa(String nomeEmpresa){

        Funcionario funcionario = new Funcionario(NomeFuncionario.YURI);
        Funcionario funcionario2 = new Funcionario(NomeFuncionario.JESSICA);
        Funcionario funcionario3 = new Funcionario(NomeFuncionario.MARCOS);
        Funcionario funcionario4 = new Funcionario(NomeFuncionario.OTAVIO);
        Recurso recurso = new Recurso(TipoRecurso.ACO);
        Recurso recurso2 = new Recurso(TipoRecurso.FERRO);

        LocalTime agora = LocalTime.now();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("HH:mm");

        Empresa empresa = new Empresa();
        empresa.setNomeEmpresa(nomeEmpresa);
        empresa.setProdutos(new ArrayDeque<>());
        empresa.setDinheiro(20000f);
        empresa.adicionarRecurso(recurso);
        empresa.adicionarRecurso(recurso2);
        empresa.adicionarFuncionario(funcionario);
        empresa.adicionarFuncionario(funcionario2);
        empresa.adicionarFuncionario(funcionario3);
        empresa.adicionarFuncionario(funcionario4);
        empresa.adicionarMaquina(new CNC(
                funcionario
        ));
        empresa.adicionarMaquina(new LSR(
                funcionario2
        ));
        empresa.adicionarMaquina(new QLT(
                funcionario3
        ));
        return empresa;
    }

    public static String config(){
        System.out.println("Digite o nome da empresa.");
        Scanner scanner = new Scanner(System.in);

        String nomeEmpresa = scanner.nextLine();
        return Objects.requireNonNullElse(nomeEmpresa, "Logistics");
    }

    public static void terminal(Empresa empresa){
        int saudeGeral = 0;
        int qntMaquinas = 0;

        LocalDateTime agora = LocalDateTime.now();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String horaFormatada = agora.format(formatador);

        for(Maquina maquina : empresa.maquinas){
            saudeGeral += (int) (maquina.getSaudeMaquina() * 100);
            qntMaquinas++;
        }
        int calculoSaude = saudeGeral / qntMaquinas;

        System.out.println(Cores.VERMELHO + "[ FABRICA " + empresa.getNomeEmpresa().toUpperCase() + " v1.0 ] " + Cores.RESET + Cores.CINZA + "---------------------------- " + Cores.RESET + "[ " + horaFormatada + " ]");
        System.out.println("DINHEIRO: " + Cores.VERDE + "$" + empresa.getDinheiro() + Cores.RESET + " | SAÚDE GERAL: " + Cores.VERDE + calculoSaude + "%" + Cores.RESET + " | PEDIDOS PENDENTES: " + empresa.getProdutos().size());
        System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);

        for(Maquina maquina : empresa.maquinas){

            int saudeMaquina = (int) Math.round(maquina.getSaudeMaquina() * 100);

            String corStatus = (maquina.getStatusMaquina().toString().equals("OPERANDO")) ? Cores.VERDE : Cores.VERMELHO;
            if(maquina.getStatusMaquina() == StatusMaquina.OPERANDO){
                if(maquina.getTipoMaquina() == TipoMaquina.CNC){
                    System.out.println("MAQUINA " + maquina.getId() + " [CNC-CORTE]   | STATUS: [" + corStatus + "OPERANDO" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%   | OPERADOR: " + maquina.getFuncionario().getNomeFuncionario());
                }else if(maquina.getTipoMaquina() == TipoMaquina.LSR){
                    System.out.println("MAQUINA " + maquina.getId() + " [LSR-LASER]   | STATUS: [" + corStatus + "OPERANDO" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%   | OPERADOR: " + maquina.getFuncionario().getNomeFuncionario());
                }else{
                    System.out.println("MAQUINA " + maquina.getId() + " [QLTY]   | STATUS: [" + corStatus + "OPERANDO" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%   | OPERADOR: " + maquina.getFuncionario().getNomeFuncionario());
                }

                if(maquina.getProdutoAtual() == null){
                    System.out.println("PROCESSO: 0%");
                    System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
                }else{
                    int progressoFormatado = (int) (maquina.getProdutoAtual().getPorcentagemCompleto() * 100);
                    String corProgresso;

                    if (progressoFormatado < 30) {
                        corProgresso = Cores.VERMELHO;
                    } else if (progressoFormatado < 50) {
                        corProgresso = Cores.ROXO_BRILHANTE;
                    } else if (progressoFormatado < 70) {
                        corProgresso = Cores.AMARELO;
                    } else {
                        corProgresso = Cores.VERDE;
                    }

                    System.out.println("PROCESSO: " + corProgresso + progressoFormatado + Cores.RESET + "%");
                    System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
                }
            }else if(maquina.getStatusMaquina() == StatusMaquina.DESLIGADO){
                String nomeOperador = (maquina.getFuncionario() != null) ? maquina.getFuncionario().getNomeFuncionario().name() : "SEM OPERADOR";
                if(maquina.getTipoMaquina() == TipoMaquina.CNC){
                    System.out.println("MAQUINA " + maquina.getId() + " [CNC-CORTE]   | STATUS: [" + corStatus + "!!ERRO!!" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%   | OPERADOR: " + nomeOperador);
                }else if(maquina.getTipoMaquina() == TipoMaquina.LSR){
                    System.out.println("MAQUINA " + maquina.getId() + " [LSR-LASER]   | STATUS: [" + corStatus + "!!ERRO!!" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%   | OPERADOR: " + nomeOperador);
                }else{
                    System.out.println("MAQUINA " + maquina.getId() + " [QLTY]   | STATUS: [" + corStatus + "!!ERRO!!" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%   | OPERADOR: " + nomeOperador);
                }

                System.out.println("PROCESSO: 0%");
                System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
                Log log = new Log(Helper.pegarHoraAtual(), "MAQUINA " + maquina.getId() + " ESTA " + Cores.VERMELHO + "!DESLIGADA!" + Cores.RESET);
                empresa.adicionarLog(log);
            }else if(maquina.getStatusMaquina() == StatusMaquina.STANDBY){
                String nomeOperador = (maquina.getFuncionario() != null) ? maquina.getFuncionario().getNomeFuncionario().name() : "SEM OPERADOR";
                if(maquina.getTipoMaquina() == TipoMaquina.CNC){
                    System.out.println("MAQUINA " + maquina.getId() + " [CNC-CORTE]   | STATUS: [" + corStatus + "!!ERRO!!" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%   | OPERADOR: " + nomeOperador);
                }else if(maquina.getTipoMaquina() == TipoMaquina.LSR){
                    System.out.println("MAQUINA " + maquina.getId() + " [LSR-LASER]   | STATUS: [" + corStatus + "!!ERRO!!" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%   | OPERADOR: " + nomeOperador);
                }else{
                    System.out.println("MAQUINA " + maquina.getId() + " [QLTY]   | STATUS: [" + corStatus + "!!ERRO!!" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%   | OPERADOR: " + nomeOperador);
                }
                System.out.println("PROCESSO: 0%");
                System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
            }
        }

        System.out.print("RECURSOS: ");
        for(Recurso recurso : empresa.recursos){
            String corRecurso = (recurso.getNomeRecurso().equals(TipoRecurso.ACO)) ? Cores.CIANO : Cores.ROXO_BRILHANTE;
            System.out.print(corRecurso + recurso.getNomeRecurso() + Cores.RESET + ": " + recurso.getQuantidade() + "KG | ");
        }
        System.out.println("PRODUTOS FEITOS: " + empresa.produtosFeitos + "un");
        System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
        if(!empresa.logs.isEmpty()){
            System.out.println("LOGS:");
            empresa.getLogs().forEach(log -> {
                System.out.println("[" + Cores.AMARELO + log.getHora() + "] " + Cores.RESET + log.getMensagem());
            });
            empresa.getLogs().clear();
            System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
        }
        System.out.println("digite 'help' para obter ajuda");
        System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
        System.out.print("COMANDO: > ");
    }

}

