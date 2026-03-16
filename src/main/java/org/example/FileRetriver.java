package org.example;

import java.io.File;
import java.util.Scanner;

public class FileRetriver {
    public static File getFile() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Provide a path to your desired file");
        String line = scanner.nextLine();

        File file = new File(line);
        scanner.close();
        return file;
    }
}