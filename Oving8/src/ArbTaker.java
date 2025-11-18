import java.util.GregorianCalendar;

public class ArbTaker {
    GregorianCalendar kalender = new GregorianCalendar();

    private Person personalia;
    private long arbtakernr;
    private int ansettelsesaar;
    private double maandeslonn;
    private double skatteprosent;

    public ArbTaker(Person personalia, long arbtakernr, int ansettelsesaar, double maanedslonn, double skatteprosent) {
        this.personalia = personalia;
        this.arbtakernr = arbtakernr;
        this.ansettelsesaar = ansettelsesaar;
        this.maandeslonn = maanedslonn;
        this.skatteprosent = skatteprosent / 100;
    }
    public String toString() {
        return this.personalia.toString() +
                "\nArbtakernr: " + this.arbtakernr +
                "\nAnsettelsesaar: " + this.ansettelsesaar +
                "\nMånedslønn: " + this.maandeslonn + "kr" +
                "\nSkatteprosent: " + this.skatteprosent * 100 + "%";
    }

    public long getArbtakernr() {
        return this.arbtakernr;
    }
    public int getAnsettelsesaar() {
        return this.ansettelsesaar;
    }
    public double getMaandeslonn() {
        return this.maandeslonn;
    }
    public double getSkatteprosent() {
        return this.skatteprosent;
    }

    public void setMaandeslonn(double maandeslonn) {
        System.out.println("Endret månedslønnen fra " + this.maandeslonn + "kr til " + maandeslonn + "kr");
        this.maandeslonn = maandeslonn;
    }
    public void setSkatteprosent(double skatteprosent) {
        System.out.println("Endret skatteprosenten fra " + this.skatteprosent * 100 + "% til " + skatteprosent + "%");
        this.skatteprosent = skatteprosent / 100;
    }

    public double skatteTrekkPerMaaned() {
        return (this.maandeslonn * this.skatteprosent);
    }

    public double bruttoLonn() {
        return this.maandeslonn * 12;
    }

    public double skatteTrekkPerAar() {
        // 10 måneder, unntakk av juni og + 1/2 prosent i desember
        return (this.maandeslonn * this.skatteprosent) * 10 + (this.maandeslonn * (this.skatteprosent / 2));
    }

    public String navnEtternavnFornavn() {
        return this.personalia.getEtternavn() + ", " + this.personalia.getFornavn();
    }

    public int getAlder() {
        int currentAar = kalender.get(java.util.Calendar.YEAR);
        return currentAar - this.personalia.getFodselsaar();
    }

    public int antallAarAnsatt() {
        int currentAar = kalender.get(java.util.Calendar.YEAR);
        return currentAar - this.ansettelsesaar;
    }

    public String harVertAnsattMerEnnAar(int aar) {
        int currentAar = kalender.get(java.util.Calendar.YEAR);
        if (currentAar - this.ansettelsesaar >= aar) { return "Ja"; }
        else { return "Nei"; }
    }
}
