import java.util.Scanner;
import classes.TekstAnalyse;

class oppgave2 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    while (true) {
      System.out.println("Skriv en tekst:");
      String userTekst = scanner.nextLine();
      TekstAnalyse tekstAnalyse = new TekstAnalyse(userTekst);

      System.out.println("\nAntall forskjellige bokstaver = " + tekstAnalyse.antallForskjelligeBokstaver());
      System.out.println("Total antall bokstaver = " + tekstAnalyse.totalAntallBokstaver());
      System.out.println("Prosent av teskten som ikke er bokstaver = " + tekstAnalyse.prosentAvTekstenSomIkkeErBokstav());
      System.out.println("Skriv en bokstav for å sjekke antall forekomster:");
      String userBokstav = scanner.nextLine();
      System.out.println("Antall forekomster av bokstaven " + Character.toUpperCase(userBokstav.charAt(0)) + " = " + tekstAnalyse.antallForekomsterAvEnBestemtBokstav(userBokstav.charAt(0)));
      System.out.println("Hvilke/hvilken bokstaver som forekommer mest = " + tekstAnalyse.hvilkeBokstaverForkommerOftest());
    }
  }
}
