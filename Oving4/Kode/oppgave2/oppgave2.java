package oppgave2;
import oppgave2.classes.Spiller;

public class oppgave2 {
  public static void main(String[] args) {
    Spiller playerA = new Spiller(1, "A", 0);
    Spiller playerB = new Spiller(2, "B", 0);

    boolean runningState = true;
    int antallRunder = 1;
    System.out.println("__Start__");
    do {
      System.out.println("\n|Runde|: " + antallRunder);
      System.out.println("|Score|: A: " + playerA.getSumPoeng() + " | B: " + playerB.getSumPoeng());
      
      double kastA = playerA.kastTerning();
      if (playerA.getSumPoeng() > 100) {playerA.taFraPoeng(kastA);}
      else {playerA.leggTilPoeng(kastA);}
      
      double kastB = playerB.kastTerning();
      if (playerB.getSumPoeng() > 100) {playerB.taFraPoeng(kastB);}
      else {playerB.leggTilPoeng(kastB);}
      
      System.out.println("|Kast| A kastet " + kastA + " | B kastet " + kastB);
      System.out.println("|Sum|: A: " + playerA.getSumPoeng() + " | B: " + playerB.getSumPoeng());
      
      if (playerA.erFerdig(playerA.getSumPoeng())) {
        System.out.println("\n__Slutt__");
        System.out.println("|Runde|: " + antallRunder);
        System.out.println("|Score|: A: " + playerA.getSumPoeng() + " | B: " + playerB.getSumPoeng());
        System.out.println("|Vinner|: Spiller " + playerA.getNavn() + "!");
        runningState = false;
      }
      if (playerB.erFerdig(playerB.getSumPoeng())) {
        System.out.println("\n__Slutt__");
        System.out.println("|Runde|: " + antallRunder);
        System.out.println("|Score|: A: " + playerA.getSumPoeng() + " | B: " + playerB.getSumPoeng());
        System.out.println("|Vinner|: Spiller " + playerB.getNavn() + "!");
        runningState = false;
      }
      antallRunder++;
    }
    while (runningState == true);
  }
}
