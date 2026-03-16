package org.example;

import java.io.*;
import java.util.ArrayList;

public class TXTParser extends Parser{
    @Override
    public Mission parse(File file) throws IOException {

        BufferedReader BR = new BufferedReader(new FileReader(file));

        String currentString = BR.readLine();

        String missionId = "";
        String date = "";
        String location = "";
        String outcome = "";
        int damageCost = 0;

        while (!currentString.isBlank())
        {
            int separator = currentString.indexOf(':')+2;

            switch (currentString.substring(0, currentString.indexOf(':')))
            {
                case "missionId":
                    missionId = currentString.substring(separator);
                    System.out.println(missionId);
                    break;
                case "date":
                    date = currentString.substring(separator);
                    System.out.println(date);
                    break;
                case "location":
                    location = currentString.substring(separator);
                    System.out.println(location);
                    break;
                case "outcome":
                    outcome = currentString.substring(separator);
                    System.out.println(outcome);
                    break;
                case "damageCost":
                    damageCost = Integer.parseInt(currentString.substring(separator));
                    System.out.println(damageCost);
                    break;
            }
            currentString = BR.readLine();
        }

        Curse curse = new Curse();
        curse.name = BR.readLine().substring(12);
        curse.threatLevel = BR.readLine().substring(19);
        currentString = BR.readLine();

        System.out.println(curse);

        ArrayList<Sorcerer> sorcerers = new ArrayList<>();

        System.out.println("ОТСЕЧКА");

        while (currentString.startsWith("sorcerer") || sorcerers.isEmpty())
        {
            Sorcerer sorcerer = new Sorcerer();
            currentString = BR.readLine();
            sorcerer.name = currentString.substring(currentString.indexOf(':')+2);
            currentString = BR.readLine();
            sorcerer.rank = currentString.substring(currentString.indexOf(':')+2);
            currentString = BR.readLine();
            sorcerers.add(sorcerer);
            System.out.println(currentString);
        }

        System.out.println(sorcerers);

        ArrayList<Technique> techniques = new ArrayList<>();

        Mission value = new Mission();

        value.missionId = missionId;
        value.date = date;
        value.location = location;
        value.outcome = outcome;
        value.damageCost = damageCost;
        value.curse = curse;
        value.sorcerers = sorcerers;
        value.techniques = techniques;

        return value;
    }
}
