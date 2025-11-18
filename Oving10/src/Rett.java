public class Rett {
    private long id;
    private String navn;
    private String type;
    private double pris;
    private String oppskrift;

    public Rett(long id, String navn, String type, double pris, String oppskrift) {
        this.id = id;
        this.navn = navn;
        this.type = type;
        this.pris = pris;
        this.oppskrift = oppskrift;
    }

    public String toString() {
        return "[" + id + "]: " + this.navn + ", pris: " + this.pris;
    }

    public String getDetaljer() {
        return "Navn: " + this.navn +
                "\nType: " + this.type +
                "\nPris: " + this.pris +
                "\nOppskrift: " + this.oppskrift;
    }

    public long getId() { return this.id; }
    public String getNavn() { return this.navn; }
    public String getType() { return this.type; }
    public double getPris() { return this.pris; }
    public String getOppskrift() { return this.oppskrift; }
}
