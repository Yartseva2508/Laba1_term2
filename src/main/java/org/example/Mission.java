package org.example;

import java.util.List;

public class Mission {
    String missionId;
    String date; //TODO CHANGE TO JAVA.DATA
    String location;
    String outcome;
    int damageCost;

    Curse curse;
    List<Sorcerer> sorcerers;
    List<Technique> techniques;

    public void setCurse(Curse curse) {
        this.curse = curse;
    }
    public void setSorcerers(List<Sorcerer> sorcerers) {
        this.sorcerers = sorcerers;
    }
    public void setTechniques(List<Technique> techniques) {
        this.techniques = techniques;
    }
    public String getLocation() { return location; }
    public void setLocation(String location) {
        this.location = location;
    }
    public String getMissionId() {
        return missionId;
    }
    public void setMissionId(String missionId) {
        this.missionId = missionId;
    }
    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }
    public String getOutcome() {
        return outcome;
    }
    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }
    public int getDamageCost() {
        return damageCost;
    }
    public void setDamageCost(int damageCost) {
        this.damageCost = damageCost;
    }


    @Override
    public String toString() {
        return "\nMission REPORT" +
                "\n===============================================" +
                "\nID of the mission: " + missionId +
                "\nDate: " + date +
                "\nLocation: " + location +
                "\nOutcome: " + outcome +
                "\nDamageCost: " + damageCost +
                "\n\n" + curse +
                "\n\n" + sorcerers.toString().replace("[", "").replace(",","").replace("]","") +
                "\n\n" + techniques.toString().replace("[", "").replace(",","").replace("]","") +
                "\n===============================================";
    }
}