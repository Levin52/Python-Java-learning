/**
 * @(#)MuenzenwurfSimulator.java
 *
 *
 * @author Sahin, Levin
 * @version 1.00 2026/4/22
 */

import java.util.Scanner;
import java.util.Random;

public class MuenzenwurfSimulator {

    public static void main (String[] args) {
     
     // benoetigte Variablen deklarieren und initialiseren
     char wahl = ' ';
     String ergebnis = "";
     Scanner sc;
     
     // Scanner-Objekt erzeugen
     sc = new Scanner(System.in);
     
     // Hauptschleife
     do {
       // Operation: Menue auswaehlen
       System.out.println(" ");
       System.out.println(" ");
       System.out.println("----------- MENUE -----------");
       System.out.println("[d] - Muenzwurf durchfuehren");
       System.out.println("[e] - Ergebnis anzeigen");
       System.out.println("[v] - Auswahlmenue verlassen");
       System.out.println("-----------------------------");
       System.out.print("Ihre Wahl: ");
       
       // Eingabe
       wahl = sc.next().charAt(0);
       
       // Fallunterscheidung (Verarbeitung)
       if(wahl == 'd'){
        if(Math.random() < 0.5){
         ergebnis = "Kopf";
        }
        else{
         ergebnis = "Zahl";
        }
        System.out.println("----------------------");
        System.out.println("Muenze wurde geworfen!");
       }
       else if(wahl == 'e'){
         if(ergebnis.equals("")){
          System.out.println("Fehler: Es wurde noch nicht geworfen!");
         }
         else{
          System.out.println("------------------------------------");
          System.out.println("Das letzte Ergebnis war: " + ergebnis + "!");
          System.out.println("------------------------------------");
         }
       }
       else if(wahl == 'v'){
         System.out.println(" ");
         System.out.println("Programm wird beendet...");
       }
       else{
         System.out.println(" ");
         System.out.println("Ungueltige Eingabe, bitte erneut versuchen.");
       }
       
     } while(wahl != 'v');
       
       // Programm beenden
       System.out.println("Das Programm wird beendet. Auf Wiedersehen!");
       
       // Scanner-Objekt schliessen
       sc.close();
    }
}