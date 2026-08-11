/**
 * @(#)EingabeEinfacherDatentypen.java
 *
 *
 * @author: Sahin, Levin
 * @version 1.00 2025/11/26
 */

import java.util.Scanner;
import java.text.DecimalFormat;

public class EingabeEinfacherDatentypen {

   public static void main (String[] args) {
    
    //benoetigte Variablen deklarieren und initialisieren
    char zeichen = '!';
    String name = "";
    int zahl = 0;
    double fkz = 0.0;
    boolean richtigoderso = true;
    int alter = 0;
    char datentyp = '!';
    Scanner tastatur;
    DecimalFormat df;
    
    // Scanner-Objekt erzeugen
    tastatur = new Scanner(System.in);
    
    // Klasse DecimalFormat erzeugen und Nachkommastellen angeben
    df = new DecimalFormat("#0.00");
    
    // Eingabe
    System.out.println("------------------");
    System.out.println("---Auswahlmenue---");
    System.out.println("------------------");
    System.out.println("[a] - Ganzzahl");
    System.out.println("[b] - Fliesskommazahl");
    System.out.println("[c] - Boolean");
    System.out.println("[d] - Text");
    System.out.println("[e] - Zeichen");
    
    System.out.println("Bitte geben Sie einen Datentypen ein: ");
    datentyp = tastatur.next().charAt(0);
    
    // Verarbeitung und Ausgabe
    switch(datentyp) {
     case 'a':
      System.out.println("Bitte geben Sie ihr Alter ein: ");
      zahl = tastatur.nextInt();
      System.out.println("Sie sind " + zahl + " Jahre alt.");
      break;
     
     case 'b':
      System.out.println("Geben Sie eine Fliesskommazahl ein: ");
      fkz = tastatur.nextDouble();
      System.out.println("Ihre Zahl ist " + df.format(fkz)  + ".");
      break;
     
     case 'c':
      System.out.println("Bist du Alt?(Bitte 'true' bei ueber 18 oder 'false' bei unter 18 angeben): ");
      richtigoderso = tastatur.nextBoolean();
      System.out.println("Interessant!");
      break;
     
     case 'd':
      System.out.println("Bitte geben Sie ihren Namen ein: ");
      name = tastatur.next();
      System.out.println("Hallo "+ name + "!");
      break;
     
     case 'e':
      System.out.println("Bitte geben Sie ein Zeichen ein: ");
      zeichen = tastatur.next().charAt(0);
      System.out.println("Ihr Zeichen ist '" + zeichen + "'.");
      break;
     
     default:
      System.out.println("Diese Auswahl ist leider nicht moeglich!");
      break;
    }   
     
     // Programm beenden
     
     // Scanner-Objekt schlieﬂen
     tastatur.close(); 
     System.out.println("Das Programm wird beendet. Auf Wiedersehen!") ;
   }
}