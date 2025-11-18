import java.util.Scanner;

import classes.*;

class oppgave3 {
  public static void main(String[] args) {
    Matrise matrise1 = new Matrise(new int[][] {{1, 2},
                                                {4, 5}});
    Matrise matrise2 = new Matrise(new int[][] {{10, 20},
                                                {40, 50}});
    Scanner scanner = new Scanner(System.in);
    while (true) {
      System.out.println("\n");
      System.out.println("Matrise 1");
      matrise1.printMatrise(matrise1.getMatrise());
      System.out.println("Matrise 2");
      matrise2.printMatrise(matrise2.getMatrise());
      System.out.println("1: Addere matrisene");
      System.out.println("2: Multiplisere matrisene");
      System.out.println("3: Transponer Matrise 1");
      System.out.println("4: Transponer Matrise 2");
      System.out.println("5: Avslutt");
      System.out.println("Skriv inn tall:");
      int userTekst = scanner.nextInt();
      if (userTekst == 1) {matrise1.addereMatriser(matrise2.getMatrise());}
      else if (userTekst == 2) {matrise1.multiplisereMatriser(matrise2.getMatrise());}
      else if (userTekst == 3) {matrise1.transponerMatrise();}
      else if (userTekst == 4) {matrise2.transponerMatrise();}
      else {
        scanner.close();
        break;
      }
    }
  }
}
