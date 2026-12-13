package com.camsen.ui;

import com.camsen.model.Device;
import javafx.scene.Node;
import javafx.scene.shape.Circle;

/** Shows a green/grey dot bound to the device's online state. */
public class StatusRow extends DeviceRow {
    public StatusRow(Device device) { super(device); }

    @Override
    protected Node createControl() {
        Circle dot = new Circle(5);
        dot.getStyleClass().add("status-dot");
        updateDot(dot, device.isOnline());
        device.onlineProperty().addListener((o, was, now) -> updateDot(dot, now));
        return dot;
    }

    private void updateDot(Circle dot, boolean online) {
        dot.getStyleClass().remove("offline");
        if (!online) dot.getStyleClass().add("offline");
    }
}
