import java.util.IllegalFormatException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Oppgaveoversikt oppgaveoversikt = new Oppgaveoversikt();
        boolean isOn = true;
        while (isOn) {
            try {
                System.out.println("1: Reg ny student");
                System.out.println("2: Antall studenter registrert");
                System.out.println("3: Antall oppgaver en student har godkjent");
                System.out.println("4: Øk antall oppgaver for en student");
                System.out.println("5: Avslutt");
                int userInput = scanner.nextInt();
                switch (userInput) {
                    case 1: {
                        try {
                            System.out.println("==Reg ny student==");
                            System.out.println("Navn: ");
                            String navn = scanner.next();
                            System.out.println("Antall oppgaver godkjent: ");
                            int antOppg = scanner.nextInt();
                            System.out.println("==Student==");
                            oppgaveoversikt.regNyStud(navn, antOppg);
                            System.out.println(oppgaveoversikt.studToString(navn));
                        }
                        catch (InputMismatchException e) {
                            System.out.println("Antall oppgaver må være et heltall!!");
                            break;
                        }
                        break;
                    }
                    case 2: {
                        System.out.println("==Antall studenter==");
                        System.out.println("Antall studenter: " + oppgaveoversikt.antallStudenterReg());
                        break;
                    }
                    case 3: {
                        System.out.println("==Antall oppgaver en student har godkjent==");
                        System.out.println("Navn på stud: ");
                        String navn = scanner.next();
                        System.out.println("==Student==");
                        System.out.println(oppgaveoversikt.studToString(navn));
                        break;
                    }
                    case 4: {
                        System.out.println("==Øk antall oppgaver for en student==");
                        System.out.println("Navn på stud: ");
                        String navn = scanner.next();
                        try {
                            oppgaveoversikt.finnStud(navn);
                        }
                        catch (NoSuchElementException e) {
                            System.out.println("Student finnes ikke i systemet!");
                            break;
                        }
                        System.out.println("Økning: ");
                        try {
                            int okning = scanner.nextInt();
                            System.out.println("==Student==");
                            System.out.println(oppgaveoversikt.okAntOppgForEnStud(oppgaveoversikt.finnStud(navn), okning));
                        }
                        catch (InputMismatchException e) {
                            System.out.println("Økning må være et heltall!");
                            break;
                        }
                        break;
                    }
                    case 5: {
                        isOn = false;
                        break;
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("Input må være et heltall!");
                scanner.nextLine();
            }
        }
    }
}

