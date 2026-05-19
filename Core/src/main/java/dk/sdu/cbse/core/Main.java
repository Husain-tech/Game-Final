package dk.sdu.cbse.core;

import dk.sdu.cbse.common.data.*;
import dk.sdu.cbse.common.services.IGamePluginService;
import dk.sdu.cbse.common.services.IEntityProcessingService;
import dk.sdu.cbse.common.services.IPostEntityProcessingService;
import dk.sdu.CommonScore.ScoreService;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.*;

public class Main extends Application {

    private final GameData gameData = new GameData();
    private final World    world    = new World();

    private final List<IGamePluginService>            plugins        = new ArrayList<>();
    private final List<IEntityProcessingService>      processors     = new ArrayList<>();
    private final List<IPostEntityProcessingService>  postProcessors = new ArrayList<>();

    private final Map<String, Node> entityViews = new HashMap<>();
    private final Set<KeyCode>      heldKeys    = new HashSet<>();

    private ScoreService scoreboard;
    private Text         scoreLabel;

    private Pane  arena;
    private Scene scene;


    @Override
    public void start(Stage stage) {
        arena = new Pane();
        arena.setStyle("-fx-background-color: black;");
        scene = new Scene(arena, 800, 600);

        bindKeyHandlers();

        stage.setScene(scene);
        stage.setTitle("Asteroids - Score");
        stage.setResizable(false);
        stage.show();

        installPlugins();
        installProcessors();
        installScoreOverlay();

        fitArenaToScene();
        scene.widthProperty() .addListener((obs, oldV, newV) -> fitArenaToScene());
        scene.heightProperty().addListener((obs, oldV, newV) -> fitArenaToScene());

        startGameLoop();
    }


    private void bindKeyHandlers() {
        scene.setOnKeyPressed (e -> heldKeys.add(e.getCode()));
        scene.setOnKeyReleased(e -> heldKeys.remove(e.getCode()));
    }

    private void refreshKeys() {
        GameKeys k = gameData.getKeys();
        k.setKey(GameKeys.UP,    heldKeys.contains(KeyCode.HOME)      || heldKeys.contains(KeyCode.UP));
        k.setKey(GameKeys.LEFT,  heldKeys.contains(KeyCode.PAGE_UP)   || heldKeys.contains(KeyCode.LEFT));
        k.setKey(GameKeys.RIGHT, heldKeys.contains(KeyCode.PAGE_DOWN) || heldKeys.contains(KeyCode.RIGHT));
        k.setKey(GameKeys.SPACE, heldKeys.contains(KeyCode.END)       || heldKeys.contains(KeyCode.SPACE));
        k.update();
    }


    private void installPlugins() {
        ServiceLoader.load(IGamePluginService.class)
                .forEach(p -> { plugins.add(p); p.start(gameData, world); });
    }

    private void installProcessors() {
        ServiceLoader.load(IEntityProcessingService.class)
                .forEach(processors::add);
        ServiceLoader.load(IPostEntityProcessingService.class)
                .forEach(postProcessors::add);
    }

    private void installScoreOverlay() {
        scoreboard = ServiceLoader.load(ScoreService.class).findFirst().orElse(null);
        if (scoreboard == null) return;

        scoreLabel = new Text("Score: 0");
        scoreLabel.setFill(Color.WHITE);
        scoreLabel.setFont(Font.font("Consolas", 24));
        scoreLabel.setX(20);
        scoreLabel.setY(36);
        arena.getChildren().add(scoreLabel);
    }


    private void startGameLoop() {
        new AnimationTimer() {
            private long previousTick = System.nanoTime();
            @Override
            public void handle(long now) {
                float dt = (now - previousTick) / 1_000_000_000f;
                previousTick = now;

                gameData.setDeltaTime(dt);
                refreshKeys();

                processors    .forEach(p -> p.process(gameData, world));
                postProcessors.forEach(p -> p.process(gameData, world));

                redrawEntities();
                redrawScore();
            }
        }.start();
    }


    private void fitArenaToScene() {
        double w = scene.getWidth();
        double h = scene.getHeight();
        arena.setPrefSize(w, h);
        gameData.setDisplayWidth((int)  w);
        gameData.setDisplayHeight((int) h);
    }

    private void redrawEntities() {
        entityViews.entrySet().removeIf(ent -> {
            if (world.getEntity(ent.getKey()) == null) {
                arena.getChildren().remove(ent.getValue());
                return true;
            }
            return false;
        });

        for (Entity e : world.getEntities()) {
            Node node = entityViews.get(e.getID());
            if (node == null) {
                Polygon shape = new Polygon(e.getPolygonCoordinates());
                shape.setStrokeWidth(3);
                shape.setFill(colorFor(e));
                arena.getChildren().add(shape);
                entityViews.put(e.getID(), shape);
                node = shape;
            }
            node.setTranslateX(e.getX());
            node.setTranslateY(e.getY());
            node.setRotate(e.getRotation());
        }
    }

    private Color colorFor(Entity e) {
        switch (e.getClass().getSimpleName()) {
            case "Player":    return Color.WHITE;
            case "Enemy":     return Color.RED;
            case "Asteroids": return Color.GREEN;
            default:          return Color.WHITE;
        }
    }

    private void redrawScore() {
        if (scoreLabel != null && scoreboard != null) {
            scoreLabel.setText("Score: " + scoreboard.getScore());
            scoreLabel.toFront();
        }
    }


    public static void main(String[] args) {
        launch(args);
    }
}
