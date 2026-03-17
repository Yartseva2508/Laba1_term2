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
        String comment = null;

        while (!currentString.isBlank())
        {
            int separator = currentString.indexOf(':')+2;

            switch (currentString.substring(0, currentString.indexOf(':'))) //можно было построчно просто обрабатывать, без кейса
            {
                case "missionId":
                    missionId = currentString.substring(separator);
                    break;
                case "date":
                    date = currentString.substring(separator);
                    break;
                case "location":
                    location = currentString.substring(separator);
                    break;
                case "outcome":
                    outcome = currentString.substring(separator);
                    break;
                case "damageCost":
                    damageCost = Integer.parseInt(currentString.substring(separator));
                    break;
            }
            currentString = BR.readLine();
        }

        Curse curse = new Curse();

        currentString = BR.readLine();
        curse.name = currentString.substring(currentString.indexOf(':')+2);

        currentString = BR.readLine();
        curse.threatLevel = currentString.substring(currentString.indexOf(':')+2);

        currentString = BR.readLine();
        currentString = BR.readLine();

        ArrayList<Sorcerer> sorcerers = new ArrayList<>();

        while (currentString.startsWith("sorcerer"))
        {
            Sorcerer sorcerer = new Sorcerer();
            sorcerer.name = currentString.substring(currentString.indexOf(':')+2);
            currentString = BR.readLine();
            sorcerer.rank = currentString.substring(currentString.indexOf(':')+2);
            currentString = BR.readLine();
            currentString = BR.readLine();
            sorcerers.add(sorcerer);
        }

        ArrayList<Technique> techniques = new ArrayList<>();
        while (currentString != null && currentString.startsWith("technique"))
        {
            Technique technique = new Technique();
            technique.name = currentString.substring(currentString.indexOf(':')+2);
            currentString = BR.readLine();
            technique.type = currentString.substring(currentString.indexOf(':')+2);
            currentString = BR.readLine();
            technique.owner = currentString.substring(currentString.indexOf(':')+2);
            currentString = BR.readLine();
            technique.damage = Integer.parseInt(currentString.substring(currentString.indexOf(':')+2));
            currentString = BR.readLine();
            currentString = BR.readLine();
            techniques.add(technique);
        }

        if (currentString != null)
        {
            comment = currentString.substring(currentString.indexOf(":")+2);
        }

        Mission value = new Mission();

        value.missionId = missionId;
        value.date = date;
        value.location = location;
        value.outcome = outcome;
        value.damageCost = damageCost;
        value.curse = curse;
        value.sorcerers = sorcerers;
        value.techniques = techniques;
        value.comment = comment;

        return value;
    }
}
