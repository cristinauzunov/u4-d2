package Es3;

import java.util.Scanner;

public class Es3 {

     static void main() {
        Scanner scanner = new Scanner(System.in);
        String input = "";

        while (!input.equals(":q")) {
            System.out.println("Inserisci una stringa (oppure :q per uscire):");
            input = scanner.nextLine();

            if (!input.equals(":q")) {
                String[] caratteri = input.split(",");
                for (String c : caratteri) {
                    System.out.println(c);
                }
            }
        }

        System.out.println("Programma terminato.");
        scanner.close();
    }
}