public class Student {
    private String navn;
    private int antOppg;

    public Student(String navn, int antOppg) {
        this.navn = navn;
        this.antOppg = antOppg;
    }

    public String toString() {
        return "Navn: " + this.formattedNavn() +
                "\nAntall oppgaver godkjent: " + this.antOppg;
    }
    public String formattedNavn() {
        return this.navn.substring(0, 1).toUpperCase() + navn.substring(1);
    }
    public String getNavn() {return this.navn;}
    public int getAntOppg() {return this.antOppg;}
    public void okAntOppg(int okning) {this.antOppg += okning;}
}
