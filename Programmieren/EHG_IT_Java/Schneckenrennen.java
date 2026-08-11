/**
 * @(#)Schneckenrennen.java
 *
 *
 * @author Sahin, Levin
 * @version 1.00 2026/3/25
 */
 
import java.util.Random;
import java.util.Scanner;

public class Schneckenrennen {

    public static void main(String[] args) {

        // benoetigte Variablen deklarieren und initialisieren
        int hoehe = 6;
        boolean running = true;
        
        // Scanner-Objekt erzeugen
        Scanner tastatur = new Scanner(System.in);

        // Eingabe
        System.out.print("Bitte geben Sie die Laenge des Spielfeldes ein: ");
        int breite = tastatur.nextInt();


        // Schneckennamen
        String[] namen = {"Orange", "Blau", "Pink", "Gruen", "Gelb", "Rot\t"};
        int[] position = new int[6];

        while (running) {
            // Würfeln (0–5)
            int zug = (int) (Math.random() * 6);

            position[zug]++;
            
            for(int i = 1; i < breite * 8; i++){
              System.out.print("-");
            }
            System.out.println(" ");
            
            System.out.println("Gewuerfelt: " + namen[zug]);
            
            for(int i = 1; i < breite * 8; i++){
             System.out.print("-");
            }
            System.out.println(" ");
            
            // Tabellenkopf
            System.out.print("Start\t");
            for (int i = 1; i < breite - 1; i++) {
                System.out.print(i + "\t\t");
            }
            System.out.println("Ziel");

            // Tabelle zeichnen
            for (int i = 0; i < hoehe; i++) {
                for (int j = 0; j < breite; j++) {
                    if (j == position[i]) {
                        System.out.print(namen[i] + "\t");
                    } else {
                        System.out.print("-\t\t");
                      }
                }
                System.out.println();
            }

            // Gewinner prüfen
            if (position[zug] >= breite - 1) {
               for(int i = 1; i < breite * 8; i++){
                System.out.print("-");
               }
              System.out.println(" ");
              System.out.println("Gewonnen hat: " + namen[zug] + "!");
              running = false;
              for(int i = 1; i < breite * 8; i++){
                System.out.print("-");
               }
              System.out.println(" ");
            }
        }

        // Programm beenden
        System.out.println("das Programm wird beendet. Auf Wiedersehen!");
        
        // Scanner-Objekt schliessen
        tastatur.close();   
    }
}