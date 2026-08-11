/**
 * @(#)FuehrerscheinA1.java
 *
 *
 * Name: Sahin, Levin 
 * @version 1.00 2025/10/22
 */

import java.util.Scanner;
public class FuehrerscheinA1 {

    public static void main (String [] abs) {
     
     // benoetigte Variablen deklarieren und initialisieren.
     Scanner tastatur;
     int alter = 0;
     
     // Scanner-Objekt erzeugen.
     tastatur = new Scanner(System.in);
     
     // Eingabe
     System.out.print("Bitte geben Sie ihr Alter ein: ");
     alter = tastatur.nextInt();
     System.out.println("--------");
     System.out.println("Fuehrerschein A1");
     System.out.println("-------- ");
     
     // Verarbeitung und Ausgabe
     if(alter >= 16) {
      System.out.println("Fuehrerschein A1 möglich!");
       }
     else {
      System.out.println("Fuehrerschein A1 nicht möglich!"); 
       
       }
       System.out.println();
     
     // Programm beenden
     System.out.println("Das Programm \"Fuehrerschein A1\" wird beendet. Auf Wiedersehen!");
     
     
     // Scanner-Objekt schließen
     tastatur.close();
    }
    
    
}