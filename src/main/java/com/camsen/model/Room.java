package com.camsen.model;

/** COMPOSITION: a room "has a" camera. */
public class Room {
    private final String name;
    private final Camera camera;

    public Room(String name, Camera camera) {
        this.name = name;
        this.camera = camera;
    }

    public String getName() { return name; }
    public Camera getCamera() { return camera; }
}
