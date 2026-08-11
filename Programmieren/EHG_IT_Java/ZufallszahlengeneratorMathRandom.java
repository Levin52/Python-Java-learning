
// Name: Sahin, Levin

import java.util.Scanner;
import java.util.Random;

public class ZufallszahlengeneratorMathRandom19 {

    public static void main (String[] args) {

        // benoetigte Variablen deklarieren und initialisieren
        double kommazahl = 1.978;
        int zahl = 0;
        Scanner tastatur = new Scanner(System.in);
        
        // Verarbeitung uns Ausgabe
        zahl = (int)(Math.random()*4+1);
        kommazahl = (double)(Math.random()*4+1);

        System.out.println("Die Zufallskommazahl ist " + kommazahl + ".");
        System.out.println("Die Zufallszahl ist " + zahl + ".");

        // Scanner-Objekt schliessen
        tastatur.close();

        // Programm beenden
        System.out.println("Das Programm wird beendet. Auf Wiedersehen!");

    }
}