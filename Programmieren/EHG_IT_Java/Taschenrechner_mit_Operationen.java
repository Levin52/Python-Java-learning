/**
 * @(#)Taschenrechner_mit_Operationen.java
 *
 *
 * @author: Sahin, Levin 
 * @version 1.00 2026/6/17
 */

import java.text.DecimalFormat;
import java.util.Scanner;

public class Taschenrechner_mit_Operationen {

    public static void main (String[] args) {
     
     // Hauptprogramm (main)
     // benoetigte Variablen deklarieren und initialisieren
     int zahl1 = 0;
     int zahl2 = 0;
     int ergebnis = 0;
     double ergebnis_double = 0.0;
     char auswahl = 'c';
     Boolean check = true;
     Scanner sc;
     DecimalFormat df;
     
     // Scanner-Objekt erzeugen
     sc = new Scanner(System.in);
     // DecimalFormat_objekt erzeugen
     df = new DecimalFormat("0.00");
     
     // Eingabe
     System.out.println("Bitte geben Sie einen Wert fuer die Variable \"zahl1\" ein: ");
     zahl1 = sc.nextInt();
     System.out.println("Bitte geben Sie einen Wert fuer die Variable \"zahl2\" ein: ");
     zahl2 = sc.nextInt();
     
     // Verarbeitung
     // Auswahlmenue des Taschenrechners
     do{
      System.out.println("-----------------------------------------");
      System.out.println("     Auswahlmenue (Taschenrechner)");
      System.out.println("-----------------------------------------");
      System.out.println("[a] - Addition");
      System.out.println("[s] - Subtraktion");
      System.out.println("[m] - Multiplikation");
      System.out.println("[d] - Division");
      System.out.println("[v] - Auswahlmenue verlassen");
      System.out.println("-----------------------------------------");
      System.out.println("Bitte geben Sie Ihre Auswahl ein: ");
      auswahl = sc.next().charAt(0);
      
      // Mehrfachauswahl
      switch(auswahl){
       case 'a': // Addition
        System.out.println("---------------------------------------");
        System.out.println("Addition");
        System.out.println("---------------------------------------");
        // Aufruf der Operation "add()"
        ergebnis = add(zahl1, zahl2);
        System.out.println("Das Ergebnis der Operation \"Addition\" lautet: " + ergebnis + ".");
        break;
       
       case 's': // Subtraktion
        System.out.println("---------------------------------------");
        System.out.println("Subtraktion");
        System.out.println("---------------------------------------");
        // Aufruf der Operation "subtract()"
        ergebnis = subtract(zahl1, zahl2);
        System.out.println("Das Ergeb´nis der Operation \"Subtraktion\" lautet: " + ergebnis + ".");
        break;
       
       case 'm': // Multiplikation
        System.out.println("---------------------------------------");
        System.out.println("Multiplikation");
        System.out.println("---------------------------------------");
        // Aufruf der Operation "multiply()"
        ergebnis = multiply(zahl1, zahl2);
        System.out.println("Das Ergebnis der Operation \"Multiplikation\" lautet: " + ergebnis + ".");
        break;
        
       case 'd': // Division
        System.out.println("---------------------------------------");
        System.out.println("Division");
        System.out.println("---------------------------------------");
        // Aufruf der Operation "divide()"
        ergebnis_double = divide(zahl1, zahl2);
        System.out.println("Das Ergebnis der Operation \"Division\" lautet: " + ergebnis_double + ".");
        break;
        
       case 'v': // Auswahlmenue verlassen
        check = false;
        System.out.println("Das Auswahlmenue wird nun verlassen.");
        break;
       
       default:
        System.out.println("Ungueltige Eingabe! Bitte geben Sie eine gueltige Auswahl ein.");
      }
     } while(check == true);
     System.out.println("------------------------------------------------------------------");
     
     
     // Programm beeden
     // Scanner-Objekt schliessen
     sc.close();
     System.out.println("Das Programm \"Taschenrechner (mit Operationen)\" wird beedent. Auf Wiedersehen!");
     
     // ENDE Hauptprogramm (main)
    }
    
    // Implementierung der verwendetet Operationen
    
    // Operatin "add(zahl1, zahl2)
    public static int add(int zahl1, int zahl2){
     int result = 0;
     result = zahl1 +zahl2;
     return result;
    }
    
    // Operation "subtract(zahl1, zahl2)"
    public static int subtract(int zahl1, int zahl2){
     int result = 0;
     result = zahl1 - zahl2;
     return result;
    }
    
    // Operation "multiply(zahl1, zahl2)"
    public static int multiply(int zahl1, int zahl2){
     int result = 0;
     result = zahl1 * zahl2;
     return result;
    }
    
    // Operation "divide(zahl1, zahl2)"
    public static double divide(int zahl1, int zahl2){
     double result_double = 0.0;
     if(zahl2 == 0){
      result_double = 0.0;
     }
     else{
      result_double =  (double)zahl1 / (double)zahl2;
     }
     return result_double;
    }
}