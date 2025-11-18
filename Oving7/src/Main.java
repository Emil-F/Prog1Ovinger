//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import oppgave1.NyString;
import oppgave2.TekstBehandling;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        while (true) {
            System.out.println("==Velg oppgave==");
            System.out.println("1: Oppgave 1");
            System.out.println("2: Oppgave 2");
            int userChoice = scanner.nextInt();
            scanner.nextLine();
            while (userChoice == 1) {
                System.out.println("\n==Oppgave 1==");
                System.out.println("Skriv en tekst:");
                String userTekst = scanner.nextLine();
                NyString streng = new NyString(userTekst);

                while (true) {
                    System.out.println("\n==Oppgave 1==");
                    System.out.println("Tekst: " + streng.getStreng());
                    System.out.println("1: Forkort teksten");
                    System.out.println("2: Fjern et tegn");
                    System.out.println("3: Endre tekst");
                    System.out.println("4: Endre oppgave");
                    int userValg = scanner.nextInt();
                    scanner.nextLine();
    
                    String resultat = "==Resultat==\n";
                    if (userValg == 1) {System.out.println(resultat + "Forkortet tekst: " + streng.forkortStreng());}
                    else if (userValg == 2) {
                        System.out.println("Skriv et tegn:");
                        String userTegn = scanner.nextLine();
                        System.out.println(resultat + "Fjernet " + userTegn + " fra teksten: " + streng.fjernTegn(userTegn));
                    }
                    else if (userValg == 3) {break;}
                    else {
                        userChoice = 0;
                        break;
                    }
                }
            }
            while (userChoice == 2) {
                System.out.println("\n==Oppgave 2==");
                System.out.println("Skriv en tekst:");
                String userTekst = scanner.nextLine();
                TekstBehandling tekstBehandling = new TekstBehandling(userTekst);

                while (true) {
                    System.out.println("\n==Oppgave 2==");
                    System.out.println("Tekst: " + tekstBehandling.getTekst());
                    System.out.println("1: Antall ord");
                    System.out.println("2: Gjennomsnittlig ordlengde");
                    System.out.println("3: Gjennomsnittlig antall ord per periode");
                    System.out.println("4: Skifte ut et ord");
                    System.out.println("5: Hente ut tekst uten endringer");
                    System.out.println("6: Hente ut tekst med store bokstaver");
                    System.out.println("7: Endre tekst");
                    System.out.println("8: Endre oppgave");
                    int userValg = scanner.nextInt();
                    scanner.nextLine();
                    String resultat = "==Resultat==\n";

                    if (userValg == 1) {System.out.println(resultat + "Antall ord: " + tekstBehandling.getAntallOrd());}
                    else if (userValg == 2) {System.out.println(resultat + "Gjennomsnittlig ordlengde: " + tekstBehandling.getGjennomsnittOrdLengde());}
                    else if (userValg == 3) {System.out.println(resultat + "Gjennomsnittlig ord per periode: " + tekstBehandling.getGjennomsnittPerPeriode());}
                    else if (userValg == 4) {
                        System.out.println("Ord som skal erstattes:");
                        String ord = scanner.nextLine();
                        System.out.println("Erstatningsord:");
                        String erstatning = scanner.nextLine();

                        System.out.println(resultat + "Erstattet '" + ord + "' med '" + erstatning + "'': " + tekstBehandling.replaceOrd(ord, erstatning));
                    }
                    else if (userValg == 5) {System.out.println(resultat + "Tekst uten endringer: " + tekstBehandling.getTekstUtenEndringer());}
                    else if (userValg == 6) {System.out.println(resultat + "Tekst med store bokstaver: " + tekstBehandling.getTekstMedStoreBokstaver());}
                    else if (userValg == 7) {break;}
                    else {
                        userChoice = 0;
                        break;
                    }
                }
            }
        }
    }
}