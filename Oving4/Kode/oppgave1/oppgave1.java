import classes.Menu;
import classes.Valuta;
import java.util.Scanner;

class Oppgave1 {
  public static void main(String[] args) {
    double dollarKursNOK = 9.86; // NOK
    double euroKursNOK = 11.62; // NOK
    double sekKursNOK = 1.06; // NOK

    Valuta dollar = new Valuta(1, "USD", "$", dollarKursNOK);
    Valuta euro = new Valuta(2, "EUR", "€", euroKursNOK);
    Valuta sek = new Valuta(3, "SEK", "kr", sekKursNOK);

    Menu menu = new Menu(1);

    boolean runningState = true;
    do {
      Scanner userInput = new Scanner(System.in);
      menu.chooseCurrency();
  
      try {
        Valuta valuta = null;
        int readUserInput = userInput.nextInt();

        if (readUserInput == 1) {valuta = dollar;}
        else if (readUserInput == 2) {valuta = euro;}
        else if (readUserInput == 3) {valuta = sek;}
        else if (readUserInput == 4) {break;}

        boolean valutaState = true;
        while (valutaState) {
          Scanner valutaInput = new Scanner(System.in);
          menu.chooseMethod(valuta);
          int readValutaInput = valutaInput.nextInt();  // Read user input
          
          if (readValutaInput == 1) {
            Scanner metodeInput = new Scanner(System.in);
            menu.convertToNOK(valuta);
            int readMetodeInput = metodeInput.nextInt();
            
            System.out.println(valuta.valutaTilNOK(readMetodeInput, valuta.getKurs()) + "kr");
          }
          else if (readValutaInput == 2) {
            Scanner metodeInput = new Scanner(System.in);
            menu.convertFromNOK(valuta);
            int readMetodeInput = metodeInput.nextInt();

            System.out.println(valuta.valutaFraNOK(readMetodeInput, valuta.getKurs()) + valuta.getSymbol());
          }
          else if (readValutaInput == 3) {break;}
        }
      }
      catch(Exception error) {
        System.out.println("Må være et heltall");
      }
    } 
    while (runningState == true);
  }
}