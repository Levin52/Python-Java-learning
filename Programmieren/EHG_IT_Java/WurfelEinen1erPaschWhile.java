/**
 * @(#)WurfelEinen1erPaschWhile.java
 *
 *
 * @author levinsahin
 * @version 1.00 2025/12/17
 */

import java.util.Scanner;
import java.util.Random;

public class WurfelEinen1erPaschWhile {

    public static void main (String[] args){
        
        // benoetigte Variablen deklarieren und initialisieren
        int wurf1 = 0; 
        int wurf2 = 0;
        int versuche = 0;
        int zufallszahl = 0;

        // Scanner-Objekt erzeugen
        Random zahl = new Random();
        
        // Eingabe
        zufallszahl = (int)(Math.random()*6+1);

        // Ausgabe
        while (wurf1 != 1 && wurf2 != 1) {
            versuche = versuche + 1;
            wurf1 = zahl.nextInt(6) + 1;
            wurf2 = zahl.nextInt(6) + 1;
            System.out.println("Wurf " + versuche + ": Wuerfel 1 = " + wurf1 + ", Wuerfel 2 = " + wurf2);
        }
        
        System.out.println("Glueckwunsch, Sie haben ein 1er Pasch gewuerfelt!");
        System.out.println("Ihre Versuche wahren " + versuche + "!");

        // Programm beenden
        // Scanner-Objekt schliessen
        System.out.println("Das Programm wird beendet. Auf Wiedersehen!");
    }
}