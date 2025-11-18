import java.util.HashMap;
import java.util.Map;

public class Meny {
    private long id;
    private String navn;
    private Map<Long, Rett> menyRetter = new HashMap<>();
    private double totalPris;

    public Meny(long id, String navn) {
        this.id = id;
        this.navn = navn;
    }

    public String toString() {
        return "[" + this.id + "]: " +
                this.navn + ", totalpris: " + this.totalPris;
    }
    public long getId() { return id; }
    public String getNavn() { return navn; }

    public Map<Long, Rett> getMenyRetter() {
        return menyRetter;
    }

    public void addRett(Rett rett) {
        this.menyRetter.put(rett.getId(), rett);
        this.totalPris += rett.getPris();
    }

    public void removeRett(Rett rett) {
        this.menyRetter.remove(rett.getId());
        this.totalPris -= rett.getPris();
    }

    public double getTotalPris() { return totalPris; }
}
