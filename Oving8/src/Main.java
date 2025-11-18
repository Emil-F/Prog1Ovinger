import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        while (true) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("1: Legg inn data for ny arbeidstaker");
            System.out.println("2: Avslutt program");
            int userInput = scanner.nextInt();

            if (userInput == 1) {
                scanner.nextLine();
                System.out.println("Fornavn:");
                String fornavn = scanner.nextLine();
                System.out.println("Etternavn:");
                String etternavn = scanner.nextLine();
                System.out.println("Fødselsår:");
                int fodselsaar = scanner.nextInt();
                System.out.println("Arbtakernr:");
                long arbtakernr = scanner.nextLong();
                System.out.println("Ansettelsesaar:");
                int ansettelsesaar = scanner.nextInt();
                System.out.println("Månedslønn kr:");
                double maandeslonn = scanner.nextDouble();
                System.out.println("Skatteprosent %:");
                double skatteprosent = scanner.nextDouble();

                ArbTaker arbtaker = new ArbTaker(
                        new Person(fornavn, etternavn, fodselsaar),
                        arbtakernr, ansettelsesaar, maandeslonn, skatteprosent);
                System.out.println(arbtaker.toString());

                boolean isOn = true;
                while (isOn) {
                    System.out.println("1: Se detaljer");
                    System.out.println("2: Kall metoder");
                    System.out.println("3: Endre data");
                    System.out.println("4: Gå tilbake");
                    int userValg = scanner.nextInt();

                    if (userValg == 1) {System.out.println(arbtaker.toString());}
                    else if (userValg == 2) {
                        System.out.println("Skattetrekk per måned: " + arbtaker.skatteTrekkPerMaaned() + "kr");
                        System.out.println("Bruttolønn: " + arbtaker.bruttoLonn() + "kr");
                        System.out.println("Skattetrekk per år: " + arbtaker.skatteTrekkPerAar() + "kr");
                        System.out.println("Navn Etternavn, Fornavn: " + arbtaker.navnEtternavnFornavn());
                        System.out.println("Alder: " + arbtaker.getAlder());
                        System.out.println("Antall år ansatt: " + arbtaker.antallAarAnsatt());
                        System.out.println("Sjekk om arbtaker har vært ansatt i antall år:");
                        int antallAar = scanner.nextInt();
                        System.out.println("Har vært ansatt mer enn " + antallAar + " år: " + arbtaker.harVertAnsattMerEnnAar(antallAar));
                    }
                    else if (userValg == 3) {
                        System.out.println("1: Endre månedslønn");
                        System.out.println("2: Endre skatteprosent");
                        int endreValg = scanner.nextInt();
                        if (endreValg == 1) {
                            System.out.println("Nåværende månedslønn: " + arbtaker.getMaandeslonn() + "kr");
                            System.out.println("Skriv inn ny månedslønn:");
                            double nyMaandeslonn = scanner.nextDouble();
                            arbtaker.setMaandeslonn(nyMaandeslonn);
                        }
                        else {
                            System.out.println("Nåværende skatteprosent: " + arbtaker.getSkatteprosent() * 100 + "%");
                            System.out.println("Skriv inn ny skatteprosent i %");
                            double nySkatteprosent = scanner.nextDouble();
                            arbtaker.setSkatteprosent(nySkatteprosent);
                        }
                    }
                    else {isOn = false;}
                }
            }
            else {break;}
        }
    }
}
