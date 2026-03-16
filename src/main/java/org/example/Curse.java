package org.example;

public class Curse {
    public String name;
    public String threatLevel;

    @Override
    public String toString() {
        return "Curse\n-----------------------------------------------\n"+
                "name: " + name +
                "\nthreatLevel: " + threatLevel +
                "\n-----------------------------------------------";
    }
}
