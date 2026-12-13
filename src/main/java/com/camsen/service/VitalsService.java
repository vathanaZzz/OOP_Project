package com.camsen.service;

/** INTERFACE: source of vital-sign readings (e.g. RuView sensor, wearable, simulator). */
public interface VitalsService {
    int readHeartRate(int sensorIndex);
}
