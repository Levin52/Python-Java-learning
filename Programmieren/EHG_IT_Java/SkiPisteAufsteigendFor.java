/**
 * @(#)SkiPisteAufsteigendFor.java
 *
 *
 * @author: Sahin, Levin
 * @version 1.00 2026/1/21
 */

import java.util.Scanner;

public class SkiPisteAufsteigendFor {
    public static void main (String[] args) {

        // benoetigte Variablen deklarieren und initialisieren
        Scanner tastatur;
        int hoehe = 0;

        // Scanner-Objekt erzeugen
        tastatur = new Scanner(System.in);

        // Eingabe
        System.out.print("Bitte geben Sie die Hoehe ein: ");
        hoehe = tastatur.nextInt();

        // Verarbeitung und Ausgabe
        for(int i = 0; i <= hoehe -1; i++){
            for(int j = 0; j <= hoehe -i-1; j++){
                System.out.print(" ");
            }
            for(int k = 0; k <= i; k++){
                System.out.print("X");
            }
            System.out.println(" ");
        }

        // Scanner-Objekt schliessen
        // Programm beenden
        tastatur.close();
        System.out.println("Das Programm wird beendet. Auf Wiedersehen!");
    }
}