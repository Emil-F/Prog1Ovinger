import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class EiendomsRegister {
  ArrayList<Eiendom> eiendommer;

  public EiendomsRegister() {
    this.eiendommer = new ArrayList<Eiendom>();
  }

  public void regEiendom(Eiendom eiendom) {
    this.eiendommer.add(eiendom);
  }
  public void removeEiendom(Eiendom eiendom) {
    this.eiendommer.remove(eiendom);
  }

  public ArrayList<Eiendom> getEiendommer() {
    return this.eiendommer;
  }
  public int getAntallEiendommer() {
    return this.eiendommer.size();
  }

  public Eiendom findEiendomByKommuneNrGnrBnr(int kommuneNr, int gnr, int bnr) throws NoSuchElementException {
    return this.eiendommer
        .stream()
        .filter(
            e -> e.getKommuneNr() == kommuneNr
                && e.getGnr() == gnr
                && e.getBnr() == bnr).findFirst().get();
  }

  public double getAverageAreal() {
    double average = 0;
    for (Eiendom e : this.eiendommer) {
      average += e.getAreal();
    }
    return average / this.eiendommer.size();
  }

  public ArrayList<Eiendom> findEiendommerByGnr(int gnr) {
    return this.eiendommer
        .stream()
        .filter(e -> e.getGnr() == gnr)
        .collect(Collectors.toCollection(ArrayList::new));
  }
}
