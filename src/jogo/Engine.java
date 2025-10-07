package jogo;


import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

public class Engine {
 int adiversario=0;
 int engine=0 ;
 public  Engine(int adiversario,int engine){
     this.engine=engine;
     this.adiversario=adiversario;
 }

 public void miniMax(Tabuleiro ponteiroParaTabuleiro){
     try {


     System.out.println("simulando jogadas");
     var listaPosibilidades=ponteiroParaTabuleiro.posicoesDisponiveis();
     Par<Integer,Par<Integer,Integer>>[]  arrayValores = new Par[listaPosibilidades.length];
     for (int i =0 ;i<listaPosibilidades.length;i++){
       var resposta= miniMax(ponteiroParaTabuleiro.cloneTabuleiro(),listaPosibilidades[i],true,0);
        arrayValores[i]=new Par(resposta,listaPosibilidades[i]);
     }
         for (int i=0;i<arrayValores.length;i++ ) {
          System.out.println("valor das jogadas "+arrayValores[i]);
         }
     var melhorJogada=  Arrays.stream(arrayValores).filter(Objects::nonNull).max((a,b)->Integer.compare(a.primeiro,b.primeiro));
     ponteiroParaTabuleiro.jogar(engine,melhorJogada.get().segundo,true);

 } catch (Exception e) {
       e.printStackTrace();
     }
 }
/**
 *
 * */
public int miniMax(int[][]tabuleiro, Par<Integer,Integer>jogada, boolean vezDaEngine,int interacao) throws InterruptedException {
    System.out.println("interacao "+interacao+" simulando jogada do :"+(vezDaEngine? "engine":"adiversario"));

       var tab =new  Tabuleiro(tabuleiro);
       tab.printTabuleiro();
       var jg =vezDaEngine? engine: adiversario;
        tab.jogar(jg,jogada,vezDaEngine);

       System.out.println("joda atual");
       tab.printTabuleiro();
       var r = checarFinal(tab.getTabuleiro(),vezDaEngine);
       if(r.primeiro) return r.segundo;

       var listaDeJogadas = tab.posicoesDisponiveis();
       var arraiDeValores =new Integer[listaDeJogadas.length];
       for(int i =0 ;i<listaDeJogadas.length;i++){
         var valor=  miniMax(tab.cloneTabuleiro(),listaDeJogadas[i],!vezDaEngine,interacao+1);
         arraiDeValores[i]=valor;
       }
     var maior =vezDaEngine? Arrays.stream(arraiDeValores).filter(Objects::nonNull).max((a,b)->Integer.compare(a,b))
                           :Arrays.stream(arraiDeValores).filter(Objects::nonNull).min((a,b)->Integer.compare(a,b));

       return  maior.get();
}



private Par<Boolean,Integer> checarFinal(int[][] tabuleiro, boolean enginej){

     if(checarFimTabuleiro(tabuleiro)) return new Par(true,0);
    int j =enginej? engine : adiversario;
    if(tabuleiro[0][1]==j&&tabuleiro[0][0]==j&&tabuleiro[0][2]==j) return new Par<Boolean,Integer>(true, pontuarVitoria(enginej));
    if(tabuleiro[1][0]==j&&tabuleiro[1][1]==j&&tabuleiro[1][2]==j) return new Par<Boolean,Integer>(true, pontuarVitoria(enginej));
    if(tabuleiro[2][1]==j&&tabuleiro[2][0]==j&&tabuleiro[2][2]==j) return new Par<Boolean,Integer>(true, pontuarVitoria(enginej));
    if(tabuleiro[0][0]==j&&tabuleiro[1][1]==j&&tabuleiro[2][2]==j) return new Par<Boolean,Integer>(true, pontuarVitoria(enginej));
    if(tabuleiro[0][2]==j&&tabuleiro[1][1]==j&&tabuleiro[2][0]==j) return new Par<Boolean,Integer>(true, pontuarVitoria(enginej));
    if(tabuleiro[0][0]==j&&tabuleiro[1][0]==j&&tabuleiro[2][0]==j) return new Par<Boolean,Integer>(true, pontuarVitoria(enginej));
    if(tabuleiro[0][1]==j&&tabuleiro[1][1]==j&&tabuleiro[2][1]==j) return new Par<Boolean,Integer>(true, pontuarVitoria(enginej));
    if(tabuleiro[0][2]==j&&tabuleiro[1][2]==j&&tabuleiro[2][2]==j) return new Par<Boolean,Integer>(true, pontuarVitoria(enginej));



    return new Par(false,0);
}

private boolean checarFimTabuleiro(int[][] tabuleiro){
    if((tabuleiro[0][1]!=0&&tabuleiro[0][0]!=0&&tabuleiro[0][2]!=0) &&
       (tabuleiro[1][0]!=0&&tabuleiro[1][1]!=0&&tabuleiro[1][2]!=0) &&
       (tabuleiro[2][1]!=0&&tabuleiro[2][0]!=0&&tabuleiro[2][2]!=0)) return true;
     return  false;
}

private int pontuarVitoria(boolean engine){
     return  engine ? 10 : -10;
}
}
