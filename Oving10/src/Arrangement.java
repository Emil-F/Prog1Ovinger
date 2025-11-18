public class Arrangement {
    private long id;
    private String navn;
    private String sted;
    private String arrangor;
    private String type;
    private long dato;
    private long tidspunkt;
    private long datoOgTidspunkt;

    public Arrangement(long id, String navn, String sted, String arrangor, String type, long dato, long tidspunkt, long datoOgTidspunkt) {
        this.id = id;
        this.navn = navn;
        this.sted = sted;
        this.arrangor = arrangor;
        this.type = type;
        this.dato = dato;
        this.tidspunkt = tidspunkt;
        this.datoOgTidspunkt = datoOgTidspunkt;
    }

    public long getId() { return id; }
    public String getNavn() { return navn; }
    public String getSted() { return sted; }
    public String getArrangor() { return arrangor; }
    public String getType() { return type; }
    public long getDato() { return dato; }
    public long getTidspunkt() { return tidspunkt; }
    public long getDatoOgTidspunkt() { return datoOgTidspunkt; }

    public String toString() {
        return "ID: " + this.id +
                "\nNavn: " + this.navn +
                "\nSted: " + this.sted +
                "\nArrangør: " + this.arrangor +
                "\nType: " + this.type +
                "\nDato: " + this.dato +
                "\nTidspunkt: " + this.tidspunkt +
                "\ndatoOgTidspunkt: " + this.datoOgTidspunkt;
    }
}
