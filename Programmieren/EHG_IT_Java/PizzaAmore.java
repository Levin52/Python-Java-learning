// Sahin Levin

import java.util.Scanner;

public class PizzaAmore{
    
    public static void main(Strings[] args){

        // benoetigte Variablen deklarieren und initialisieren
        int menue = 0;
        Scanner tastatur;  
        
        // Scanner-Objekt erzeugen
        tastatur = new.Scanner(System.in);
        Scanner tastatur;

        // Eingabe
        System.out.println("--------------------------------");
        System.out.println("            Tageskarte          ");
        System.out.println("--------------------------------");
        System.out.println("11  Bruscheta");
        System.out.println("32  Bolognese");
        System.out.println("83  Lasagne al Forno");
        System.out.println("170 Pizza Calabrese Diavolo");
        System.out.println("Bitte Menuenummer eingeben: ");
        menue = tastatur.nextInt();

        // Ausgabe und Verarbeitung
        switch(menue) {
            case11:
                System.out.println("11  Bruscheta");
                break;
            case32:
                System.out.println("32  Bolognese");
                break;
            case83:
                System.out.println("83  Lasagne al Forno");
                break;
            case170:
                System.out.println("170 Pizza Calabrese Diavolo");
                break;
            default:
                System.out.println("Falsche Auswahl oder nicht verfügbar!");
                break;
        }
        
        // Programm beenden
        // Scanner-Objekt schliessen
        tastatur.close();
        System.out.println("Das Programm \"PizzaAmore\"(Mehrfachauswahl) wird beendet. Auf Wiedersehen.");
   }
}