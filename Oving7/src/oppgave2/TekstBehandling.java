package oppgave2;

import java.util.ArrayList;
import java.util.List;

public class TekstBehandling {
  private String tekst = "";
  private String endretTekst = "";
  
  public TekstBehandling(String tekst) {
    this.tekst = tekst;
    this.endretTekst = tekst;
  }

  public String getTekst() {
    return this.endretTekst;
  }

  public String getTekstUtenEndringer() {
    return this.tekst;
  }

  public String getTekstMedStoreBokstaver() {
    return this.endretTekst.toUpperCase();
  }

  public int getAntallOrd() {
    String[] ord = this.endretTekst.split(" ");
    return ord.length;
  }

  public String fjernSkilleTegn(String str) {
    return str.replaceAll("[^\\p{IsAlphabetic}]+", "");
  }

  public double getGjennomsnittOrdLengde() {
    List<String> ord = new ArrayList<>();
    double sumAvOrd = 0;
    for(String str : this.endretTekst.split(" ")) {
      String endretOrd = this.fjernSkilleTegn(str);
      ord.add(endretOrd);
      sumAvOrd += endretOrd.length();
    }
    return sumAvOrd / ord.size();
  }

  public double getGjennomsnittPerPeriode() {
    double totalOrd = 0;
    double antallPerioder = 0;
    String[] perioder = tekst.split("[.!:?]");

    for(String periode : perioder) {
      periode = periode.trim();

      if (!periode.isEmpty()) {
        String[] ord = periode.split("\\s+");
        totalOrd += ord.length;
        antallPerioder++;
      }
    }

    double gjennomsnitt = totalOrd / antallPerioder;
    return gjennomsnitt;
  }

  public String replaceOrd(String ord, String erstatning) {
    this.endretTekst = this.endretTekst.replace(ord, erstatning);
    return this.endretTekst;
  }
}
