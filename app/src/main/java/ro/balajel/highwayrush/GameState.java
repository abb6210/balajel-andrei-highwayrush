package ro.balajel.highwayrush;

import java.util.*;

final class GameState {
    enum Status { RUNNING, GAME_OVER }
    static final int LAST = 8;
    final List<Cell> cars = new ArrayList<>(), coins = new ArrayList<>();
    int playerLane = 1, score, collected, steps;
    Status status = Status.RUNNING;
    GameState() { cars.add(new Cell(1,0)); }
}
