import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Stream;

public class MenyRegister {
    private long id;
    private long menyId;
    private final ArrayList<Rett> retter = new ArrayList<>();
    private final Menu menu = new Menu();
    private final ArrayList<Meny> menyer = new ArrayList<>();

    public ArrayList<Rett> getRetter() {
        return retter;
    }

    public void regNyRett(String navn, String type, double pris, String oppskrift) {
        Rett nyRett = new Rett(this.id, navn, type, pris, oppskrift);
        this.retter.add(nyRett);
        this.id++;
        menu.printInfo("Ny rett registrert");
        System.out.println(nyRett.getDetaljer());
    }

    public Stream<Rett> findRett(String navn) {
        if (this.retter.stream()
                .filter(rett -> rett.getNavn().equals(navn)).findAny().isEmpty()) {
            menu.printWarning("Retten: ( " + navn + " ) finnes ikke i systemet");
            return Stream.empty();
        }
        return this.retter
                .stream().filter(rett -> rett.getNavn().equals(navn));
    }

    public Stream<Rett> findAllRetterOfType(String type) {
        return this.retter
                .stream()
                .filter(rett -> rett.getType().equals(type));
    }

    public void regNyMeny(Scanner scanner, String navn) {
        Meny meny = new Meny(this.menyId, navn);
        this.menyId++;
        this.retter.forEach(rett -> System.out.println(rett.toString()));
        System.out.print("Valg eks 1,2,3 : ");
        String rettValg = scanner.nextLine();
        String[] values = rettValg.replace(" ", "").split("[,]");
        for (String value : values) {
            meny.addRett(this.retter.get(Integer.parseInt(value)));
        }
        menu.printInfo(meny.toString());
        meny.getMenyRetter().forEach((id, rett) -> System.out.println(rett.toString()));
        this.menyer.add(meny);
    }

    public Meny getMeny(int id) { return this.menyer.get(id); }

    public ArrayList<Meny> getMenyer() { return this.menyer; }

    public void endreMeny(Scanner scanner, Meny meny) {
        boolean isEndreMenyState = true;
        while (isEndreMenyState) {
            menu.printTitle("Endre meny: " + meny.getNavn() + ", totalpris: " + meny.getTotalPris());
            System.out.println("[1]: Legg til rett");
            System.out.println("[2]: Fjern rett");
            System.out.println("[3]: Tilbake");
            System.out.print("Valg: ");
            int menyValg = scanner.nextInt();

            switch (menyValg) {
                case 1:
                    scanner.nextLine();
                    menu.printInfo("Retter");
                    ArrayList<Rett> retterNotInMeny = new ArrayList<>();
                    this.retter.forEach(rett -> {
                        if (!meny.getMenyRetter().containsKey(rett.getId())) {retterNotInMeny.add(rett);}
                    });
                    if (retterNotInMeny.isEmpty()) {
                        System.out.println("Ingen retter å legge til");
                        break;
                    }
                    retterNotInMeny.forEach(rett -> System.out.println(rett.toString()));
                    System.out.print("Valg eks 1,2,3 : ");
                    String rettValg = scanner.nextLine();
                    String[] values = rettValg.replace(" ", "").split("[,]");
                    for (String value : values) {
                        if (!meny.getMenyRetter().containsKey(Integer.parseInt(value))) {
                            meny.addRett(this.retter.get(Integer.parseInt(value)));
                        }
                    }
                    break;
                case 2:
                    scanner.nextLine();
                    menu.printInfo("Meny: " + meny.getNavn() + ", retter: ");
                    meny.getMenyRetter().forEach((id, rett) -> {System.out.println(rett.toString());});
                    System.out.print("Valg eks 1,2,3 : ");
                    String fjernValg = scanner.nextLine();
                    String[] fjernValues = fjernValg.replace(" ", "").split("[,]");
                    for (String value : fjernValues) {
                        System.out.println(value);
                        meny.removeRett(this.retter.get(Integer.parseInt(value)));
                    }
                    break;
                case 3:
                    isEndreMenyState = false;
                    break;
            }
            menu.printInfo(meny.getNavn() + ", Totalpris: " + meny.getTotalPris());
            meny.getMenyRetter().forEach((id, rett) -> System.out.println(rett.toString()));
        }
    }

    public Stream<Meny> findAllMenyerInInterval(double start, double end) {
        double upperInterval = (start > end) ? start : end;
        double lowerInterval = (start < end) ? start : end;
        return this.menyer.stream()
                .filter(meny -> meny.getTotalPris() >= lowerInterval && meny.getTotalPris() <= upperInterval);
    }
}
