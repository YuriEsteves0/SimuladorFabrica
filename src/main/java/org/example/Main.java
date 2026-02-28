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
        empresa.adicionarMaquina(new CNC(
                funcionario
        ));
        empresa.adicionarMaquina(new LSR(
            funcionario2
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

            // TODO("FAZER PARA AS OUTRAS MAQUINAS")

            String corStatus = (maquina.getStatusMaquina().toString().equals("OPERANDO")) ? Cores.VERDE : Cores.VERMELHO;
            if(maquina.getStatusMaquina() == StatusMaquina.OPERANDO){
                if(maquina.getTipoMaquina() == TipoMaquina.CNC){
                    System.out.println("MAQUINA " + maquina.getId() + " [CNC-CORTE]   | STATUS: [" + corStatus + "OPERANDO" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%");
                }else if(maquina.getTipoMaquina() == TipoMaquina.LSR){
                    System.out.println("MAQUINA " + maquina.getId() + " [LSR-LASER]   | STATUS: [" + corStatus + "OPERANDO" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%");
                }else{
                    System.out.println("MAQUINA " + maquina.getId() + " [QLTY]   | STATUS: [" + corStatus + "OPERANDO" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%");
                }

                if(maquina.getProdutoAtual() == null){
                    System.out.println("PROCESSO: 0%");
                    System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
                }else{
                    int progressoFormatado = (int) (maquina.getProdutoAtual().getPorcentagemCompleto() * 100);
                    if(progressoFormatado < 30){
                        System.out.println("PROCESSO: " + Cores.VERMELHO + progressoFormatado + Cores.RESET + "%");
                    }
                    if(progressoFormatado > 30 && progressoFormatado < 50){
                        System.out.println("PROCESSO: " + Cores.ROXO_BRILHANTE + progressoFormatado + Cores.RESET + "%");
                    }
                    if(progressoFormatado > 50 && progressoFormatado < 70){
                        System.out.println("PROCESSO: " + Cores.AMARELO + progressoFormatado + Cores.RESET + "%");
                    }
                    if(progressoFormatado > 70 && progressoFormatado <= 100){
                        System.out.println("PROCESSO: " + Cores.VERDE + progressoFormatado + Cores.RESET + "%");
                    }
                    System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
                }
            }else if(maquina.getStatusMaquina() == StatusMaquina.DESLIGADO){
                System.out.println("MAQUINA " + maquina.getId() + " [CNC-CORTE]   | STATUS: [" + corStatus + "!!ERRO!!" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%");
                System.out.println("PROCESSO: 0%");
                System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
            }else if(maquina.getStatusMaquina() == StatusMaquina.STANDBY){
                System.out.println("MAQUINA " + maquina.getId() + " [CNC-CORTE]   | STATUS: [" + corStatus + "!STANDBY!" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%");
                System.out.println("PROCESSO: 0%");
                System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
            }

//            if(maquina.getTipoMaquina() == TipoMaquina.CNC){
//                String corStatus = (maquina.getStatusMaquina().toString().equals("OPERANDO")) ? Cores.VERDE : Cores.VERMELHO;
//                if(maquina.getStatusMaquina() == StatusMaquina.OPERANDO){
//                    System.out.println("MAQUINA " + maquina.getId() + " [CNC-CORTE]   | STATUS: [" + corStatus + "OPERANDO" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%");
//                    // TODO("EU ACABEI DE COLOCAR ESSE GETPRODUTOATUAL AQUI")
//                    if(maquina.getProdutoAtual() == null){
//                        System.out.println("PROCESSO: 0%");
//                        System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
//                    }else{
//                        int progressoFormatado = (int) (maquina.getProdutoAtual().getPorcentagemCompleto() * 100);
//                        if(progressoFormatado < 30){
//                            System.out.println("PROCESSO: " + Cores.VERMELHO + progressoFormatado + Cores.RESET + "%");
//                        }
//                        if(progressoFormatado > 30 && progressoFormatado < 50){
//                            System.out.println("PROCESSO: " + Cores.ROXO_BRILHANTE + progressoFormatado + Cores.RESET + "%");
//                        }
//                        if(progressoFormatado > 50 && progressoFormatado < 70){
//                            System.out.println("PROCESSO: " + Cores.AMARELO + progressoFormatado + Cores.RESET + "%");
//                        }
//                        if(progressoFormatado > 70 && progressoFormatado <= 100){
//                            System.out.println("PROCESSO: " + Cores.VERDE + progressoFormatado + Cores.RESET + "%");
//                        }
//                        System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
//                    }
//                }else if(maquina.getStatusMaquina() == StatusMaquina.DESLIGADO){
//                    System.out.println("MAQUINA " + maquina.getId() + " [CNC-CORTE]   | STATUS: [" + corStatus + "!!ERRO!!" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%");
//                    System.out.println("PROCESSO: 0%");
//                    System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
//                }else if(maquina.getStatusMaquina() == StatusMaquina.STANDBY){
//                    System.out.println("MAQUINA " + maquina.getId() + " [CNC-CORTE]   | STATUS: [" + corStatus + "!STANDBY!" + Cores.RESET + "]   | SAUDE: " + saudeMaquina + "%");
//                    System.out.println("PROCESSO: 0%");
//                    System.out.println(Cores.CINZA + "------------------------------------------------------------------------" + Cores.RESET);
//                }
//            }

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

