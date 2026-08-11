/**
 * @(#)Panzerknacker.java
 *
 *
 * @author Sahin, Levin
 * @version 1.00 2026/3/12
 */

import java.util.Scanner;
import java.util.Random;

public class PanzerknackermitBuchstaben {

    public static void main (String[] args) {
     
     // benoetigte Variablen deklarieren und initialisieren
     Scanner sc;
     int anzahl = 0;
     int versuche = 0;
     int richtig = 0;
     boolean erfolg = false;
     
     // Datenfelder deklarieren
     char[] safe;
     
     // Scanner-Objekt erzeugen
     sc = new Scanner(System.in);
     
     // Eingabe
     System.out.print("Bitte geben Sie die Anzahl der Drehzylinder ein (1-4): ");
     anzahl = sc.nextInt();
     System.out.println("-------------------------------------------------------------");
     
     if(anzahl > 4 || anzahl <= 0){
      System.out.println("Zu große Zahl oder zu kleine Zahl. Fangen Sie von vorne an!");
      sc.close();
     } 
     else {
      System.out.println("Wir fangen an, geben Sie ihr Bestes!");
      // Datenfeld erzeugen
      safe = new char[anzahl];
     
      // Verarbeitung
      System.out.println("-------------------------------------------------------------");
     
      // 1. Datenfeld initialisieren (A–D)
      for(int i = 0; i <= safe.length-1; i++) {
        safe[i] = (char)('A' + (int)(Math.random()*4));
      }
     
      // 2. Kontrolle: Datenfeldinhalte ausgeben
      for(int i = 0; i <= safe.length-1; i++) {
        System.out.print(safe[i] );
      }
     
      // 3. Wiederholung fuer die Versuche
      while(erfolg == false && versuche < 10) {
        versuche = versuche+1;
        System.out.println("\nVersuche Nr. " + versuche + " (von 10): Geben Sie " + anzahl + " Buchstaben (A-D) ein. ");
      
        richtig = 0;
        for(int i = 0; i <= safe.length-1; i++) {
          char eingabe = sc.next().charAt(0);
          if(eingabe == safe[i]) {
            richtig = richtig + 1;
          }
        }
        System.out.println("-------------------------------------------------------------");
      
        if(richtig == safe.length) {
          erfolg = true;
          System.out.println("Sie haben das Geld erfolgreich gestohlen! Super gemacht!");
        }
        else{
          if(versuche == 10) {
            System.out.println("Leider falsch geraten. Die Polizei hat sie verhaftet! :(");
          }
        else{
          System.out.println("Leider falsch geraten. Versuchen Sie es erneut.");
        }
        }
      }
     
      // Scanner-Objekt schliessen
      sc.close();
     }
     // Programm beenden
     System.out.println("-------------------------------------------------------------");
     System.out.println("Das Programm \"PanzerknackermitBuchstaben\" wird beendet. Auf Wiedersehen!");
    } 
}