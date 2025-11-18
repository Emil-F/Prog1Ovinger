package oppgave1;

public class NyString {
    String streng;

    public NyString(String streng) {
        this.streng = streng;
    }

    public String getStreng() {
        return this.streng;
    }
    public String forkortStreng() {
        String[] splitStreng = this.streng.split(" ");
        String forkortedStreng = "";
        for(String str : splitStreng) {
            forkortedStreng += str.charAt(0);
        }
        return forkortedStreng;
    }
    public String fjernTegn(String tegn) {
        return this.streng.replace(tegn, "");
    }
}
