
/**
 * @(#)CounterSilvesterWhile.java
 *
 *
 * @author levinsahin
 * @version 1.00 2025/12/17
 */

import java.util.Scanner;

public class CounterSilvesterWhile {

    public static void main (String[] args) {

        // benoetigte Variablen deklarieren und initialisieren
        Scanner tastatur;
        int sekunden = 0;

        // Scanner-Objekt erzeugen
        tastatur = new Scanner(System.in);

        // Ausgabe 
        System.out.println("Bitte geben Sie die Anzahl der verbleibenden Sekunden bis Silvester ein: ");
        sekunden = tastatur.nextInt();
        
        // Eingabe
        System.out.print("-------------------------------------------------------------------------");
        System.out.print("                        Der Countdown laeuft.                            ");
        

        System.out.println("-------------------------------------------------------------------------");
        while(sekunden > 0) {
            sekunden = sekunden - 1;
            if (sekunden == 0) {
                System.out.println("Raketen Knallen!");
            }
            else {
                System.out.println("Noch " + sekunden + " uebrig!");
            }
        } 
        
        // Ausgabe
        System.out.println("-------------------------------------");
        System.out.println("         Happy New Year!             ");
        System.out.println("-------------------------------------");

        // Programm beenden
        // Scanner-Objekt schliesse
        System.out.println("Das Programm \"Silvester-Countdown(while-Schleife)\"wird beendet. Auf Wiedersehen.");
    }
}