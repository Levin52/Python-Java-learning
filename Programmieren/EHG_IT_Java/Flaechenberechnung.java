/**
 * @(#)Flaechenberechnung.java
 *
 *
 * @author Sahin, Levin
 * @version 1.00 2025/11/5
 */

import java.text.DecimalFormat;
import java.util.Scanner;

public class Flaechenberechnung {

    public static void main (String[] args) {
     
     // benoetigte Variablen deklarieren und initialisieren
     int figur = 0;
     double grundseite = 0.0;
     double hoehe = 0.0;
     double radius = 0.0;
     double flaeche = 0.0;
     DecimalFormat df;
     Scanner tastatur;
     
     // Scanner-Objekt erzeugen
     tastatur = new Scanner (System.in);
     df = new DecimalFormat("#0.00");
     
     // Eingabe
     System.out.println("Programm zur Flaechenberechnung von geometrischen Figuren.");
     System.out.println("Fuer welche Figur soll der Flaecheninhalt berechnet werden?");
     System.out.print("Geben sie \"1\" fuer Kreis oder \"2\" fuer Dreieck ein:");
     figur = tastatur.nextInt();
     
     // Verarbeitung
     if(figur ==1){
      System.out.print("Bitte geben Sie den Radius ein:");
      radius = tastatur.nextDouble();
      flaeche = radius * radius * 3.1415;
      System.out.println("Der Flaecheninhalt des Kreises betraegt " +  df.format(flaeche) + "cm².");
      
     }
     else{
      if(figur == 2){
       System.out.print("Bitte geben Sie die Laenge der Grundseite ein:");
       grundseite = tastatur.nextDouble();
       System.out.print("Bitte geben Sie die Hoehe ein:");
       hoehe = tastatur.nextDouble();
       flaeche = grundseite * hoehe * 0.5;
       System.out.println("Der Flaecheninhalt der Dreiecks betraegt " + df.format(flaeche) + "cm².");
       
      
      }
     
     else{
      System.out.println("Keine Ausgabe fuer diese Eingabe moeglich.");
     }
     }
     
     // Programm beenden
     // Scanner-Objekt schliessen
     tastatur.close();
     System.out.println("Das Programm \"Flaechenberechnung\" wird beendet. Auf Wiedersehen.");
    }
    
    
}