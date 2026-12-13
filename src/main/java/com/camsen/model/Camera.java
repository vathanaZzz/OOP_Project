package com.camsen.model;

/** INHERITANCE: a camera is a device with a stream and resolution. */
public class Camera extends Device {
    private final String streamUrl;
    private final String resolution;

    public Camera(String name, String streamUrl, String resolution) {
        super(name);
        this.streamUrl = streamUrl;
        this.resolution = resolution;
    }

    public String getStreamUrl() { return streamUrl; }
    public String getResolution() { return resolution; }

    @Override
    protected void onStateChanged(boolean nowOn) {
        System.out.println("[Camera] " + getName() + (nowOn ? " streaming" : " stopped"));
    }

    @Override
    public String describe() {
        return "Camera '" + getName() + "' (" + resolution + ") @ " + streamUrl;
    }
}
