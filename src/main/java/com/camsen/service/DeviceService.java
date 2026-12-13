package com.camsen.service;

import com.camsen.model.Camera;
import com.camsen.model.Device;
import com.camsen.model.PersonalizedControl;
import com.camsen.model.Room;

import java.util.List;

/** Provides rooms and devices (here: demo data; replace with real hardware/API). */
public class DeviceService {
    private final List<Room> rooms = List.of(
            new Room("Room 1", new Camera("Camera Room 1", "rtsp://192.168.1.10/stream", "1080p")),
            new Room("Room 2", new Camera("Camera Room 2", "rtsp://192.168.1.11/stream", "720p"))
    );

    private final List<Device> statusDevices = List.of(
            new PersonalizedControl("Personalized Control", "Lighting"),
            new Camera("Camera", "rtsp://192.168.1.10/stream", "1080p"),
            new PersonalizedControl("Personalized Control", "Alarm")
    );

    private final List<Device> switchDevices = List.of(
            new PersonalizedControl("Personalized Control", "Door lock"),
            new Camera("Camera", "rtsp://192.168.1.10/stream", "1080p"),
            new PersonalizedControl("Personalized Control", "Motion sensor")
    );

    public List<Room> getRooms() { return rooms; }
    public List<Device> getStatusDevices() { return statusDevices; }
    public List<Device> getSwitchDevices() { return switchDevices; }
}
