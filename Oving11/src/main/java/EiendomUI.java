import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class EiendomUI {
  private final Scanner scanner = new Scanner(System.in);
  private final EiendomsRegister eiendomsRegister;

  private final int ADD_PROPERTY = 1;
  private final int LIST_ALL_PROPERTIES = 2;
  private final int FIND_PROPERTY = 3;
  private final int CALCULATE_AVERAGE_AREA = 4;
  private final int FIND_PROPERTY_BY_GNR = 5;
  private final int EXIT = 9;

  private final String[] menuOptions = {
    "1. Add property",
    "2. List all properties",
    "3. Search property",
    "4. Calculate average area",
    "5. Find property by gnr",
    "9. Quit",
  };
  public EiendomUI() {
    this.eiendomsRegister = new EiendomsRegister();
  }

  void start() {
    init();

    boolean finished = false;
    while (!finished) {
      int menuChoice = this.showMenu();
      switch (menuChoice) {
        case ADD_PROPERTY:
          this.addProperty();
          break;
        case LIST_ALL_PROPERTIES:
          this.listAllProperties();
          break;
        case FIND_PROPERTY:
          this.findProperty();
          break;
        case CALCULATE_AVERAGE_AREA:
          System.out.println("==Calculate average area==");
          System.out.println("Gjennomsnittsareal (m2): " + this.eiendomsRegister.getAverageAreal());
          break;
        case FIND_PROPERTY_BY_GNR:
          this.findPropertyByGnr();
          break;
        case EXIT:
          System.out.println("Shutting down...");
          finished = true;
          break;
        default:
          System.out.println("Invalid menu choice.");
          break;
      }
    }
  }

  private int showMenu() {
    int menuChoice = 0;
    for (String option : menuOptions) {
      System.out.println(option);
    }
    System.out.print("Input: ");
    if (scanner.hasNextInt()) {
      menuChoice = scanner.nextInt();
    } else {
      System.out.println("You must enter a number, not text");
    }
    return menuChoice;
  }

  private void addProperty() {
    System.out.println("==Add property==");
    System.out.print("Kommunenr: ");
    int kommuneNr = scanner.nextInt();
    System.out.print("Kommunenavn: ");
    String kommuneNavn = scanner.next();
    System.out.print("Gårdsnr: ");
    int gnr = scanner.nextInt();
    System.out.print("Bruksnr: ");
    int bnr = scanner.nextInt();
    System.out.print("Bruksnavn: ");
    String bruksNavn = scanner.next();
    System.out.print("Areal: ");
    double areal = scanner.nextDouble();
    System.out.print("Eier: ");
    String eier = scanner.next();
    this.eiendomsRegister.regEiendom(new Eiendom(kommuneNr,kommuneNavn,gnr,bnr,bruksNavn,areal,eier));
  }

  private void listAllProperties() {
    this.eiendomsRegister.getEiendommer().forEach(System.out::println);
  }

  private void findProperty() {
    System.out.println("==Find property==");
    System.out.print("Kommunenr: ");
    int kommuneNr = scanner.nextInt();
    System.out.print("Gårdsnr: ");
    int gnr = scanner.nextInt();
    System.out.print("Bruksnr: ");
    int bnr = scanner.nextInt();
    Eiendom eiendom = this.eiendomsRegister.findEiendomByKommuneNrGnrBnr(kommuneNr, gnr, bnr);
    System.out.println("==Resultat==");
    System.out.println(eiendom);
  }

  private void findPropertyByGnr() {
    System.out.println("==Find property by gnr==");
    System.out.print("Gårdsnr: ");
    int gnr = scanner.nextInt();
    System.out.println("==Resultat==");
    this.eiendomsRegister.findEiendommerByGnr(gnr).forEach(System.out::println);
  }

  void init() {
    this.eiendomsRegister.regEiendom(
        new Eiendom(1445, "Gloppen", 77, 631, "", 1017.6, "Jens Olsen")
    );
    this.eiendomsRegister.regEiendom(
        new Eiendom(1445, "Gloppen", 77, 131, "Syningom", 661.3, "Nicolay Madsen")
    );
    this.eiendomsRegister.regEiendom(
        new Eiendom(1445, "Gloppen", 75, 19, "Fugletun", 650.6, "Evilyn Jensen")
    );
    this.eiendomsRegister.regEiendom(
        new Eiendom(1445, "Gloppen", 74, 188, "", 1457.2, "Karl Ove Bråten")
    );
    this.eiendomsRegister.regEiendom(
        new Eiendom(1445, "Gloppen", 69, 47, "Høiberg", 1339.4, "Elsa Indregård")
    );
  }
}
