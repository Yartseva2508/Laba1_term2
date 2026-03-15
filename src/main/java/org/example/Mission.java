package org.example;

import java.util.List;

public class Mission {
    String missionId;
    String date; //TODO CHANGE TO JAVA.DATA
    String location;
    String outcome;
    int damageCost;

//    List<String> curse;
//    List<String> sorcerers;
//    List<String> techniques;

    public String getLocation() {
        return location;
    }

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

//    public List<String> getCurse() {
//        return curse;
//    }
//
//    public void setCurse(List<String> curse) {
//        this.curse = curse;
//    }
//
//    public List<String> getSorcerers() {
//        return sorcerers;
//    }
//
//    public void setSorcerers(List<String> sorcerers) {
//        this.sorcerers = sorcerers;
//    }
//
//    public List<String> getTechniques() {
//        return techniques;
//    }
//
//    public void setTechniques(List<String> techniques) {
//        this.techniques = techniques;
//    }

    @Override
    public String toString() {
        return "Mission{" +
                "missionId='" + missionId + '\'' +
                ", date='" + date + '\'' +
                ", location='" + location + '\'' +
                ", outcome='" + outcome + '\'' +
                ", damageCost=" + damageCost +
//                ", curse=" + curse +
//                ", sorcerers=" + sorcerers +
//                ", techniques=" + techniques +
                '}';
    }
}
