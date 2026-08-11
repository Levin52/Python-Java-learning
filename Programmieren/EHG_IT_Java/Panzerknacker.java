/**
 * @(#)Panzerknacker.java
 *
 *
 * @author Sahin, Levin
 * @version 1.00 2026/3/12
 */

import java.util.Scanner;

public class Panzerknacker {

    public static void main (String[] args) {
     
     // benoetigte Variablen deklarieren und initialisieren
     Scanner sc;
     int anzahl = 0;
     int zahl = 0;
     int versuche = 0;
     int richtig = 0;
     boolean zahl_richtig = false;
     boolean erfolg = false;
     
     // Datenfelder deklarieren
     int[] safe;
     
     // Scanner-Objekt erzeugen
     sc = new Scanner(System.in);
     
     // Eingabe
     System.out.print("Bitte geben Sie die Anzahl der Drehzylinder ein: ");
     anzahl = sc.nextInt();
     
     // Datenfeld erzeugen
     safe = new int[anzahl];
     
     // Verarbeitung
     System.out.println("------------------------------------------------");
     
     // 1. Datenfeld initialisieren
     for(int i = 0; i <= safe.length-1; i++){
      safe[i] = (int)(Math.random()*4+1);
     }
     
     // 2. Kontrolle: Datenfeldinhalte ausgeben
     for(int i = 0; i <= safe.length-1; i++){
      System.out.print(safe[i]);
     }
     
     // 3. Wiederholung(Schleife mit Eintrittsbedingung)fuer die Versuche
     while(erfolg == false && versuche < 10){
      versuche = versuche+1;
      System.out.println("\nVersuche Nr. " + versuche + ": Geben Sie " + anzahl + " Zahlen (1-4) ein. ");
      
      richtig = 0;
      for(int i = 0; i <= safe.length-1; i++){
       zahl = sc.nextInt();
       if(zahl == safe[i]){
        richtig = richtig + 1;
       }
      }
      
      if(richtig == safe.length){
       erfolg = true;
       System.out.println("Sie haben das Geld erfolgreich gestohlen! Super gemacht!");
      }
      else{
       if(versuche == 10){
         System.out.println("Leider falsch geraten. Die Polizei hat sie verhaftet :(");
       }
       else{
         System.out.println("Leider falsch geraten. Versuchen Sie es erneut.");
       }
      }
     }
     
     // Scanner-Objekt schliessen
     sc.close();
     
     // Programm beenden
     System.out.println("-------------------------------------------------------------");
     System.out.println("Das Programm \"Panzerknacker\" wird beendet. Auf Wiedersehen!");
    } 
}