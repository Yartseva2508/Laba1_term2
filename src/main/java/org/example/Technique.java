package org.example;

public class Technique {
    public String name;
    public String type;
    public String owner;
    public int damage;

    // Technique.java
    @Override
    public String toString() {
        return "Technique{" +
                "name='" + name + '\'' +
                ", type=" + type +
                ", owner='" + owner + '\'' +
                ", damage=" + damage +
                '}';
    }
}
