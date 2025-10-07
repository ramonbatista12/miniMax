package jogo;

import java.util.ArrayList;

public class Tabuleiro {
    private int[][] tabuleiro = new int[3][3];

    public Tabuleiro(int[][] tabuleiro){
        this.tabuleiro =tabuleiro;
    }
    public Tabuleiro(){}
    public int jogar(int jogada, Par<Integer,Integer> par, boolean engine){
        if(checarPosicao(par)){
        tabuleiro[par.primeiro][par.segundo]=jogada;
        return engine? 1:-1;}
        return 0;
    }
    public void printTabuleiro(){
        for (int i =0;i<tabuleiro.length;i++){
            for (int i2 =0;i2<tabuleiro[i].length;i2++){
                if(tabuleiro[i][i2]==0)System.out.print("-");
                else if(tabuleiro[i][i2]==1)System.out.print("X");
                else if(tabuleiro[i][i2]==2)System.out.print("0");
                if(i2==(tabuleiro[i].length-1) &&i!=(tabuleiro.length-1)){
                    System.out.println("");
                    System.out.println("_________");
                }
                if(i2==0)System.out.print(" | ");
                if(i2==1)System.out.print(" | ");
            }
        }
        System.out.println();
    }
    private Boolean checarPosicao(Par<Integer,Integer>par){
        if(tabuleiro[par.primeiro][par.segundo]==0) return true;
        else  return  false;
    }

    public Par<Integer,Integer>[] posicoesDisponiveis(){
        var lista = new ArrayList<Par<Integer,Integer>>();
        for (int i=0;i<tabuleiro.length;i++){
            for(int i2=0;i2<tabuleiro[i].length;i2++){
                if(tabuleiro[i][i2]==0) lista.add(new Par<Integer,Integer>(i,i2));
            }
        }
        System.out.println("posibilidades "+lista);
        var arr=lista.toArray(new Par[0]);

        return arr;
    }
    public Par<Integer,Integer>[] posicoesDisponiveis(int[][] clone){
        var lista = new ArrayList<Par<Integer,Integer>>();
        for (int i=0;i<clone.length;i++){
            for(int i2=0;i2<clone[i].length;i++){
                lista.add(new Par<Integer,Integer>(i,i2));
            }
        }

        var arr=lista.toArray(new Par[0]);

        return arr;
    }

    public int[][] getTabuleiro() {
        return tabuleiro;
    }

    public int[][] cloneTabuleiro(){
        var tabuleiroClone = new int[tabuleiro.length][tabuleiro.length];
        for(int i=0;i<tabuleiro.length;i++)
            for(int i2 =0;i2<tabuleiro[i].length;i2++)tabuleiroClone[i][i2]=tabuleiro[i][i2];
        return tabuleiroClone;
    }

    public boolean finalEngine(int jogada){

        if(tabuleiro[0][1]==jogada&&tabuleiro[0][0]==jogada&&tabuleiro[0][2]==jogada) return  true;
        if(tabuleiro[1][0]==jogada&&tabuleiro[1][1]==jogada&&tabuleiro[1][2]==jogada) return true;
        if(tabuleiro[2][1]==jogada&&tabuleiro[2][0]==jogada&&tabuleiro[2][2]==jogada) return true;
        if(tabuleiro[0][0]==jogada&&tabuleiro[1][1]==jogada&&tabuleiro[2][2]==jogada) return true;
        if(tabuleiro[0][2]==jogada&&tabuleiro[1][1]==jogada&&tabuleiro[2][0]==jogada) return true;
        if(tabuleiro[0][0]==jogada&&tabuleiro[1][0]==jogada&&tabuleiro[2][0]==jogada) return true;
        if(tabuleiro[0][1]==jogada&&tabuleiro[1][1]==jogada&&tabuleiro[2][1]==jogada) return true;
        if(tabuleiro[0][2]==jogada&&tabuleiro[1][2]==jogada&&tabuleiro[2][2]==jogada) return true;
        return  false;
    }
}

