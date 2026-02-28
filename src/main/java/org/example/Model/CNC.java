package org.example.Model;

import org.example.Enum.EtapasMaquinas;
import org.example.Enum.StatusMaquina;
import org.example.Enum.TipoMaquina;
import org.example.Helper.Helper;

public class CNC extends Maquina {
    // TODO("FALTA FAZER O SISTEMA DE OVERCLOCK")

    // AQUI E PRO COMEÇO DO JOGO
    public CNC(Funcionario funcionario) {
        super(++contadorID, TipoMaquina.CNC, funcionario, 5, StatusMaquina.OPERANDO, false, null);
    }

    // AQUI E PRA QUANDO FOR COMPRADO MAIS MAQUINAS
    public CNC() {
        super(++contadorID, TipoMaquina.CNC, null, 5, StatusMaquina.STANDBY, false, null);
    }

    @Override
    public Produto executar(int insumo, Produto produto) {
        if(produto.getEtapaAtual() == EtapasMaquinas.PRIMEIRA){
            if (this.statusMaquina != StatusMaquina.OPERANDO) {
                return null;
            }

            this.setProdutoAtual(produto);

            // Se o estresse passou do limite, a máquina para e o funcionário sai.
            if (this.funcionario.getEstresse() >= 0.8f) {
                this.statusMaquina = StatusMaquina.DESLIGADO;
                this.funcionario = null;
                return null;
            }

            int resultado = verificarDesgaste(insumo);
            this.saudeMaquina -= 0.010f;

            if (resultado == 0) {
                // Falha no lote
                this.setProdutoAtual(null);

                this.funcionario.setEstresse(this.funcionario.getEstresse() + 0.05f);
                return null;
            } else {
                // Sucesso no lote
                float incremento = (this.tempoProcessamento > 0) ? 1.0f / (float) this.tempoProcessamento : 1.0f;
                produto.setPorcentagemCompleto(Math.min(produto.getPorcentagemCompleto() + incremento, 1.0f));

                this.funcionario.setEstresse(this.funcionario.getEstresse() + 0.05f);
            }

            if (this.funcionario.getEstresse() >= 0.5f) {
            }

            if (this.saudeMaquina < 0) this.saudeMaquina = 0;
            return produto;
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


    @Override
    public String toString() {
        return "CNC{" +
                "id=" + id +
                ", tipoMaquina=" + tipoMaquina +
                ", funcionario=" + funcionario +
                ", produtoAtual=" + produtoAtual +
                ", tempoProcessamento=" + tempoProcessamento +
                ", saudeMaquina=" + saudeMaquina +
                ", statusMaquina=" + statusMaquina +
                '}';
    }
}