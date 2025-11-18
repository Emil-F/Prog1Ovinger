import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu();
        Oppgaver oppgaver = new Oppgaver();
        boolean isRunning = true;
        while (isRunning) {
            menu.printTitle("Velg oppgave");
            System.out.println("[1]: Oppgave 1");
            System.out.println("[2]: Oppgave 2");
            System.out.print("Valg: ");
            int input = scanner.nextInt();
            switch (input) {
                case 1:
                    oppgaver.Oppgave1();
                    break;
                case 2:
                    oppgaver.Oppgave2();
                    break;
            }
        }
    }
}
