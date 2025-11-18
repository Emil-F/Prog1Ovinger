import java.util.ArrayList;
import java.util.NoSuchElementException;

public class Oppgaveoversikt {
    private ArrayList<Student> studenter = new ArrayList<>();
    private int antStud = 0;

    public String studToString(String navn) {
        try {
            Student stud = this.finnStud(navn);
            return stud.toString();
        }
        catch (NoSuchElementException e) {
            return "Student finnes ikke i systemet!";
        }
    }
    public void regNyStud(String navn, int antOppgaver) {
        this.studenter.add(new Student(navn.toLowerCase(), antOppgaver));
        this.antStud++;
    }
    public Student finnStud(String navn) {
        return this.studenter.stream().filter(s -> s.getNavn().equals(navn.toLowerCase())).findFirst().get();
    }
    public int antallStudenterReg() {
        return this.studenter.size();
    }
    public String okAntOppgForEnStud(Student stud, int okning) {
        int previousAntOppg = stud.getAntOppg();
        stud.okAntOppg(okning);
        return "Navn: " + stud.formattedNavn() +
                "\nØkte antall oppgaver: " + previousAntOppg + " -> " + stud.getAntOppg();
    }
}
