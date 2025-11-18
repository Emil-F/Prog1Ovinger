/*
 * Øving 2 Kontrollstrukturen valg
Oppgave 1
Et år er skuddår dersom det er delelig med 4. Unntaket er hundreårene, de må være delelig
med 400.
Tegn aktivitetsdiagram som viser algoritmen for å finne ut om et år er skuddår. Årstallet skal
leses inn fra brukeren. Sett opp testdata. Lag og prøv ut programmet.
*/

import java.util.Scanner;

class Oppgave1 {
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
      
      if (userAar == 0) {loop = 0;}
      else {erSkuddaar(userAar);}
    }
  }
}

/*
Oppgave 2
Lag et program som hjelper oss i forhold til følgende problemstilling: Kjøttdeig av merke A
koster kr 35,90 for 450 gram, mens kjøttdeig av merke B koster kr 39,50 for 500 gram.
Hvilket merke er billigst?
 */

class Oppgave2 {

  public static void main(String[] args) {
    double kiloPrisMerkeA = (35.90 / 450) * 1000; // 450 gram
    double kiloPrisMerkeB = (39.50 / 500) * 1000; // 500 gram

    System.out.println("Kilopris: Merke A = " + String.format("%.2f", kiloPrisMerkeA) + " | Merke B = " + String.format("%.2f", kiloPrisMerkeB));
    if (kiloPrisMerkeA < kiloPrisMerkeB) {System.out.println("Merke A er billigere enn merke B");}
    else {System.out.println("Merke B er billigere enn merke A");}
  }
}