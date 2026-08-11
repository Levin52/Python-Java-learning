import java.util.Scanner;

public class DasErste {
    
    public static void main (String[] args){


        // benotigte Variablen deklarieren und Initialisieren
        int eingabe1 = 0;
        int eingabe2 = 0;
        int ausgabe = 0;
        Scanner sc;

        // Scanner-Objekt erzeugen
        sc = new Scanner(System.in);

        // Eingabe
        System.out.println("Bitte geben Sie Ihre erste Zahl ein: ");
        eingabe1 = sc.nextInt();

        System.out.println("Bitte geben Sie Ihre zweite Zahl ein: ");
        eingabe2 = sc.nextInt();

        // Verarbeitung und Ausgabe
        if(eingabe1 <= eingabe2) {
            ausgabe = eingabe2 - eingabe1;
            System.out.println("Die Zahl ist der Zweiten Eingabe und ist um den Wert "+ ausgabe + " größer.");
        }
        else{
            ausgabe = eingabe1 - eingabe2;
            System.out.println("Die Zahl ist der Erste Eingabe und ist um den Wert "+ ausgabe + " kleiner.");
        } 

        // Scanner-Objekt schliessen
        sc.close();

        // Programm beeden
        System.out.println("Ich gehe jetzt, Byeeee");

    }
}