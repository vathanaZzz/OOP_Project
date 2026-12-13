package com.camsen.model;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

/**
 * ABSTRACTION: common state of every CAMSEN device.
 * Uses JavaFX properties so the UI can bind to them (OBSERVER pattern).
 */
public abstract class Device implements Controllable {
    private final String name;
    private final BooleanProperty online = new SimpleBooleanProperty(true);
    private final BooleanProperty active = new SimpleBooleanProperty(true);

    protected Device(String name) { this.name = name; }

    public String getName() { return name; }

    public BooleanProperty onlineProperty() { return online; }
    public boolean isOnline() { return online.get(); }
    public void setOnline(boolean value) { online.set(value); }

    public BooleanProperty activeProperty() { return active; }

    @Override public boolean isOn() { return active.get(); }

    @Override public void turnOn() {
        active.set(true);
        onStateChanged(true);
    }

    @Override public void turnOff() {
        active.set(false);
        onStateChanged(false);
    }

    /** Template-method hook: subclasses react to being switched. */
    protected abstract void onStateChanged(boolean nowOn);

    /** Subclasses describe themselves (POLYMORPHISM). */
    public abstract String describe();
}
