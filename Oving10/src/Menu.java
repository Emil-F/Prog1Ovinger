public class Menu {
    private String title;

    public void printTitle(String title) {
        System.out.println("====[ " + title + " ]====");
    }

    public void printInfo(String info) {
        System.out.println("=[ " + info + " ]=");
    }

    public void printWarning(String warning) {
        System.out.println("--[ " + warning + " ]--");
    }

    public void printOppgave1StartMenu(String title) {
        this.printTitle(title);
        System.out.println("[1]: Registrer nytt arrangement");
        System.out.println("[2]: Finn arrangement basert på sted");
        System.out.println("[3]: Finn arrangement basert på dato");
        System.out.println("[4]: Finn arrangement basert på intervall av to datoer");
        System.out.println("[5]: List arrangementer sortert på sted, type eller tidspunkt");
        System.out.println("[6]: Skift oppgave");
    }

    public void printOppgave2StartMenu(String title) {
        this.printTitle(title);
        System.out.println("[1]: Registrer en ny rett");
        System.out.println("[2]: Finn en rett");
        System.out.println("[3]: Finn alle retter av en gitt type");
        System.out.println("[4]: Menyer");
        System.out.println("[5]: Skift oppgave");
    }
}
