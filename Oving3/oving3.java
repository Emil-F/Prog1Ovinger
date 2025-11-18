import java.util.Scanner;

class Oppgave1 {

  static void skrivUtMuliplikasjonsTabell(int gange) {
    for(int i = 1; i <= 10; i++) {
      System.out.println(gange + " x " + i + " = " + gange * i);
    }
  }
  public static void main(String[] args) {
      boolean running = true;
      do {
        Scanner userInput = new Scanner(System.in);  // Create a Scanner object
        System.out.println("Skriv inn tall: ");
    
        try {
          int userGange = userInput.nextInt();  // Read user input
          if (userGange == 0) {running = false;}
          skrivUtMuliplikasjonsTabell(userGange);
        }
        catch(Exception error) {
          System.out.println("Må være et heltall!");
        }
      } 
      while (running == true);
  }
}


class Oppgave2 {
  private static boolean erPrimTall(int tall) {
    if (tall <= 1) {return false;}
    if (tall == 2) {return true;}
    if (tall % 2 == 0) {return false;}
    
    for(int i = 3; i <= Math.sqrt(tall); i += 2) {
      if (tall % i == 0) {return false;}
    }
    return true;
  }
  public static void main(String[] args) {
      boolean running = true;
      do {
        Scanner userInput = new Scanner(System.in);  // Create a Scanner object
        System.out.println("Skriv inn tall: ");
    
        try {
          int userTall = userInput.nextInt();  // Read user input
          if (userTall == 0) {running = false;}
          if (erPrimTall(userTall) == true) {System.out.println("Primtall!");}
          else {System.out.println("ikke primtall...");};
        }
        catch(Exception error) {
          System.out.println("Må være et heltall!");
        }
      } 
      while (running == true);
  }
}