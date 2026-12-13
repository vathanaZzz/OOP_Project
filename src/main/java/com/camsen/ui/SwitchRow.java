package com.camsen.ui;

import com.camsen.model.Device;
import com.camsen.util.SessionManager;
import javafx.scene.Node;

/** Shows a toggle switch two-way bound to the device's active state. */
public class SwitchRow extends DeviceRow {
    public SwitchRow(Device device) { super(device); }

    @Override
    protected Node createControl() {
        ToggleSwitch toggle = new ToggleSwitch();
        toggle.setSelected(device.isOn());

        boolean allowed = SessionManager.getInstance().getCurrentUser().canControlDevices();
        toggle.setDisable(!allowed);

        toggle.selectedProperty().addListener((o, was, now) -> {
            if (now) device.turnOn(); else device.turnOff();
        });
        device.activeProperty().addListener((o, was, now) -> toggle.setSelected(now));
        return toggle;
    }
}
