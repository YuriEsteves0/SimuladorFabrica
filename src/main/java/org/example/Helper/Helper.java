package org.example.Helper;

import org.example.Enum.*;
import org.example.Model.*;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Helper {
    public static void debug(String msg){
        System.out.println("-----------------------------");
        System.out.println(msg);
        System.out.println("-----------------------------");
    }

    public static void verifComando(String comando, Empresa empresa){
        String[] partesComando = comando.trim().split("\\s+");
        if(partesComando.length == 0){
            return;
        }

        String comandoPrincipal = partesComando[0].toUpperCase();

        // Primeiro, tratamos se o comando for vazio para evitar erros
        if (partesComando.length > 0) {

            if (partesComando.length == 1) {
                empresa.adicionarComando(partesComando[0].toUpperCase(), pegarHoraAtual());

            } else if (partesComando.length == 2) {
                empresa.adicionarComando(partesComando[0].toUpperCase() + " " + partesComando[1].toUpperCase(), pegarHoraAtual());

            } else if (partesComando.length == 3) {
                empresa.adicionarComando(partesComando[0].toUpperCase() + " " + partesComando[1].toUpperCase() + " " + partesComando[2].toUpperCase(), pegarHoraAtual());
            }
        }

        switch (comandoPrincipal){
            case "HELP" -> {
                limparConsoleFull();
                if(partesComando.length > 1){
                    String subcomando = partesComando[1].toUpperCase();
                    tratarSubcomando(partesComando[0], subcomando, empresa);
                }else{
                    String horaFormatada = pegarHoraAtual();
                    Log log = new Log(horaFormatada, "DIGITE HELP [COMANDO] PARA UMA AJUDA ESPECIFICA. \nCOMANDOS: TICK, HELP, SAIR");
                    empresa.adicionarLog(log);
                }
            }

            case "TICK"-> {
                limparConsoleFull();

                diminuirEstresseFuncionario(empresa);
                verifLeiLittle(empresa);
                executarMaquina(empresa);
                alocarProdutosMaquina(empresa);
                gerarPedidoNovo(empresa);

                empresa.setTotalTicks(empresa.getTotalTicks() + 1);


            }

            case "SAIR"->{
                System.exit(0);
            }

            case "HISTORICO" -> {
                limparConsoleFull();

                Log log = new Log(pegarHoraAtual(), "------------ COMANDOS ------------");
                empresa.adicionarLog(log);
                empresa.historicoComandos.forEach(comandoH -> {
                    Log log2 = new Log(comandoH.getHora(), comandoH.getAcao());
                    empresa.adicionarLog(log2);
                });
                Log log3 = new Log(pegarHoraAtual(), "------------------------");
                empresa.adicionarLog(log3);
            }

            case "FUNCIONARIO_INFO" -> {
                limparConsoleFull();
                if (partesComando.length > 1) {
                    String nomeFuncionario = partesComando[1].toUpperCase();
                    tratarSubcomando("FUNCIONARIO_INFO", nomeFuncionario, empresa);
                } else {
                    tratarSubcomando("FUNCIONARIO_INFO", "ALL", empresa);
                }
            }

            case "FUNCIONARIO_LEAVE" -> {
                limparConsoleFull();
                if(partesComando.length > 1){
                    String idMaquina = partesComando[1].toUpperCase();
                    tratarSubcomando("FUNCIONARIO_LEAVE", idMaquina, empresa);
                }else{
                    Log log = new Log(pegarHoraAtual(), "Indique o parâmetro para esse comando.");
                    empresa.adicionarLog(log);
                }
            }

            case "FUNCIONARIO_ENTER" -> {
                limparConsoleFull();
                if (partesComando.length > 2) {
                    String ids = partesComando[1] + "," + partesComando[2];
                    tratarSubcomando("FUNCIONARIO_ENTER", ids, empresa);
                } else {
                    empresa.adicionarLog(new Log(pegarHoraAtual(), "Erro: Use FUNCIONARIO_ENTER [ID_FUNC] [ID_MAQUINA]"));
                }
            }

            case "MAQUINA_START" -> {
                limparConsoleFull();
                if(partesComando.length > 1){
                    String numeroMaquina = partesComando[1];
                    tratarSubcomando("MAQUINA_START", numeroMaquina, empresa);
                }else{
                    Log log = new Log(pegarHoraAtual(), "Insira o numero da maquina para inicia-la.");
                    empresa.adicionarLog(log);
                }
            }

            case "MAQUINA_PAUSE" -> {
                limparConsoleFull();
                if(partesComando.length > 1){
                    String numeroMaquina = partesComando[1];
                    tratarSubcomando("MAQUINA_PAUSE", numeroMaquina, empresa);
                }else{
                    Log log = new Log(pegarHoraAtual(), "Insira o numero da maquina para pausa-la.");
                    empresa.adicionarLog(log);
                }
            }

            case "MAQUINA_FIX" -> {
                limparConsoleFull();
                if(partesComando.length > 1){
                    String numeroMaquina = partesComando[1];
                    tratarSubcomando("MAQUINA_FIX", numeroMaquina, empresa);
                }else{
                    Log log = new Log(pegarHoraAtual(), "Insira o numero da maquina para conserta-la.");
                    empresa.adicionarLog(log);
                }
            }

            case "MAQUINA_INFO" -> {
                limparConsoleFull();
                if(partesComando.length > 1){
                    String numeroMaquina = partesComando[1];
                    tratarSubcomando("MAQUINA_INFO", numeroMaquina, empresa);
                }else{
                    Log log = new Log(pegarHoraAtual(), "Insira o numero da maquina para ver informações da maquina.");
                    empresa.adicionarLog(log);
                }
            }

            case "INFO" -> {
                limparConsoleFull();
                if(partesComando.length > 1){
                    String subcomando = partesComando[1];
                    tratarSubcomando("INFO", subcomando, empresa);
                }
            }

            case "CONTRATAR" -> {
                float custoContratacao = 2000f;

                if(empresa.manusearDinheiro(false, custoContratacao)){
                    NomeFuncionario[] nomesDisp = NomeFuncionario.values();

                    int indiceAleatorio = (int) (Math.random() * nomesDisp.length);
                    NomeFuncionario nomeSorteado = nomesDisp[indiceAleatorio];

                    Funcionario funcionario = new Funcionario(nomeSorteado);
                    empresa.adicionarFuncionario(funcionario);

                    Log log = new Log(pegarHoraAtual(), "Funcionario " + funcionario.getNomeFuncionario() + " contratado");
                    empresa.adicionarLog(log);
                }else{
                    Log log = new Log(pegarHoraAtual(), "Saldo insuficiente para contratar!");
                    empresa.adicionarLog(log);
                }
            }

            case "MAQUINA_COMPRAR" -> {
                limparConsoleFull();
                if(partesComando.length > 1){
                    String subcomando = partesComando[1].toUpperCase();
                    tratarSubcomando("MAQUINA_COMPRAR", subcomando, empresa);
                }
            }

            default -> {
                limparConsoleFull();
                String hora = pegarHoraAtual();
                String mensagem = "COMANDO NÃO RECONHECIDO: " + comando;

                empresa.adicionarLog(new Log(hora, mensagem));

                System.out.println(Cores.VERMELHO + "[ERRO] " + Cores.RESET + mensagem);
            }
        }
    }

    private static void diminuirEstresseFuncionario(Empresa empresa){
        List<Funcionario> funcionariosTrabalhando = new ArrayList<>();
        List<Funcionario> ausentes = new ArrayList<>(empresa.getFuncionarios());

        empresa.maquinas.forEach(maquina -> {
            if(maquina.getFuncionario() != null){
                funcionariosTrabalhando.add(maquina.getFuncionario());
            }
        });

        ausentes.removeAll(funcionariosTrabalhando);

        ausentes.forEach(funcionario -> {
            funcionario.setEstresse(Math.max(0f, funcionario.getEstresse() - 0.06f));
        });

    }

    private static void verifLeiLittle(Empresa empresa){
        // Quantos produtos estão na fila para serem feitos
        int L = empresa.getProdutos().size();

        // Total de pedidos que ja foram feitos / total de ticks que ja se passaram
        float lambda = (float) empresa.getTotalPedidosGerados() / empresa.getTotalTicks();

        float W = 0;
        if(lambda > 0){
            W = L / lambda;
        }

        float limiteAceitavel = 10.0f;

        if(W > limiteAceitavel){
            Log log = new Log(pegarHoraAtual(), "ALERTA: Demora de processamento detectada! Espera estimada " + W + " ticks.");
            empresa.adicionarLog(log);
        }

    }

    private static void executarMaquina(Empresa empresa){
        for (Maquina maquina : empresa.maquinas){
            if(maquina.getProdutoAtual() != null){
                Produto produtoAtual = maquina.getProdutoAtual();
                Produto resultado = maquina.executar(50, produtoAtual);

                if(resultado == null && maquina.getProdutoAtual() == null){
                    empresa.adicionarLog(new Log(pegarHoraAtual(), "MAQUINA " + maquina.getId() + ": Produto descartado"));
                }

                if(produtoAtual.getEtapaAtual() == EtapasMaquinas.PRIMEIRA){
                    if(!maquina.isConsumiuRecursos()){
                        diminuirRecurso(50, empresa);
                        maquina.setConsumiuRecursos(!maquina.isConsumiuRecursos());
                    }
                }else if(produtoAtual.getEtapaAtual() == EtapasMaquinas.SEGUNDA){
                    if(!maquina.isConsumiuRecursos()){
                        diminuirRecurso(0, empresa);
                        maquina.setConsumiuRecursos(!maquina.isConsumiuRecursos());
                    }
                }else if(produtoAtual.getEtapaAtual() == EtapasMaquinas.TERCEIRA){
                    if(!maquina.isConsumiuRecursos()){
                        diminuirRecurso(0, empresa);
                        maquina.setConsumiuRecursos(!maquina.isConsumiuRecursos());
                    }
                }

                if(produtoAtual.getPorcentagemCompleto() >= 1f){
                    avancarEtapa(produtoAtual, maquina, empresa);
                    empresa.adicionarProdutoEmProcessamento(produtoAtual);
                }
            }
        }
    }

    private static void avancarEtapa(Produto produto, Maquina maquina, Empresa empresa) {
        produto.setPorcentagemCompleto(0f);
        maquina.setProdutoAtual(null);
        maquina.setConsumiuRecursos(false);

        if (produto.getEtapaAtual() == EtapasMaquinas.PRIMEIRA) {
            produto.setEtapaAtual(EtapasMaquinas.SEGUNDA);
            empresa.adicionarFilaLSR(produto);
        } else if (produto.getEtapaAtual() == EtapasMaquinas.SEGUNDA) {
            produto.setEtapaAtual(EtapasMaquinas.TERCEIRA);
            empresa.adicionarFilaQLT(produto);
        } else { // TERCEIRA ETAPA
            if(produto == null){
                // A MAQUINA JOGOU O PRODUTO FORA

                Log log = new Log(pegarHoraAtual(), "O produto estava danificado e foi descartado!");
                empresa.adicionarLog(log);
            }else{
                if(produto.isDanificado()){
                    // O PRODUTO ESTAVA QUEBRADO E MESMO ASSIM CONSEGUIU PASSAR PELA MAQUIAN

                    empresa.setDinheiro(empresa.getDinheiro() - 1000);
                    Log log = new Log(pegarHoraAtual(), "O produto estava danificado e foi vendido! -1000$");
                    empresa.adicionarLog(log);

                }else{
                    empresa.setDinheiro(empresa.getDinheiro() + 10000);
                    Log log = new Log(pegarHoraAtual(), "O produto foi vendido! +10000");
                    empresa.adicionarLog(log);
                }
            }
            empresa.getProdutos().remove(produto);
            empresa.setProdutosFeitos(empresa.getProdutosFeitos() + 1);
            empresa.adicionarLog(new Log(pegarHoraAtual(), "PRODUTO FINALIZADO: " + produto.getNome()));
        }
    }

    private static void alocarProdutosMaquina(Empresa empresa) {
        for (Maquina maquina : empresa.maquinas) {
            // Só entra se a maquina estiver operando e sem produto
            if (maquina.getStatusMaquina() == StatusMaquina.OPERANDO && maquina.getProdutoAtual() == null) {

                Produto produto = null;
                if (maquina.getTipoMaquina() == TipoMaquina.CNC) {
                    produto = empresa.getFilaCNC().poll();
                } else if (maquina.getTipoMaquina() == TipoMaquina.LSR) {
                    produto = empresa.getFilaLSR().poll();
                }else if(maquina.getTipoMaquina() == TipoMaquina.QLTY){
                    produto = empresa.getFilaQLTY().poll();
                }

                if (produto != null) {
                    maquina.setProdutoAtual(produto);
                }
            }
        }
    }

    public static void tratarSubcomando(String comando, String subComando, Empresa empresa){
        switch (comando){
            case "HELP" -> {
                Log log = new Log();
                String horaFormatada = pegarHoraAtual();
                log.setHora(horaFormatada);
                switch (subComando){
                    case "TICK" -> {
                        log.setMensagem("TICK: AVANÇA UM TURNO NA PRODUÇÃO DAS MAQUINAS");
                    }
                    case "HELP" -> {
                        log.setMensagem("HELP: EXIBE A LISTA DE COMANDOS OU AJUDA SOBRE UM COMANDO.");
                    }
                    case "SAIR" -> {
                        log.setMensagem("SAIR: FECHA O JOGO.");
                    }
                    case "FUNCIONARIO_INFO" -> {
                        log.setMensagem("FUNCIONARIO_INFO: EXIBE A LISTA DE TODOS OS FUNCIONARIOS");
                    }

                    case "FUNCIONARIO_LEAVE" -> {
                        log.setMensagem("FUNCIONARIO_LEAVE: RETIRA UM FUNCIONARIO DE UMA MAQUINA");
                    }

                    case "MAQUINA_START" -> {
                        log.setMensagem("MAQUINA_START: INICIA O FUNCIONAMENTO DA MAQUINA");
                    }

                    case "CONTRATAR" -> {
                        log.setMensagem("CONTRATAR: ADICIONA UM NOVO FUNCIONARIO ALEATORIO POR $2000.");
                    }

                    default -> {
                        System.out.println("Nao ha ajuda disponível para " + subComando);
                    }
                }
                empresa.adicionarLog(log);
            }

            case "FUNCIONARIO_INFO" -> {
                if (subComando.equalsIgnoreCase("ALL")) {
                    if (empresa.getFuncionarios().isEmpty()) {
                        Log log = new Log(pegarHoraAtual(), "Nenhum funcionario encontrado.");
                        empresa.adicionarLog(log);
                    } else {
                        empresa.getFuncionarios().forEach(funcionario -> {
                            String horaFormatada = pegarHoraAtual();
                            Log log = new Log(horaFormatada, "Id: " + funcionario.getIdFuncionario() + "    Nome: " + funcionario.getNomeFuncionario() + "    Estresse: " + funcionario.getEstresse() + "%");
                            empresa.adicionarLog(log);
                        });
                    }
                } else {
                    mostrarFuncionarioPorNome(subComando, empresa);
                }
            }

            case "FUNCIONARIO_LEAVE" -> {
                int idMaquina = Integer.parseInt(subComando);
                Maquina maquinaEncontrada = empresa.getMaquinas().stream().filter(maquina -> maquina.getId() == idMaquina)
                        .findFirst().orElse(null);
                if(maquinaEncontrada != null){
                    maquinaEncontrada.setFuncionario(null);
                    maquinaEncontrada.setStatusMaquina(StatusMaquina.STANDBY);
                }
            }

            case "FUNCIONARIO_ENTER" -> {
                try {
                    String[] ids = subComando.split(",");
                    int idFunc = Integer.parseInt(ids[0]);
                    int idMaq = Integer.parseInt(ids[1]);

                    Funcionario func = empresa.getFuncionarios().stream()
                            .filter(f -> f.getIdFuncionario() == idFunc)
                            .findFirst().orElse(null);

                    Maquina maq = empresa.getMaquinas().stream()
                            .filter(m -> m.getId() == idMaq)
                            .findFirst().orElse(null);

                    if (func != null && maq != null) {
                        if (maq.getFuncionario() != null) {
                            empresa.adicionarLog(new Log(pegarHoraAtual(), "A maquina " + idMaq + " ja possui um operador!"));
                        } else {
                            maq.setFuncionario(func);
                            if(maq.getStatusMaquina() == StatusMaquina.DESLIGADO){
                                maq.setStatusMaquina(StatusMaquina.STANDBY);
                            }else{
                                maq.setStatusMaquina(StatusMaquina.OPERANDO);
                            }
                            empresa.adicionarLog(new Log(pegarHoraAtual(), func.getNomeFuncionario() + " entrou na maquina " + idMaq));
                        }
                    } else {
                        empresa.adicionarLog(new Log(pegarHoraAtual(), "Funcionario ou Maquina não encontrados."));
                    }
                } catch (Exception e) {
                    empresa.adicionarLog(new Log(pegarHoraAtual(), "Erro ao processar comando: verifique os IDs."));
                }
            }

            case "MAQUINA_START" -> {
                int idMaquina = Integer.parseInt(subComando);
                Maquina maquinaEncontrada = empresa.getMaquinas().stream()
                        .filter(m -> m.getId() == idMaquina)
                        .findFirst()
                        .orElse(null);

                if(maquinaEncontrada != null){
                    if(maquinaEncontrada.getFuncionario() == null){
                        maquinaEncontrada.setStatusMaquina(StatusMaquina.STANDBY);
                    }else{
                        maquinaEncontrada.setStatusMaquina(StatusMaquina.OPERANDO);
                    }
                }
            }

            case "MAQUINA_PAUSE" -> {
                int idMaquina = Integer.parseInt(subComando);
                Maquina maquinaEncontrada = empresa.getMaquinas().stream().filter(maquina -> maquina.getId() == idMaquina)
                        .findFirst().orElse(null);
                if(maquinaEncontrada != null){
                    if(maquinaEncontrada.getFuncionario() == null){
                        maquinaEncontrada.setStatusMaquina(StatusMaquina.DESLIGADO);
                    }else{
                        maquinaEncontrada.setStatusMaquina(StatusMaquina.STANDBY);
                    }
                }
            }

            case "MAQUINA_FIX" -> {
                int idMaquina = Integer.parseInt(subComando);
                Maquina maquinaEncontrada = empresa.getMaquinas().stream().filter(maquina -> maquina.getId() == idMaquina)
                        .findFirst().orElse(null);
                if(maquinaEncontrada != null){
                    // Tenta tirar o dinheiro primeiro
                    if (empresa.manusearDinheiro(false, 5000f)) {
                        maquinaEncontrada.setSaudeMaquina(maquinaEncontrada.getSaudeMaquina() + 0.2f);
                        if(maquinaEncontrada.getSaudeMaquina() > 1f) maquinaEncontrada.setSaudeMaquina(1f);
                        empresa.adicionarLog(new Log(pegarHoraAtual(), "MAQUINA " + idMaquina + " CONSERTADA. -$5000"));
                    } else {
                        empresa.adicionarLog(new Log(pegarHoraAtual(), "SALDO INSUFICIENTE PARA CONSERTO!"));
                    }
                }
            }

            case "MAQUINA_INFO" -> {
                int idMaquina = Integer.parseInt(subComando);
                Maquina maquinaEncontrada = empresa.getMaquinas().stream().filter(maquina -> maquina.getId() == idMaquina)
                        .findFirst().orElse(null);

                debug(maquinaEncontrada.toString());
            }

            case "MAQUINA_COMPRAR" -> {
                float precoMaquina = 2000f;
                String tipo = subComando.toUpperCase();

                if(tipo == null || tipo.isEmpty() || tipo.isBlank()){
                    empresa.adicionarLog(new Log(pegarHoraAtual(), "PREENCHA COM O TIPO DE MAQUINA DESEJADA"));
                }

                if(empresa.manusearDinheiro(false, precoMaquina)){
                    Maquina novaMaquina;

                    switch (tipo){
                        case "CNC" -> novaMaquina = new CNC();
                        case "LSR" -> novaMaquina = new LSR();
                        case "QLT" -> novaMaquina = new QLT();
                        default -> {
                            empresa.adicionarLog(new Log(pegarHoraAtual(), "TIPO DE MAQUINA INVALIDO: " + tipo));
                            empresa.manusearDinheiro(true, precoMaquina);
                            return;
                        }
                    }

                    empresa.adicionarMaquina(novaMaquina);
                    empresa.adicionarLog(new Log(pegarHoraAtual(), "SUCESSO: " + tipo + " INSTALADA (ID: " + novaMaquina.getId() + ")"));
                }else{
                    empresa.adicionarLog(new Log(pegarHoraAtual(), "DINHEIRO INSUFICIENTE: $2000 NECESSARIOS."));
                }
            }

            case "INFO" -> {
                String busca = subComando.toUpperCase();
                String hora = pegarHoraAtual();
                boolean encontrado = false;

                // 1. Tenta buscar por Maquina (usando ID)
                try {
                    int idBusca = Integer.parseInt(busca);
                    for (Maquina m : empresa.getMaquinas()) {
                        if (m.getId() == idBusca) {
                            empresa.adicionarLog(new Log(hora, m.toString()));
                            encontrado = true;
                            break;
                        }
                    }
                } catch (NumberFormatException e) {
                    // Se não for número, ignora e tenta buscar por funcionario
                }

                // 2. Se não achou maquina, tenta buscar por Funcionario (usando Nome)
                if (!encontrado) {
                    for (Funcionario f : empresa.getFuncionarios()) {
                        if (f.getNomeFuncionario().name().equalsIgnoreCase(busca)) {
                            empresa.adicionarLog(new Log(hora, f.toString()));
                            encontrado = true;
                            break;
                        }
                    }
                }

                if (!encontrado) {
                    empresa.adicionarLog(new Log(hora, "Alvo '" + busca + "' não encontrado para INFO."));
                }
            }

            default -> {
                limparConsoleFull();
                String hora = pegarHoraAtual();
                String mensagem = "COMANDO NÃO RECONHECIDO: " + comando;

                empresa.adicionarLog(new Log(hora, mensagem));

                System.out.println(Cores.VERMELHO + "[ERRO] " + Cores.RESET + mensagem);
            }
        }
    }

    public static String pegarHoraAtual(){
        LocalTime agora = LocalTime.now();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("HH:mm");
        String horaFormatada = agora.format(formatador);

        return horaFormatada;
    }

    private static void mostrarFuncionarioPorNome(String nome, Empresa empresa) {
        for (Funcionario f : empresa.getFuncionarios()) {
            if (String.valueOf(f.getNomeFuncionario()).equalsIgnoreCase(nome)) {
                Log log = new Log(pegarHoraAtual(), "Nome: " + f.getNomeFuncionario() + "    Estresse: " + f.getEstresse());
                empresa.adicionarLog(log);
                return;
            }
        }
        Log log = new Log(pegarHoraAtual(), "Funcionario " + nome + " não foi encontrado");
        empresa.adicionarLog(log);
    }


    public static void gerarPedidoNovo(Empresa empresa) {
        double chance = 0.5; // 50% de chance
        if (Math.random() < chance) {
            int novosPedidos = (int) (Math.random() * 3);

            int i = 0;
            while(i < novosPedidos){
                if(empresa.getProdutos().size() >= empresa.getTamanhoEsteira()){
                    empresa.adicionarLog(new Log(pegarHoraAtual(), "ALERTA: Pedido caiu da esteira (Lotada!)"));
                    break;
                }

                NomesProdutos[] nomesDisponiveis = NomesProdutos.values();

                int indiceAleatorio = (int) (Math.random() * nomesDisponiveis.length);

                String nomeSorteado = nomesDisponiveis[indiceAleatorio].name();

                Produto produto = new Produto(nomeSorteado, 0.0f, EtapasMaquinas.PRIMEIRA);

                empresa.adicionarProdutos(produto);

                empresa.adicionarFilaCNC(produto);

                empresa.setTotalPedidosGerados(empresa.getTotalPedidosGerados() + 1);

                i++;

            }
        }
    }

    public static void diminuirRecurso(int insumoUsado, Empresa empresa){
        int qtdRecursos = empresa.getRecursos().size();
        if (qtdRecursos == 0) return;

        int valorPorRecurso = insumoUsado / qtdRecursos;
        int resto = insumoUsado % qtdRecursos;

        for (Recurso recurso : empresa.getRecursos()){
            int aSubtrair = valorPorRecurso;

            if (resto > 0) {
                aSubtrair++;
                resto--;
            }

            recurso.setQuantidade(recurso.getQuantidade() - aSubtrair);
        }
    }



    public static void limparConsoleFull(){
        limparConsolePrintln();
        limparConsoleANSI();
        limparConsole();
    }

    public static void limparConsolePrintln(){
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
    }
    public static void limparConsole() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                // Comando para Linux ou Mac
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
        }
    }

    public static void limparConsoleANSI() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

}
