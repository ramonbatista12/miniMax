import jogo.Engine;
import jogo.Par;
import jogo.Tabuleiro;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Tabuleiro t = new Tabuleiro();
        t.printTabuleiro();
        var engine =new Engine(1,2);
        boolean continuar =true;
        while (continuar){
            System.out.println("voce que jogar ? s para sim n para nao");
            var s = new Scanner(System.in);
            String s1 =s.nextLine();
            if(s1.equals("s")){continuar=true;}
            else continuar =false;
            do{



              engine.miniMax(t);
                System.out.println("jogada da engine");
                t.printTabuleiro();


               if(t.finalEngine(1)){
                   System.out.println("voce ganhol parabems ");
                   break;
               }
                if(t.finalEngine(2)){
                    System.out.println("voce perdeu louzer !!!!!!! ");
                    break;
                }
                System.out.println("digite as posicoes da jogada o tabuleiro comesa e 0 a 2 colunas e 0 a 2 linhas");
                String j1 =new  Scanner(System.in).nextLine();
                String j2 =new  Scanner(System.in).nextLine();
                t.jogar(1,new Par<>(Integer.parseInt(j1),Integer.parseInt(j2)),false);
                if(t.finalEngine(1)){
                    System.out.println("voce ganhol parabems ");
                    break;
                }
                if(t.finalEngine(2)){
                    System.out.println("voce perdeu louzer !!!!!!! ");
                    break;
                }

            }while (t.posicoesDisponiveis().length!=0);

        }

    }
}