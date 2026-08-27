package service;

import java.util.Scanner;

public class Utils {
    public static String getUserInput(String displayMessage) {
        System.out.println(displayMessage);
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }
}
