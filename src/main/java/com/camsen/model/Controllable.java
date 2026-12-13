package com.camsen.model;

/** INTERFACE: anything that can be switched on/off implements this contract. */
public interface Controllable {
    void turnOn();
    void turnOff();
    boolean isOn();

    default void toggle() {
        if (isOn()) turnOff(); else turnOn();
    }
}
