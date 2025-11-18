import java.util.Scanner;

public class Oppgaver {
    public void Oppgave1() {
        Utils utils = new Utils();
        Menu menu = new Menu();
        Scanner scanner = new Scanner(System.in);
        ArrangementRegister arrangementRegister = new ArrangementRegister();

        boolean isActive = true;
        while (isActive) {
            menu.printOppgave1StartMenu("Oppgave 1");
            System.out.print("Valg: ");
            int input = scanner.nextInt();

            switch (input) {
                case 1: // 1: Registrer nytt arrangement
                    scanner.nextLine();
                    menu.printTitle("Registrer nytt arrangement");
                    System.out.print("Navn: ");
                    String navn = scanner.nextLine();
                    System.out.print("Sted: ");
                    String sted = scanner.nextLine();
                    System.out.print("Arrangør: ");
                    String arrangor = scanner.nextLine();
                    System.out.print("Type: ");
                    String type = scanner.nextLine();
                    System.out.print("Dato (YYYY.MM.DD): ");
                    String dato = scanner.nextLine();
                    System.out.print("Tidspunkt (HH:MM): ");
                    String tidspunkt = scanner.nextLine();
                    arrangementRegister.registerNyttArrangement(navn, sted, arrangor, type, dato, tidspunkt);
                    break;

                case 2: // 2: Finn arrangement basert på sted
                    scanner.nextLine();
                    menu.printTitle("Finn arrangement basert på sted");
                    System.out.print("Sted: ");
                    sted = scanner.nextLine();
                    menu.printTitle("Arrangementer på sted (" + sted + ")");
                    arrangementRegister.getAllArrangementerBySted(sted).forEach(System.out::println);
                    menu.printInfo("Antall arrangementer funnet på sted ( " + sted + " ): " + arrangementRegister.getAllArrangementerBySted(sted).count());
                    break;

                case 3: // 3: Finn arrangement basert på dato
                    scanner.nextLine();
                    menu.printTitle("Finn arrangement basert på dato");
                    System.out.print("Dato (YYYY.MM.DD): ");
                    String lookupDato = scanner.nextLine();
                    menu.printTitle("Arrangementer på datoen " + lookupDato);
                    arrangementRegister.getAllArrangementerByDato(lookupDato).forEach(System.out::println);
                    menu.printInfo("Antall arrangementer funnet på datoen (" + lookupDato + "): " + arrangementRegister.getAllArrangementerByDato(lookupDato).count());
                    break;

                case 4: // 4: Finn arrangement basert på intervall av to datoer
                    scanner.nextLine();
                    menu.printTitle("Finn arrangement basert på intervall av to datoer");
                    System.out.print("Dato 1: ");
                    String dato1 = scanner.nextLine();
                    System.out.print("Dato 2: ");
                    String dato2 = scanner.nextLine();
                    menu.printTitle("Arrangementer i intervallet: [Dato1: " + dato1 + ", Dato2: " + dato2 + "]");
                    arrangementRegister.getAllArrangementerByIntervalAvToDatoer(dato1, dato2)
                            .forEach(System.out::println);
                    menu.printInfo("Antall arrangementer funnet i intervallet: " +
                            arrangementRegister.getAllArrangementerByIntervalAvToDatoer(dato1, dato2).count());
                    break;

                case 5: // 5: Å lage lister over alle arrangementer, sortert etter henholdsvis sted, type og tidspunkt.
                    scanner.nextLine();
                    menu.printTitle("List ut alle arrangementer sortert etter sted, tidspunkt og type");
                    arrangementRegister.listAllArrangementerSortedStedTypeTidspunkt()
                            .forEach(System.out::println);
                    menu.printInfo("Antall arrangementer sortert: " + arrangementRegister.getAntallArrangementer());
                    break;

                case 6: // 6: Avslutt program
                    menu.printInfo("Avslutter oppgave 1");
                    isActive = false;
                    break;
            }
        }
    }

    public void Oppgave2() {
        Menu menu = new Menu();
        Scanner scanner = new Scanner(System.in);
        MenyRegister menyRegister = new MenyRegister();

        boolean isActive = true;
        while (isActive) {
            menu.printOppgave2StartMenu("Oppgave 2");
            System.out.print("Valg: ");
            int valg = scanner.nextInt();
            switch (valg) {
                case 1:
                    scanner.nextLine();
                    menu.printTitle("Registrer en ny rett");
                    System.out.print("Navn: ");
                    String navn =  scanner.nextLine();
                    System.out.print("Type: ");
                    String type = scanner.nextLine();
                    System.out.print("Pris: ");
                    double pris = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Oppskrift: ");
                    String oppskrift = scanner.nextLine();
                    menyRegister.regNyRett(navn, type, pris, oppskrift);
                    break;
                case 2:
                    scanner.nextLine();
                    menu.printTitle("Finn en rett");
                    System.out.print("Navn: ");
                    String rettNavn = scanner.nextLine();
                    menu.printInfo("Søkte etter retten: " + rettNavn);
                    menyRegister.findRett(rettNavn).forEach(System.out::println);
                    break;
                case 3:
                    scanner.nextLine();
                    menu.printTitle("List ut alle retter av gitt type");
                    System.out.print("Type: ");
                    String rettType = scanner.nextLine();
                    menu.printInfo("Alle retter av type: " + rettType);
                    menyRegister.findAllRetterOfType(rettType).forEach(rett -> System.out.println("[ Rett ]\n" + rett));
                    break;
                case 4:
                    scanner.nextLine();
                    boolean isMenyState = true;
                    while (isMenyState) {
                        menu.printTitle("Registrere en ny meny som består av ett sett med retter");
                        System.out.println("[1]: Registrer ny meny");
                        System.out.println("[2]: Endre meny");
                        System.out.println("[3]: Finn alle menyer med totalpris innefor et gitt intervall");
                        System.out.println("[4]: Tilbake");
                        System.out.print("Valg: ");
                        int menyValg = scanner.nextInt();

                        switch (menyValg) {
                            case 1:
                                if (menyRegister.getRetter().isEmpty()) {
                                    menu.printInfo("Ingen retter registrert");
                                    break;
                                }
                                scanner.nextLine();
                                menu.printTitle("Registrer ny meny");
                                System.out.print("Navn: ");
                                String menyNavn = scanner.nextLine();
                                menyRegister.regNyMeny(scanner, menyNavn);
                                break;
                            case 2:
                                scanner.nextLine();
                                menu.printTitle("Endre meny");
                                menyRegister.getMenyer().forEach(System.out::println);
                                System.out.print("Velg meny: ");
                                int menyEndre = scanner.nextInt();
                                menyRegister.endreMeny(scanner, menyRegister.getMeny(menyEndre));
                                break;
                            case 3:
                                scanner.nextLine();
                                menu.printTitle("Finn alle menyer med totalpris innefor et gitt intervall");
                                System.out.print("Start: ");
                                double intevalStart = scanner.nextDouble();
                                System.out.print("End: ");
                                double intevalEnd = scanner.nextDouble();
                                menu.printInfo("Menyer innefor intervallet");
                                menyRegister.findAllMenyerInInterval(intevalStart, intevalEnd)
                                        .forEach(meny -> System.out.println(meny.toString()));
                                break;
                            case 4:
                                isMenyState = false;
                                break;
                        }
                    }
                case 5:
                    menu.printInfo("Avslutter oppgave 2");
                    isActive = false;
                    break;
            }
        }
    }
}
