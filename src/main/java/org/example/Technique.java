package org.example;

public class Technique {
    public String name;
    public String type;
    public String owner;
    public int damage;

    // Technique.java
    @Override
    public String toString() {
        return "\n-------- Technique --------\n" +
                "Name   : " + name + "\n" +
                "Type   : " + type + "\n" +
                "Owner  : " + owner + "\n" +
                "Damage : " + damage + "\n" +
                "---------------------------";
    }
}