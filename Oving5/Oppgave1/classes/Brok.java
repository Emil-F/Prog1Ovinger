package Oppgave1.classes;
import java.util.Scanner;

public class Brok {
  private double teller;
  private double nevner;
  private double resultat;

  public Brok(double teller, double nevner) {
    if (nevner == 0) {throw new IllegalArgumentException("Nevner kan ikke være 0");}
    this.teller = teller;
    this.nevner = nevner;
  }

  public Brok(double teller) {
    this.teller = teller;
    this.nevner = 1;
  }

  public double getTeller() {
    return this.teller;
  }

  public double getNevner() {
    return this.nevner;
  }

  public double getResultat() {
    return this.resultat;
  }

  public String getBrok(Brok brok) {
    return this.teller + "/" + this.nevner;
  }

  // Summere
  public void summere(double teller, double nevner) {
    this.resultat = (this.teller/this.nevner) + (teller/nevner);
  }
  
  // Subtrahere
  public void subtrahere(double teller, double nevner) {
    this.resultat = (this.teller/this.nevner) - (teller/nevner);
  }

  // Multiplisere
  public void multiplisere(double teller, double nevner) {
    this.resultat = (this.teller/this.nevner) * (teller/nevner);
  }

  // Dividere
  public void dividere(double teller, double nevner) {
    this.resultat = (this.teller/this.nevner) / (teller/nevner);
  }

  public static double gcd(double a, double b) {
    if (b == 0) return Math.abs(a);
    return gcd(b, a % b);
  }

  public double[] forkortBrok(double teller, double nevner) {
    double fellesfaktor = gcd(teller, nevner);
    System.out.println("Fellesfaktor: " + fellesfaktor);
    double[] forkortetBrok = {teller/fellesfaktor, nevner/fellesfaktor};
    return forkortetBrok;
  }

  public void printBrok(double teller, double nevner, String operasjon) {
    System.out.println(this.teller + "/" + this.nevner + " " + operasjon + " " + teller + "/" + nevner);
  }

  // Testklient
  public void testKlient(Brok brok) {
    double[] forkortetBrok1 = forkortBrok(this.teller, this.nevner); 
    System.out.println("Brøk 1: " + this.teller + "/" + this.nevner);
    this.teller = forkortetBrok1[0];
    this.nevner = forkortetBrok1[1];
    System.out.println("Forkortet Brøk 1: " + (this.teller) + "/" + (this.nevner));

    double[] forkortetBrok2 = forkortBrok(brok.teller, brok.nevner);
    System.out.println("Brøk 2: " + brok.teller + "/" + brok.nevner);
    brok.teller = forkortetBrok2[0];
    brok.nevner = forkortetBrok2[1];
    System.out.println("Forkortet Brøk 1: " + (brok.teller) + "/" + (brok.nevner));

    boolean running = true;
    while (running) {

      System.out.println("\n1: Summere");
      System.out.println("2: Subtrahere");
      System.out.println("3: Multiplisere");
      System.out.println("4: Dividere");
      System.out.println("5: Slutt");

      Scanner userInput = new Scanner(System.in);
      int readUserInput = userInput.nextInt();

      switch (readUserInput) {
        case 1:
          summere(brok.teller, brok.nevner);
          System.out.println("\n|Summere|");
          printBrok(brok.teller, brok.nevner, "+");
          System.out.println("Resultat: " + this.resultat);
          break;
        case 2:
          subtrahere(brok.teller, brok.nevner);
          System.out.println("\n|Subtrahere|");
          printBrok(brok.teller, brok.nevner, "-");
          System.out.println("Resultat: " + this.resultat);
          break;
        case 3:
          multiplisere(brok.teller, brok.nevner);
          System.out.println("\n|Multiplisere|");
          printBrok(brok.teller, brok.nevner, "*");
          System.out.println("Resultat: " + this.resultat);
          break;
        case 4:
          dividere(brok.teller, brok.nevner);
          System.out.println("\n|Dividere|");
          printBrok(brok.teller, brok.nevner, "/");
          System.out.println("Resultat: " + this.resultat);
          break;
        case 5:
          System.out.println("\n|Slutt|");
          running = false;
          break;
        default:
          break;
      }
    }
  }
}
