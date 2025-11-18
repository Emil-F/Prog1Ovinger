import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Stream;

public class ArrangementRegister {
    private long id = 1;
    private final ArrayList<Arrangement> arrangementer = new ArrayList<Arrangement>();
    private final Utils utils = new Utils();
    private final Menu menu = new Menu();

    // (Oppgave 1) 1. Å registrere et nytt arrangement
    public void registerNyttArrangement(String navn, String sted, String arrangor, String type, String dato, String tidspunkt) {
        Arrangement nyArrangement = new Arrangement(
                this.id,
                navn,
                sted,
                arrangor,
                type,
                Long.parseLong(utils.removeNonDigits(dato)),
                Long.parseLong(utils.removeNonDigits(tidspunkt)),
                utils.convertToDatoOgTidspunkt(dato, tidspunkt));

        this.arrangementer.add(nyArrangement);
        this.id++;
        menu.printTitle("Nytt arrangement");
        System.out.println(nyArrangement.toString()); // Resultat av registrering
        menu.printInfo("Nytt arrangement registrert");
    }

    public long getAntallArrangementer() {
        return this.arrangementer.size();
    }

    // (Oppgave 1) 2. Å finne alle arrangementer på et gitt sted
    public Stream<Arrangement> getAllArrangementerBySted(String sted) {
        return this.arrangementer
                .stream()
                .filter(location -> location.getSted().equals(sted));
    }

    // (Oppgave 1) 3. Å finne alle arrangementer på en gitt dato
    public Stream<Arrangement> getAllArrangementerByDato(String dato) {
        return this.arrangementer
                .stream()
                .filter(arr -> arr.getDato() == Long.parseLong(utils.removeNonDigits(dato)));
    }

    // (Oppgave 1) 4. Å finne alle arrangementer innenfor et tidsintervall gitt ved to datoer. Listen skal
    // være sortert på tid.
    public Stream<Arrangement> getAllArrangementerByIntervalAvToDatoer(String dato1, String dato2) {
        long dato1L = Long.parseLong(utils.removeNonDigits(dato1));
        long dato2L = Long.parseLong(utils.removeNonDigits(dato2));
        long upperInterval = (dato1L > dato2L) ? dato1L : dato2L;
        long lowerInterval = (dato1L > dato2L) ? dato2L : dato1L;

        return this.arrangementer
                .stream()
                .filter(arr -> arr.getDato() <= upperInterval && arr.getDato() >= lowerInterval)
                .sorted(Comparator.comparingLong(Arrangement::getDatoOgTidspunkt));
    }

    // (Oppgave 1) 5. Å lage lister over alle arrangementer, sortert etter henholdsvis sted, type og
    // tidspunkt.
    public Stream<Arrangement> listAllArrangementerSortedStedTypeTidspunkt() {
        return this.arrangementer
                .stream()
                .sorted(Comparator.comparing(Arrangement::getSted)
                        .thenComparing(Arrangement::getDatoOgTidspunkt)
                        .thenComparing(Arrangement::getType));
    }
}
