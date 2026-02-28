package org.example.Model;

import org.example.Enum.EtapasMaquinas;
import org.example.Enum.StatusMaquina;
import org.example.Enum.TipoMaquina;
import org.example.Helper.Helper;

import java.util.Random;

public class QLT extends Maquina{

    // AQUI E PRO COMECO DO JOGO
    public QLT(Funcionario funcionario) {
        super(++contadorID, TipoMaquina.QLTY, funcionario, 2, StatusMaquina.OPERANDO, false, null);
    }

    // AQUI E PRA QUANDO FOR COMPRADO MAIS MAQUINAS
    public QLT() {
        super(++contadorID, TipoMaquina.QLTY, null, 2, StatusMaquina.OPERANDO, false, null);
    }

    @Override
    public Produto executar(int insumo, Produto produto) {
        if(produto.getEtapaAtual() == EtapasMaquinas.TERCEIRA){
            if (this.statusMaquina != StatusMaquina.OPERANDO) {
                return null;
            }

            this.setProdutoAtual(produto);

            //Funcionario estressado
            if (this.funcionario.getEstresse() >= 0.8f) {
                this.statusMaquina = StatusMaquina.DESLIGADO;
                this.funcionario = null;
                return null;
            }

            int resultado = verificarDesgaste(insumo);
            this.saudeMaquina -= 0.010f;

            if(resultado == 0){
                // Falha no lote == chance de vender o produto ruim ou jogar ele fora
                this.setProdutoAtual(null);

                int chance = (int) ((Math.random() * 10) + 1);

                if(produto.isDanificado()){
                    if(chance >=5){
                        // jogou o produto fora

                        return null;
                    }
                }

                this.funcionario.setEstresse(this.funcionario.getEstresse() + 0.05f);
                return produto;
            }else {
                // Sucesso no lote == jogar o produto ruim fora ou vender ele

                if(produto.isDanificado()){
                    //jogou o produto fora
                    return null;
                }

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
