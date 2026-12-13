package com.camsen.model;

/** INHERITANCE: a user-configurable smart control (lights, alarm, sensors...). */
public class PersonalizedControl extends Device {
    private final String category;

    public PersonalizedControl(String name, String category) {
        super(name);
        this.category = category;
    }

    public String getCategory() { return category; }

    @Override
    protected void onStateChanged(boolean nowOn) {
        System.out.println("[Control] " + getName() + " -> " + (nowOn ? "ON" : "OFF"));
    }

    @Override
    public String describe() {
        return "Personalized control '" + getName() + "' (" + category + ")";
    }
}
