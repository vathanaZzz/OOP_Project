package com.camsen.ui;

import com.camsen.model.Room;
import com.camsen.model.User;
import com.camsen.service.DeviceService;
import com.camsen.service.SimulatedVitalsService;
import com.camsen.service.VitalsService;
import com.camsen.util.SessionManager;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

/** Main dashboard (matches the "Main Page" design). Composes smaller components. */
public class DashboardView extends BaseView {
    private final DeviceService deviceService;
    private final VitalsService vitalsService = new SimulatedVitalsService();
    private final User user = SessionManager.getInstance().getCurrentUser();

    private final StackPane contentHolder = new StackPane();
    private final List<HealthCheckTile> tiles = new ArrayList<>();
    private Node dashboardContent;
    private FeedPane feedPane;
    private Timeline vitalsTimer;

    public DashboardView(DeviceService deviceService) { this.deviceService = deviceService; }

    @Override
    protected Parent build() {
        dashboardContent = buildDashboardContent();
        contentHolder.getChildren().setAll(dashboardContent);

        VBox center = new VBox(buildHeader(), contentHolder);
        VBox.setVgrow(contentHolder, Priority.ALWAYS);

        BorderPane root = new BorderPane();
        root.getStyleClass().add("dashboard-root");
        root.setLeft(new Sidebar(user, this::navigate, this::logout));
        root.setCenter(center);
        root.setRight(new ProfilePanel(user, deviceService));

        vitalsTimer = new Timeline(new KeyFrame(Duration.seconds(2), e -> refreshVitals()));
        vitalsTimer.setCycleCount(Animation.INDEFINITE);
        return root;
    }

    @Override public void onShow() { getRoot(); refreshVitals(); vitalsTimer.play(); }
    @Override public void onHide() { if (vitalsTimer != null) vitalsTimer.stop(); }

    private Node buildHeader() {
        Label title = new Label("Dashboard Control");
        title.getStyleClass().add("page-title");
        Label bell = new Label("\uD83D\uDD14");
        bell.getStyleClass().add("bell");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox header = new HBox(title, spacer, bell);
        header.getStyleClass().add("page-header");
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(14, 16, 14, 12));
        return header;
    }

    private Node buildDashboardContent() {
        Room first = deviceService.getRooms().get(0);
        feedPane = new FeedPane(first);

        HBox roomRow = new HBox(10);
        for (Room r : deviceService.getRooms()) {
            roomRow.getChildren().add(new RoomCard(r, feedPane::showRoom));
        }

        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);
        for (int i = 0; i < 6; i++) {
            HealthCheckTile tile = new HealthCheckTile();
            tiles.add(tile);
            grid.add(tile, i % 3, i / 3);
        }

        HBox feedRow = new HBox(8, feedPane, grid);
        feedRow.getStyleClass().add("feed-row");
        feedRow.setPadding(new Insets(4));
        HBox.setHgrow(feedPane, Priority.ALWAYS);
        VBox.setVgrow(feedRow, Priority.ALWAYS);

        VBox box = new VBox(10, roomRow, feedRow);
        box.setPadding(new Insets(6, 4, 6, 4));
        return box;
    }

    private void refreshVitals() {
        for (int i = 0; i < tiles.size(); i++) {
            tiles.get(i).bpmProperty().set(vitalsService.readHeartRate(i));
        }
    }

    private void navigate(NavItem item) {
        contentHolder.getChildren().setAll(
                item == NavItem.DASHBOARD ? dashboardContent : new PlaceholderPane(item.getLabel()));
    }

    private void logout() {
        SessionManager.getInstance().end();
        SceneManager.getInstance().show(new LoginView(new com.camsen.service.InMemoryAuthService()));
    }
}
