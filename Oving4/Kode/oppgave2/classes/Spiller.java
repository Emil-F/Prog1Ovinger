package oppgave2.classes;

import java.util.Random;

public class Spiller {
  private long id;
  private String navn;
  private double poeng;
  
  public Spiller(long id, String navn, double poeng) {
    this.id = id;
    this.navn = navn;
    this.poeng = poeng;
  }

  public long getId() {
    return id;
  }

  public String getNavn() {
    return navn;
  }

  public double getSumPoeng() {
    return poeng;
  }

  public double kastTerning() {
    Random rand = new Random();
    double kast = rand.nextInt(1, 7);
    return kast;
  }

  public double leggTilPoeng(double kast) {
    if (kast == 1) {return poeng = 0;}
    return poeng += kast; 
  }

  public double taFraPoeng(double kast) {
    return poeng -= kast;
  }

  public boolean erFerdig(double sumPoeng) {
    if (sumPoeng == 100) {return true;}
    return false;
  }
}
