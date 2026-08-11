// Eingabe ueber die Tastatur
// Name: Sahin, Levin

import java.util.Scanner;

public class Lebenslauf {
    public static void main(String[] args) throws InterruptedException {
        Scanner input = new Scanner(System.in);

        System.out.println("Willkommen beim ultimativen Lebenslauf-Generator ??");
        System.out.println("Bitte gib deine Daten ein:");

        System.out.print("Name: ");
        String name = input.nextLine();

        System.out.print("Alter: ");
        String alter = input.nextLine();

        System.out.print("Klasse: ");
        String klasse = input.nextLine();

        System.out.print("Schule: ");
        String schule = input.nextLine();

        System.out.print("Lieblingsfach: ");
        String fach = input.nextLine();

        System.out.print("Hobbys: ");
        String hobbys = input.nextLine();

        System.out.print("Zukunftsberuf: ");
        String beruf = input.nextLine();

        System.out.print("Charaktereigenschaften: ");
        String charakter = input.nextLine();

        System.out.print("Besonderheiten: ");
        String besonderheiten = input.nextLine();

        System.out.println("\nAnalysiere Daten...");
        Thread.sleep(3000);
        System.out.println("Ueberlege...");
        Thread.sleep(3000);
        System.out.println("Generiere perfekten Lebenslauf...");
        Thread.sleep(4000);
        System.out.println("Fast fertig...");
        Thread.sleep(2000);

        System.out.println("Willkommen beim ultimativen Lebenslauf-Generator!");
        System.out.println("=============================");
        System.out.println("      LEBENSLAUF");
        System.out.println("=============================");
        System.out.println("Name: " + name);
        System.out.println("Alter: " + alter + " Jahre");
        System.out.println("Klasse: " + klasse);
        System.out.println("Schule: " + schule);
        System.out.println("Lieblingsfach: " + fach);
        System.out.println("Hobbys: " + hobbys);
        System.out.println("Zukunftsberuf: " + beruf);
        System.out.println("Charakter: " + charakter);
        System.out.println("Besonderheiten: " + besonderheiten);
        System.out.println();
        System.out.println("Fazit: " + name + " ist eine engagierte, zielstrebige und einzigartige Person,");
        System.out.println("die mit " + alter + " Jahren bereits weiss, wohin sie im Leben will. :)");
        System.out.println();
        System.out.println("Lebenslauf erfolgreich generiert!");


        input.close();
    }
}
