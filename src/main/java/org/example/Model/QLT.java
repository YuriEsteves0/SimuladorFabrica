//package org.example.Model;
//
//import org.example.Helper.Helper;
//
//import java.util.Random;
//
//public class QLT extends Maquina{
//    // TODO("ISSO AQUI AINDA VAI DAR UM ERRO NO FUTURO POR CAUSA DO 0.5F")
//    public Produto executar(Produto produto){
////        if(produto.getPorcentagemCompleto() == 0.5f){
////            // SAUDAVEL
////            if(saudeMaquina <= 0.5f){ // MENOR QUE 50%
////
////            }
////
////            this.lote = 0f;
////            this.saudeMaquina -= 0.1f;
////
////            if(this.saudeMaquina < 0) this.saudeMaquina = 0;
////        }
////
////        if(produto.getPorcentagemCompleto() == 0.4f){
////            // NÃO SAUDAVEL
////
////        }
//
//        if(this.saudeMaquina <= 0.5f){ //50%
//            if(produto.getPorcentagemCompleto() == 0.4f){ // NÃO SAUDAVEL
//                Random random = new Random();
//                int aleatorio = random.nextInt(10);
//
//                if(aleatorio <= 4){ // 50% de chance e passou
//                    float porcentagemCompleto = produto.getPorcentagemCompleto();
//                    produto.setPorcentagemCompleto(porcentagemCompleto += 0.5f);
//                }else{
//                    // 50% de chance de ser jogado fora
//                    Helper.debug("Produto " + produto.getNome() + " foi jogado fora");
//                    return null;
//                }
//
//                return produto;
//
//            }
//        }else{
//
//        }
//
//    }
//}
