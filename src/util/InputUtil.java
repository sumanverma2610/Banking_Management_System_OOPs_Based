package util;

import java.util.Scanner;

public class InputUtil {

    private static Scanner sc = new Scanner(System.in);

    // Get Integer Input
    public static int getInt(String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input! Enter a number: ");
            sc.next(); // discard wrong input
        }
        return sc.nextInt();
    }

    // Get Double Input
    public static double getDouble(String message) {
        System.out.print(message);
        while (!sc.hasNextDouble()) {
            System.out.print("Invalid input! Enter a valid amount: ");
            sc.nextDouble();
        }
        return sc.nextDouble();
    }

    // Get String Input
    public static String getString(String message) {
        System.out.print(message);
        sc.nextLine(); // clear buffer
        return sc.nextLine();
    }
}