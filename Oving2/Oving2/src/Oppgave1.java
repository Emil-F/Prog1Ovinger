package Oving2.src;

/*
 * Øving 2 Kontrollstrukturen valg
Oppgave 1
Et år er skuddår dersom det er delelig med 4. Unntaket er hundreårene, de må være delelig
med 400.
Tegn aktivitetsdiagram som viser algoritmen for å finne ut om et år er skuddår. Årstallet skal
leses inn fra brukeren. Sett opp testdata. Lag og prøv ut programmet.
*/

import java.util.Scanner;

public class Oppgave1 {
  static void erSkuddaar(int aar) {
      if (aar % 100 == 0 && aar % 400 == 0) {System.out.println(aar + " er et skuddår");}
      else if (aar % 100 != 0 && aar % 4 == 0) {System.out.println(aar + " er et skuddår");}
      else {System.out.println(aar + " er ikke et skuddår");}
    }

  public static void main(String[] args) {
    int[] aardata = {1900, 100, 300, 400, 505, 1800, 1700, 2025, 2024, 2023, 2003, 2001, 2000, 1963, 1967, 1964, 1600, 2400};
    for (int i : aardata) {
      erSkuddaar(i);
    }
  
    int loop = 1;
    System.out.println("Skriv 0 for å stoppe programmet.");
    while (loop == 1) {
      Scanner userInput = new Scanner(System.in);  // Create a Scanner object
      System.out.println("Skriv årstall: ");
  
      int userAar = userInput.nextInt();  // Read user input
      
      if (userAar == 0) {break;}
      else {erSkuddaar(userAar);}
    }
  }
}
