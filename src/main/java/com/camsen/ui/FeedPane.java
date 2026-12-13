package com.camsen.ui;

import com.camsen.model.Room;
import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

/** Live camera feed placeholder ("RuView"). Replace the centre with a real video/Media node. */
public class FeedPane extends StackPane {
    private final Label roomLabel = new Label();
    private final Label liveBadge = new Label("LIVE");

    public FeedPane(Room room) {
        getStyleClass().add("feed-pane");
        setMinSize(420, 280);

        Label brand = new Label("\u03C0 RuView");
        brand.getStyleClass().add("feed-brand");
        Label sub = new Label("WiFi Densepose Sensing Observatory");
        sub.getStyleClass().add("feed-sub");
        roomLabel.getStyleClass().add("feed-room");
        liveBadge.getStyleClass().add("live-badge");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox top = new HBox(8, new VBox(2, brand, sub), spacer, roomLabel, liveBadge);
        top.setAlignment(Pos.TOP_LEFT);
        top.setPadding(new Insets(10));

        Circle pulse = new Circle(46);
        pulse.getStyleClass().add("pulse");
        ScaleTransition st = new ScaleTransition(Duration.seconds(1.6), pulse);
        st.setFromX(0.6); st.setFromY(0.6); st.setToX(1.4); st.setToY(1.4);
        st.setCycleCount(Animation.INDEFINITE); st.setAutoReverse(true);
        st.play();
        FadeTransition ft = new FadeTransition(Duration.seconds(0.9), liveBadge);
        ft.setFromValue(1); ft.setToValue(0.3);
        ft.setCycleCount(Animation.INDEFINITE); ft.setAutoReverse(true);
        ft.play();

        Label footer = new Label("Human Pose Estimation   \u2022   Vital Sign Monitoring   \u2022   Presence Detection");
        footer.getStyleClass().add("feed-footer");
        StackPane.setAlignment(top, Pos.TOP_LEFT);
        StackPane.setAlignment(footer, Pos.BOTTOM_CENTER);
        StackPane.setMargin(footer, new Insets(0, 0, 8, 0));

        getChildren().addAll(pulse, top, footer);
        showRoom(room);
    }

    public void showRoom(Room room) {
        roomLabel.setText(room.getName() + " \u2013 " + room.getCamera().getResolution());
        liveBadge.setVisible(room.getCamera().isOn());
    }
}
