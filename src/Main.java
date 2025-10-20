// Main.java
import java.util.Scanner;

public class Main {

    // methode om optelling uit te voeren
    public static double add(double a, double b) {
        return a + b;
    }

    // methode om aftrekking uit te voeren
    public static double subtract(double a, double b) {
        return a - b;
    }

    // methode om vermenigvuldigen uit te voeren
    public static double multiply(double a, double b) {
        return a * b;
    }

    // methode om delen uit te voeren (met foutafhandeling)
    public static double divide(double a, double b) throws IllegalArgumentException {
        if (b == 0) {
            throw new IllegalArgumentException("Delen door nul is niet toegestaan.");
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Console Rekenmachine ===");

        while (true) {
            try {
                System.out.print("Voer eerste getal in (of 'q' om te stoppen): ");
                String input = scanner.nextLine().trim();
                if (input.equalsIgnoreCase("q")) break;

                double num1 = Double.parseDouble(input);

                System.out.print("Kies operatie (+, -, *, /): ");
                String op = scanner.nextLine().trim();

                System.out.print("Voer tweede getal in: ");
                double num2 = Double.parseDouble(scanner.nextLine().trim());

                double result;
                switch (op) {
                    case "+":
                        result = add(num1, num2);
                        break;
                    case "-":
                        result = subtract(num1, num2);
                        break;
                    case "*":
                        result = multiply(num1, num2);
                        break;
                    case "/":
                        result = divide(num1, num2);
                        break;
                    default:
                        System.out.println("Onbekende operatie. Probeer opnieuw.");
                        continue;
                }

                System.out.println("Resultaat: " + result);
            } catch (NumberFormatException e) {
                System.out.println("Ongeldige invoer. Gebruik getallen (bijv. 12.5).");
            } catch (IllegalArgumentException e) {
                System.out.println("Fout: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Er ging iets mis: " + e.getMessage());
            }
            System.out.println(); // lege regel voor overzicht
        }

        System.out.println("Programma afgesloten. Tot ziens!");
        scanner.close();
    }
}
