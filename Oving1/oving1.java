/*
Øving 1 Variabler, datatyper og uttrykk

Oppgave 1
Skriv et program som regner om fra tommer til centimeter. En tomme er 2,54 centimeter. Sett
opp testdatasett og prøv ut programmet.
*/

class Oppgave1 {
  public static void main(String[] args) {
    double[] tommerData = {234, 124, 683, 34, 5, 18};

    for (double i : tommerData) {
      double iCentimeter = i * 2.54;

      System.out.println(iCentimeter + "cm");
    }
  }
}

/*
Oppgave 2
Skriv et program som regner om timer, minutter og sekunder til totalt antall sekunder. Sett
opp testdatasett og prøv ut programmet.
*/

class Oppgave2 {
  public static void main(String[] args) {
    double[] timerData = {34, 5, 10, 55, 382};
    double[] minutterData = {321, 56, 312, 5, 44};
    double[] sekunderData = {452, 34, 541, 43, 8};

    for (int i = 0; i < timerData.length; i++) {
      double timer = timerData[i] * 3600;
      double minutter = minutterData[i] * 60;
      double sekunder = sekunderData[i];

      double totalt = timer + minutter + sekunder;
      System.out.println(totalt + "s");
    }
  }
}

/*
Oppgave 3
Skriv et program som leser inn et antall sekunder og beregner hvor mange timer, minutter og
sekunder dette er. (Hint: Bruk heltallsdivisjon.) Sett opp testdatasett og prøv ut programmet.
*/

class Oppgave3 {
  public static void main(String[] args) {
    double[] sekunderData = {64000, 32, 543, 89, 45423, 3654};

    for (double i : sekunderData) {
      double timer = i / 3600;
      double minutter = (i % 3600) / 60;
      double sekunder = i % 60;

      System.out.println(String.format("%.0f", timer) + "h " + String.format("%.0f", minutter) + "m " + String.format("%.0f", sekunder) + "s");
    }
  }
}