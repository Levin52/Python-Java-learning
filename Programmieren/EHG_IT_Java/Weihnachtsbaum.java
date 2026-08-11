/**
 * @(#)Weihnachtsbaum.java
 *
 *
 * @author Sahin, Levin
 * @version 1.00 2026/2/4
 */

import java.util.Scanner;

public class Weihnachtsbaum {

    public static void main (String[] args) {
     
      // benoetigte Variablen deklarieren und initialisieren
      Scanner tastatur;
      int hoehe = 0;

      // Scanner-Objekt erzeugen
      tastatur = new Scanner(System.in);
      
      //Eingabe
      System.out.print("Bitte geben Sie die Hoehe ein: "); 
      hoehe = tastatur.nextInt();


      // Verarbeitung und Ausgabe
      System.out.println("--------------------------------------------------------------------------------------------------------");

      for(int st = 0; st < hoehe -1; st++){
          System.out.print(" ");
      }
      System.out.println("*");

      for(int i = 0; i < hoehe; i++){

      // Leerzeichen links
      for(int j = 0; j < hoehe - i - 1; j++){
          System.out.print(" ");
      }

      // Baumzeile
      for(int x = 0; x < 2 * i + 1; x++){
          if(x == 0 || x == 2 * i){
              System.out.print("i"); // Kerze außen
          }else {
             System.out.print("X");
           }
      }
      System.out.println();
      }

      // Stamm
      for(int o = 0; o < hoehe - 1; o++){
          System.out.print(" ");
      }
      System.out.println("|");

      System.out.println("---------------------------------------------------------------------------------------------------------");

      // Scanner-Objekt schliessen
      // Programm beenden
      tastatur.close();
      System.out.println("Das Programm wird beendet. Auf Wiedersehen!");
    }
}