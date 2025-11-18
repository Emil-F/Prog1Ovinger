package classes;

public class Menu {
  private long menuId;

  public Menu(long id) {
    menuId = id;
  }

  public long getId() {
    return menuId;
  }

  public void chooseCurrency() {
    System.out.println("\nVelg valuta:");  // Create a Scanner object
    System.out.println("1: Dollar");  // Create a Scanner object
    System.out.println("2: Euro");  // Create a Scanner object
    System.out.println("3: Svenske kroner");  // Create a Scanner object
    System.out.println("4: Avslutt");
    System.out.println("Skriv inn tall: ");
  }

  public void chooseMethod(Valuta valuta) {
    System.out.println("\nVelg metode:");
    System.out.println("1: " + valuta.getNavn() + " til NOK");
    System.out.println("2: NOK til " + valuta.getNavn());
    System.out.println("3: Endre valuta");
    System.out.println("Skriv inn tall: ");
  }

  public void convertToNOK(Valuta valuta) {
    System.out.println("\n" + valuta.getNavn() + " til NOK");
    System.out.println("Skriv inn beløp: " + valuta.getSymbol());
  }

  public void convertFromNOK(Valuta valuta) {
    System.out.println("\nNOK til " + valuta.getNavn());
    System.out.println("Skriv inn beløp: " + "kr");
  }
}
