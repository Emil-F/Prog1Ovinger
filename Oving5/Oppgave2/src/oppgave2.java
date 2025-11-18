package Oppgave2.src;
import java.util.Scanner;

import Oppgave2.classes.MinRandom;

class oppgave2 {
  public static int[] endreGrense(Scanner userInput) {
    System.out.println("\nNedre grense: ");
    int nedre = userInput.nextInt();
    System.out.println("Ovre grense: ");
    int ovre = userInput.nextInt();
    int[] grenser = {nedre, ovre};
    return grenser;
  }
  public static void main(String[] args) {
    MinRandom minRand = new MinRandom();
    Scanner userInput = new Scanner(System.in);
    
    int[] originalGrense = endreGrense(userInput);
    int nedre = originalGrense[0];
    int ovre = originalGrense[1];
    boolean running = true;
    while (running) {
      System.out.println("\nRange: [" + nedre + ", " + ovre + "]");
      System.out.println("1: Random heltall");
      System.out.println("2: Random desimaltall");
      System.out.println("3: Endre grenser");
      System.out.println("4: Slutt");
      int readUserInput = userInput.nextInt();

      System.out.println("\nRange: [" + nedre + ", " + ovre + "]");
      if (readUserInput == 1) {System.out.println("Random heltall = " + minRand.nesteHeltall(nedre, ovre));}
      else if (readUserInput == 2) {System.out.println("Random desimaltall = " + minRand.nesteDesimaltall(nedre, ovre));}
      else if (readUserInput == 3) {
        int[] nyGrense = endreGrense(userInput);
        nedre = nyGrense[0];
        ovre = nyGrense[1];
      }
      else {break;}
    }
  }  
}
