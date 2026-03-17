package org.example;

public class Sorcerer {
    public String name;
    public String rank;

    // Sorcerer.java
    @Override
    public String toString() {
        return "\n-------- Sorcerer --------\n" +
                "Name : " + name +
                "\nRank : " + rank +
                "\n--------------------------";
    }
}
