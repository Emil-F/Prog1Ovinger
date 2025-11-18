public class Eiendom {
  private final int kommuneNr;
  private final String kommuneNavn;
  private final int gnr;
  private final int bnr;
  private String bruksNavn;
  private double areal;
  private String eier;

  public Eiendom(
      int kommmuneNr,
      String kommuneNavn,
      int gnr,
      int bnr,
      String bruksNavn,
      double areal,
      String eier
  ) {
    this.kommuneNr = kommmuneNr;
    this.kommuneNavn = kommuneNavn;
    this.gnr = gnr;
    this.bnr = bnr;
    this.bruksNavn = bruksNavn;
    this.areal = areal;
    this.eier = eier;
  }

  @Override
  public String toString() {
    return "Kommune navn: " + this.kommuneNavn
        + "\nKommunenr-gnr/bnr: " + this.kommuneNr+"-"+this.gnr+"/"+this.bnr
        + "\nBruks navn: " + this.bruksNavn
        + "\nAreal (m2): " + this.areal
        + "\nEier: " + this.eier + "\n";
  }

  public String getId() {
    return this.kommuneNr+"-"+this.gnr+"/"+this.bnr;
  }
  public String getKommuneNavn() {
    return kommuneNavn;
  }
  public int getKommuneNr() {
    return kommuneNr;
  }
  public int getGnr() {
    return gnr;
  }
  public int getBnr() {
    return bnr;
  }
  public String getBruksNavn() {
    return bruksNavn;
  }
  public double getAreal() {
    return areal;
  }
  public String getEier() {
    return eier;
  }

  public void setBruksNavn(String bruksNavn) {
    this.bruksNavn = bruksNavn;
  }
  public void setAreal(double areal) {
    this.areal = areal;
  }
  public void setEier(String eier) {
    this.eier = eier;
  }
}
