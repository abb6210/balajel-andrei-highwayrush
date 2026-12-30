package ro.balajel.highwayrush;

import java.util.*;

final class GameState {
    enum Status { RUNNING, GAME_OVER }
    static final int LAST = 8;
    final List<Cell> cars = new ArrayList<>(), coins = new ArrayList<>();
    int playerLane = 1, score, collected, steps;
    Status status = Status.RUNNING;
    final Random random = new Random();
    int initial = 330;
    private final GameEngine engine = new GameEngine(this);
    GameState() { reset(); }
    void reset() { engine.reset(); }
    void update() { engine.update(); }
    void move(int delta) { engine.move(delta); }
    int delay() { return engine.delay(); }
}
