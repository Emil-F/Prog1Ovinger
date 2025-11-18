package classes;

public class Valuta {
  private long id;
  private String navn;
  private String symbol;
  private double kurs;

  public Valuta(long id, String navn, String symbol, double kurs) {
    this.id = id;
    this.navn = navn;
    this.symbol = symbol;
    this.kurs = kurs;
  }

  public long getId() {
    return id;
  }

  public String getNavn() {
    return navn;
  }

  public String getSymbol() {
    return symbol;
  }

  public double getKurs() {
    return kurs;
  }

  public double valutaTilNOK(double belop, double kurs) {
    return belop * kurs;
  }

  public double valutaFraNOK(double belop, double kurs) {
    return belop / kurs;
  }
}
