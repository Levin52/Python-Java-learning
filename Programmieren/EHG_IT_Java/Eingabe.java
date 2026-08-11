// Eingabe ueber die Tastatur
// Name: Sahin, Levin

import java.util.Scanner;

public class Eingabe {
 
   public static void main (String[] args) {
  
    // benoetigt Variablen deklarieren und initialisieren
    int eingabe = 0;                             // Variable fuer den Eingabewert(mit Wert-Zuweisung)
    Scanner tastatur;
    int Zahl = 0;
    String Name = "";                            // Objekt der Klasse Scanner deklarieren
    
    // Scanner-Objekt erzeugen                 
    tastatur = new Scanner(System.in);           // Objekt der Klasse scanner erzeugen
  
    // Eingabe
    System.out.print("Bitte Name eingeben: ");   // Textausgabe (hier: als Eingabeaufforderung)
    Name = tastatur.next();                      // Tastatureingabe
    
    System.out.print("Bitte Alter Angeben: ");
    eingabe = tastatur.nextInt();
    
    System.out.print("Bitte Zahl Angeben: ");
    Zahl = tastatur.nextInt();
    
    // Verarbeitung und Ausgabe                 
    System.out.print("Eingabe = ");               // Textausgabe
    System.out.println(eingabe);                  // Ausgabe des Wetes der Variablen "eingabe"
    System.out.print("Alter = ");
    System.out.println(Zahl);
    System.out.print("Name = ");
    System.out.println(Name);
    
    // Programm beenden
    tastatur.close();                            // Scanner-Objekt schließen
    System.out.print("Das Programm ist beendet. Auf Wiedersehen ");
  }   
}