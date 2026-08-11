/**
 * @(#)Terminkalender1Dim.java
 *
 * @author Sahin, Levin
 * @version 1.00 2026/2/25
 */

import java.util.Scanner;

public class Terminkalender1Dim {

    public static void main(String[] args) {

        // benoetigte Variablen deklarieren und initialisieren
        String[] tage = new String[7];
        Scanner sc = new Scanner(System.in);
        int auswahl = 0;
        
        // Eingabe
        do { 
         System.out.println("Bitte waehlen Sie:");
         System.out.println("1 - Terminkalender befuellen (komplett)");
         System.out.println("2 - Terminkalender-Eintraege ausgeben (komplett)");
         System.out.println("3 - Terminkalender-Programm beenden");

         auswahl = sc.nextInt();
         sc.nextLine();
            
         // Ausgabe und Verarbeitung
         switch (auswahl) {
           case 1:   
             for (int i = 0; i < tage.length; i++) {
               System.out.println("Bitte Termin fuer Tag " + (i + 1) + " eingeben:");
               tage[i] = sc.nextLine();
             }
               break;

           case 2:
             System.out.println("Ihre Termine:");
             for (int i = 0; i < tage.length; i++) {
              System.out.println("Tag " + (i + 1) + ": " + tage[i]);
             }
             break;

            case 3:
             // Programm beenden
             System.out.println("Das Programm wird beendet. Auf Wiedersehen!");
             break;

            default:
              System.out.println("Ungueltige Eingabe!");
         }
        }while (auswahl != 3);

        // Scanner-Objekt schlieSSen
        sc.close();
    }
}