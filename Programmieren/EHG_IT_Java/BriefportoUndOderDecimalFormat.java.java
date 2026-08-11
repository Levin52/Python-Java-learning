/**
 * @(#)BriefportoUndOderDecimalFormat.java
 *
 *
 * @author Sahin, Levin
 * @version 1.00 2025/11/12
 */

import java.util.Scanner;

public class BriefportoUndOderDecimalFormat {

    public static void main(Strings[] args) {
     
     // benoetigte Variablen deklarieren und initialisieren 
     int gewicht = 0;
     int laenge = 0;
     int breite = 0;
     int hoehe = 0;
     double porto = 0.00;
     Scanner tastatur;
      
     // Scanner-Objekt erzeugen
     tastatur = new.Scanner(System.in); 
     
     // Eingabe
     System.out.println("Bitte geben Sie Gewicht ein: ");
     gewicht = tastatur.nextInt();
     
     System.out.println("Bitte geben Sie Hoehe an: ");
     hoehe = tastatur.nextInt();
     
     System.out.println("Bitte geben Sie Laenge an: ");
     laenge = tastatur.nextInt();
     
     System.out.println("Bitte geben Sie Breite an: ");
     breite = tastatur.nextInt();
     
     // Verarbeitung und Ausgabe
     if(gewicht <= 20 && laenge <= 5 && breite <= 125 && hoehe <= 10){
      if(gewicht <= 20 && hoehe <= 5){
       porto = 0.85;
       System.out.println("Standartbrief (0,85 EUR)");
      }
      else{
       porto = 1.00;
       System.out.println("Kompaktbrief (1,00 EUR)");
      }
     else{
      if(gewicht <= 500 && hoehe >= 20){
       porto = 1.60;
       system.out.println("Groﬂbrief (1,60 EUR)");
      }
      else{
       porto = 2.75;
       System.out.println("Maxibrief (2,75 EUR)")
      }
     }
     
     }
     
     
    }
    
    
}