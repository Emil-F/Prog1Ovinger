package Oving2.src;

/*
Oppgave 2
Lag et program som hjelper oss i forhold til følgende problemstilling: Kjøttdeig av merke A
koster kr 35,90 for 450 gram, mens kjøttdeig av merke B koster kr 39,50 for 500 gram.
Hvilket merke er billigst?
 */

public class Oppgave2 {
  public static void main(String[] args) {
    double kiloPrisMerkeA = (35.90 / 450) * 1000; // 450 gram
    double kiloPrisMerkeB = (39.50 / 500) * 1000; // 500 gram

    System.out.println("Kilopris: Merke A = " + String.format("%.2f", kiloPrisMerkeA) + " | Merke B = " + String.format("%.2f", kiloPrisMerkeB));
    if (kiloPrisMerkeA < kiloPrisMerkeB) {System.out.println("Merke A er billigere enn merke B");}
    else {System.out.println("Merke B er billigere enn merke A");}
  }
}
