/**
 * @(#)Array.java
 *
 *
 * @author: Sahin, Levin
 * @version 1.00 2026/1/21
 */

import java.util.Scanner;
import java.util.Random;

public class Array{

    public static void main(String[] args) {

        // Benoetigte Variablen deklarieren und initialisieren
        int[] noten = new int[10];
        int summe = 0;
        double durschnitt = 0.0;
        Random wuerfel = new Random();

        // Verarbeitung und Ausgabe
        for(int i = 0; i < noten.length; i++) {
            noten[i] = wuerfel.nextInt(6) + 1;
            System.out.println("Note " + (i + 1 ) + ":" + summe + ".");
            summe += noten[i];
        }
        durschnitt = summe / noten.length;
        System.out.println("Ihr Durschnitt ist " + durschnitt + ".");

        // Programm beenden
        // Scanner-Objekt schliessen
        System.out.println("Das Programm \"Array\" wird beendet. Auf Wiedersehen!");
    }
}