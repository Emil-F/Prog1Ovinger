package Oppgave2.classes;
import java.util.Random;

public class MinRandom {
  private Random rand = new Random();

  public int nesteHeltall(int nedre, int ovre) {
    return rand.nextInt(nedre, ovre);
  }

  public double nesteDesimaltall(double nedre, double ovre) {
    return rand.nextDouble(nedre, ovre);
  }
}
