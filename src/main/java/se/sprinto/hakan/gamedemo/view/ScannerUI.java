package se.sprinto.hakan.gamedemo.view;

import java.util.Scanner;

public class ScannerUI implements UI {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public String prompt(String message) {
        System.out.println(message);
        return scanner.nextLine();
    }
}
