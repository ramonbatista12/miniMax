package jogo;

public class  Par<F,S>{
  F primeiro ;
  S segundo;
  public   Par(F primeiro,S segundo){
      this.primeiro =primeiro;
      this.segundo =segundo;
    }
   public F primeiro () {
      return primeiro;
   }
  public S segundo(){
      return segundo;
  }
  public void primeiro(F p){
      primeiro=p;
  }

  public void segundo(S s){
      segundo=s;
  }
  @Override
 public String toString(){
     return "primeiro :"+primeiro+" segundo :"+segundo;
  }

}



