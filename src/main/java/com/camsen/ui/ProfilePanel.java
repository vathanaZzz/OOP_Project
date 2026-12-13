package com.camsen.ui;

import com.camsen.model.Device;
import com.camsen.model.User;
import com.camsen.service.DeviceService;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;

import java.util.List;
import java.util.function.Function;

/** Right-hand panel: user greeting + device lists. */
public class ProfilePanel extends VBox {

    public ProfilePanel(User user, DeviceService service) {
        super(14);
        getStyleClass().add("profile-panel");
        setPrefWidth(190);
        setPadding(new Insets(14, 10, 14, 10));

        Circle avatar = new Circle(13);
        avatar.getStyleClass().add("avatar");
        Label hi = new Label("Hi, " + user.getFullName());
        hi.getStyleClass().add("greeting");
        hi.setWrapText(true);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox header = new HBox(8, avatar, hi, spacer, new Label("\u2303"));
        header.setAlignment(Pos.CENTER_LEFT);

        getChildren().addAll(
                header,
                section("Devices", service.getStatusDevices(), StatusRow::new),
                section("Personalized Control", service.getSwitchDevices(), SwitchRow::new));
    }

    /** Generic helper: works with any DeviceRow subclass via a factory function. */
    private VBox section(String title, List<Device> devices, Function<Device, DeviceRow> factory) {
        Label head = new Label("\u2630  " + title);
        head.getStyleClass().add("section-header");
        head.setMaxWidth(Double.MAX_VALUE);

        VBox box = new VBox(10, head);
        for (Device d : devices) box.getChildren().add(factory.apply(d));
        return box;
    }
}
