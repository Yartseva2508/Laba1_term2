package org.example;


public class Main {
    public static void main(String[] args) {
        Mission mission1 = AutoParse.RunParse(FileRetriver.getFile());
        Printer.print(mission1);
    }
}