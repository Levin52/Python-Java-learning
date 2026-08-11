// Bedienung mit der Tastatur
// Name: Sahin, Levin


import java.util.Scanner;
public class Note {

    public static void main (String[] abs) {
    
        // Benoetigte Variablen deklarieren und initialisieren
        int note = 0;
        Scanner tastatur;
        
        // Scanne-Objekt erzeugen
        tastatur = new Scanner(System.in);
    
        // Eingabe
        System.out.println("Bitte geben Sie eine Note zwischen 1 und 6 ein: ");
        note = tastatur.nextInt();
        
        // Verarbeitung
        if(note <= 6 && note >=1) {
            if(note <= 3){
                System.out.println();
                System.out.println("\nWeiter so!\n");
            }
            else{
                System.out.println();
                System.out.println("\nSie sollten etwas mehr fuer die Schule tun!\n");
            }
        }
        else {
            System.out.println("Falsche Eingabe.");
        }
        // Programm beenden
        System.out.println("Das Programm \"Notenberechnung\" wurde beendet. Auf Wiedersehen!");
        }
    
    
}