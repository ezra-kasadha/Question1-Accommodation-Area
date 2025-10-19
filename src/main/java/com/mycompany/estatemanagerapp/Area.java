package com.mycompany.estatemanagerapp;

/**
 *
 * @author ezra
 */
public abstract class Area {
    protected String name;
    protected int occupants;
    protected boolean[] lights = new boolean[3]; // lights 1–3

    public Area(String name) {
        this.name = name;
        this.occupants = 0;
    }

    public String getName() {
        return name;
    }

    public void addOccupants(int n) {
        if (n > 0) occupants += n;
    }

    public void removeOccupants(int n) {
        if (n > occupants) occupants = 0;
        else occupants -= n;
    }

    public void switchOnLight(int lightNo) {
        if (lightNo >= 1 && lightNo <= 3)
            lights[lightNo - 1] = true;
    }

    public void switchOffLight(int lightNo) {
        if (lightNo >= 1 && lightNo <= 3)
            lights[lightNo - 1] = false;
    }

    public String lightsStatus() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lights.length; i++) {
            sb.append("Light ").append(i + 1).append(": ")
              .append(lights[i] ? "ON" : "OFF");
            if (i < lights.length - 1) sb.append(", ");
        }
        return sb.toString();
    }

    public void reportStatus() {
        System.out.println("---- " + name + " ----");
        System.out.println("Occupants: " + occupants);
        System.out.println(lightsStatus());
    }
}

