package com.camsen.service;

import java.util.Random;

/** Simulated vitals so the dashboard looks alive without hardware. */
public class SimulatedVitalsService implements VitalsService {
    private final Random random = new Random();

    @Override
    public int readHeartRate(int sensorIndex) {
        return 62 + random.nextInt(30) + sensorIndex % 3;
    }
}
