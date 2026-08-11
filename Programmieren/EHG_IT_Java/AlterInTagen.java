// Eingabe ueber die Tastatur
// Name: Sahin, Levin

import java.util.Scanner;

public class AlterInTagen {
 
   public static void main (String[] args) {
  
    // benoetigt Variablen deklarieren und initialisieren                             
    Scanner tastatur;
    int Zahl;
    String Name;  
     
    // benoetigt Variablen initialisieren 
    Zahl = 0;   
    Name = "";                    
    
    // Scanner-Objekt erzeugen                 
    tastatur = new Scanner(System.in);           
  
    // Eingabe
    System.out.print("Bitte Name eingeben: ");   
    Name = tastatur.next();                     
    System.out.print("Bitte Alter Angeben: ");   
    Zahl = tastatur.nextInt();                
    
    // Verarbeitung und Ausgabe                 
    System.out.println("Hallo " + Name + " :D ! ");                                    
    System.out.println("Du bist " + Zahl*365 + " Tage alt :). ");                          

     // Programm beenden
    tastatur.close();                                                   
    System.out.print("War schon mit dir, "+ Name +", Tschüss ;)!");     
  }   
}