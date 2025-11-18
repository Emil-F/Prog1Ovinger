import java.util.Random;
import java.util.HashMap;

class Oppgave1 {
  public static void main(String[] args) {
    Random random = new Random();
    int gjennomlop = 10000;
    HashMap<Integer, Integer> tabell = new HashMap<Integer, Integer>();
    for(int i = 0; i < 10; i++) {
      tabell.put(i, 0);
    }

    for(int i = 0; i < gjennomlop; i++) {
      int tallIndex = random.nextInt(10);
      tabell.put(tallIndex, tabell.get(tallIndex) + 1);
    }

    System.out.println("Gjennomløp: " + gjennomlop);
    System.out.println("Antall:");
    System.out.println(tabell);
  }
}