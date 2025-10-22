import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        menu();
    }

    static void menu() {
        while (true) {
            System.out.println("\n=== Zestaw 4 ===");
            System.out.println("1. Ile razy występuje ostatni znak w ciągu");
            System.out.println("2. Odwrócenie ciągu znaków");
            System.out.println("3. Sprawdzenie, czy ciąg jest palindromem");
            System.out.println("4. Suma cyfr w tekście");
            System.out.println("5. Sprawdzenie poprawności nawiasów");
            System.out.println("6. Szyfr Cezara");
            System.out.println("0. Zakończ program");
            System.out.print("Wybierz numer zadania: ");

            String wybor = scanner.nextLine();

            switch (wybor) {
                case "1" -> zad1();
                case "2" -> zad2();
                case "3" -> zad3();
                case "4" -> zad4();
                case "5" -> zad5();
                case "6" -> zad6();
                case "0" -> {
                    System.out.println("Koniec programu");
                    return;
                }
                default -> System.out.println("Niepoprawny wybór.");
            }
        }
    }

    static void zad1() {
        System.out.print("Podaj ciąg znaków: ");
        String tekst = scanner.nextLine();
        if (tekst.length() > 0) {
            char ostatni = tekst.charAt(tekst.length() - 1);
            long licznik = tekst.chars().filter(ch -> ch == ostatni).count();
            System.out.println("Ostatni znak to '" + ostatni + "', występuje " + licznik + " razy.");
        } else {
            System.out.println("Podano pusty ciąg.");
        }
    }

    static void zad2() {
        System.out.print("Podaj ciąg znaków: ");
        String tekst = scanner.nextLine();
        String odwrocony = new StringBuilder(tekst).reverse().toString();
        System.out.println("Odwrócony ciąg: " + odwrocony);
    }

    static void zad3() {
        System.out.print("Podaj ciąg znaków: ");
        String tekst = scanner.nextLine().toLowerCase().replace(" ", "");
        String odwrocony = new StringBuilder(tekst).reverse().toString();

        if (tekst.equals(odwrocony)) {
            System.out.println("Podany ciąg jest palindromem.");
        } else {
            System.out.println("Podany ciąg nie jest palindromem.");
        }
    }

    static void zad4() {
        System.out.print("Podaj tekst: ");
        String tekst = scanner.nextLine();
        int suma = 0;
        for (char c : tekst.toCharArray()) {
            if (Character.isDigit(c)) {
                suma += Character.getNumericValue(c);
            }
        }
        System.out.println("Suma cyfr w tekście: " + suma);
    }

    static void zad5() {
        System.out.print("Podaj wyrażenie arytmetyczne: ");
        String wyrazenie = scanner.nextLine();

        int licznik = 0;
        boolean poprawne = true;

        for (char c : wyrazenie.toCharArray()) {
            if (c == '(') licznik++;
            else if (c == ')') licznik--;
            if (licznik < 0) {
                poprawne = false;
                break;
            }
        }

        if (poprawne && licznik == 0)
            System.out.println("OK – nawiasy są poprawnie sparowane.");
        else
            System.out.println("Błędne sparowanie nawiasów.");
    }

    static void zad6() {
        System.out.print("Podaj łańcuch znaków do zaszyfrowania: ");
        String tekst = scanner.nextLine();
        System.out.print("Podaj przesunięcie: ");
        int n = Integer.parseInt(scanner.nextLine());

        StringBuilder zaszyfrowany = new StringBuilder();

        for (char c : tekst.toCharArray()) {
            if (c == ' ') {
                zaszyfrowany.append(' ');
            } else if (c >= 'a' && c <= 'z') {
                int nowaPozycja = (c - 'a' + n) % 26;
                if (nowaPozycja < 0) nowaPozycja += 26;
                zaszyfrowany.append((char) ('a' + nowaPozycja));
            } else {
                zaszyfrowany.append(c);
            }
        }

        System.out.println("Zaszyfrowany tekst: " + zaszyfrowany);
    }
}