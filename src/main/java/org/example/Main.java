package org.example;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {

//        JSONParser JP = new JSONParser();
//        XMLParser XML = new XMLParser();
//        TXTParser TXT = new TXTParser();

        Mission mission1 = Parser.RunParse(FileRetriver.getFile());
        Printer.print(mission1);
    }
}