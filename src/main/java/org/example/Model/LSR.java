package org.example.Model;

import org.example.Enum.EtapasMaquinas;
import org.example.Enum.StatusMaquina;
import org.example.Enum.TipoMaquina;

public class LSR extends Maquina{

    // AQUI E PRO COMEÇO DO JOGO
    public LSR(Funcionario funcionario) {
        super(++contadorID, TipoMaquina.LSR, funcionario, 8, StatusMaquina.OPERANDO, false, null);
    }

    // AQUI E PRA QUANDO FOR COMPRADO MAIS MAQUINAS
    public LSR() {
        super(++contadorID, TipoMaquina.LSR, null, 8, StatusMaquina.STANDBY, false, null);
    }

    @Override
    public Produto executar(int insumo, Produto produto) {

        if(produto.getEtapaAtual() == EtapasMaquinas.SEGUNDA){
            System.out.println("SEGUNDA ETAPA");
            if (this.statusMaquina != StatusMaquina.OPERANDO) {
                return null;
            }

            this.setProdutoAtual(produto);

            //Funcionario estressado
            if (this.funcionario.getEstresse() >= 0.8f) {
                double chanceDeFalha = Math.pow((1.0 - saudeMaquina), 2);
                this.funcionario = null;
                produto.setDanificado(true);
                return null;
            }

            int resultado = verificarDesgaste(insumo);
            this.saudeMaquina -= 0.025f;

            if(resultado == 0){
                // Falha no lote
                this.setProdutoAtual(null);

                this.funcionario.setEstresse(this.funcionario.getEstresse() + 0.05f);
                return null;
            }else {
                // Sucesso no lote
                float incremento = (this.tempoProcessamento > 0) ? 1.0f / (float) this.tempoProcessamento : 1.0f;
                produto.setPorcentagemCompleto(Math.min(produto.getPorcentagemCompleto() + incremento, 1.0f));

                this.funcionario.setEstresse(this.funcionario.getEstresse() + 0.05f);
            }
        }

        return produto;
    }

    public int verificarDesgaste(int insumo) {
        if (this.saudeMaquina > 0.7f) {
            return (Math.random() < 0.02) ? 0 : insumo;
        }

        double chanceDeFalha = Math.pow((1.0 - saudeMaquina), 2);

        if (Math.random() < chanceDeFalha) {
            return 0;
        }

        return insumo;
    }
}
