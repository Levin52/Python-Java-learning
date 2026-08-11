/**
 * @(#)ZahlensystemeHex1.java
 *
 *
 * @author Sahin, Levin
 * @version 1.00 2025/12/10
 */

import java.util.Scanner;

public class ZahlensystemeHex1 {

    public static void main (String[] args) {
    
     // benoetigte Variablen deklarieren und initialisieren
     Scanner tastatur;
     int dezimal = 0;
     String hexadezimal = "";
     
     //Scanner-Objekt erzeugen
     tastatur = new Scanner(System.in);
     
     // Eingabe
     System.out.println("Bitte geben Sie eine Dezimalzahl ein: ");
     dezimal = tastatur.nextInt();
     
     // Verarbeitung und Ausgabe
     if(dezimal <= 9 && dezimal >= 0){
      System.out.println("Ihre Dezimalzahl ist: " + dezimal + ".");
     }
     
     else{
      switch(dezimal) {
       case 10:
        hexadezimal = "A";
        break;
       
       case 11:
        hexadezimal = "B";
        break;
        
       case 12:
        hexadezimal = "C";
        break;
        
       case 13:
        hexadezimal = "D";
        break;
        
       case 14:
        hexadezimal = "E";
        break;
       
       case 15:
        hexadezimal = "F";
        break;
       
       default:
        hexadezimal = "nicht im Zahlenbereich Verfügbar! Zahlenbereich: \"0, 1, 2, 3, 4, 5, 6, 7, 8, 9, A(10), B(11), C(12), D(13), E(14), F(15)\"";
        break;
      }
     
      System.out.println("Ihre Hexadezimalzahl ist " + hexadezimal + ".");
     }
     
     // Programm beenden
     
     // Scanner-Objekt schließen
     tastatur.close();
     System.out.println("Das Programm \"ZahlensystemeHex1\" wird beendet. Auf Wiedersehen!");
    }  
}