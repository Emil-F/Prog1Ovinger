package classes;

import java.util.HashMap;

public class TekstAnalyse {
  private String tekst;
  private HashMap<Character, Integer> antallTegn = new HashMap<Character, Integer>();
  private Character[] alfabet = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'Æ', 'Ø', 'Å', '!'};

  public TekstAnalyse(String tekst) {
    this.tekst = tekst;
    this.antallTegn = this.putAntallTegn();
  }

  public HashMap<Character, Integer> getAlfabet() {
    return this.antallTegn;
  }
  
  public HashMap<Character, Integer> putAntallTegn() {
    for(char bokstav : alfabet) {
      this.antallTegn.put(bokstav, 0);
    }
    for(int i = 0; i < this.tekst.length(); i++) {
      char bokstav = Character.toUpperCase(tekst.charAt(i));
      if (!this.antallTegn.containsKey(bokstav)) {bokstav = '!';}
      int verdi = this.antallTegn.get(bokstav) + 1;
      antallTegn.put(bokstav, verdi);
    }
    return this.antallTegn;
  }

  public int antallForskjelligeBokstaver() {
    int antall = 0;
    this.antallTegn.remove(alfabet[29]);
    for (Integer i : this.antallTegn.values()) {
      if (i != 0) {antall += i / i;}
    }
    this.putAntallTegn();
    return antall;
  }

  public int totalAntallBokstaver() {
    int antall = 0;
    this.antallTegn.remove(alfabet[29]);
    for (Integer i : this.antallTegn.values()) {
      antall += i;
    }
    this.putAntallTegn();
    return antall;
  }

  public String prosentAvTekstenSomIkkeErBokstav() {
    int antallIkkeBokstaver = this.antallTegn.get(alfabet[29]);
    int antallBokstaver = this.totalAntallBokstaver();
    double prosent = (double) antallIkkeBokstaver/antallBokstaver * 100;
    String formatted = String.format("%.1f", prosent);
    return formatted + "%";
  }

  public int antallForekomsterAvEnBestemtBokstav(char bokstav) {
    return this.antallTegn.get(Character.toUpperCase(bokstav));
  }

  public HashMap<Character, Integer> hvilkeBokstaverForkommerOftest() {
    this.antallTegn.remove(alfabet[29]);
    HashMap<Character, Integer> bokstaver = new HashMap<Character, Integer>();
    bokstaver.put('A', 0);
    int currentIndex = 0;
    for (int i = 0; i < this.antallTegn.size(); i++) {
      if (this.antallTegn.get(alfabet[i]) > bokstaver.get(alfabet[currentIndex])) {
        bokstaver.clear();
        bokstaver.put(alfabet[i], this.antallTegn.get(alfabet[i]));
        currentIndex = i;
      }
      else if (this.antallTegn.get(alfabet[i]) == bokstaver.get(alfabet[currentIndex])) {
        bokstaver.put(alfabet[i], this.antallTegn.get(alfabet[i]));
        currentIndex = i;
      }
    }
    return bokstaver;
  }
}

