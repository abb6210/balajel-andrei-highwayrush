package ro.balajel.highwayrush;

import java.util.*;

final class GameState {
    enum Status { RUNNING, GAME_OVER }
    static final int LAST = 8;
    final List<Cell> cars = new ArrayList<>(), coins = new ArrayList<>();
    int playerLane = 1, score, collected, steps;
    Status status = Status.RUNNING;
    final Random random = new Random();
    void update() {
        for (Cell v : cars) v.row++;
        if (!cars.isEmpty() && cars.get(0).row>LAST) cars.remove(0);
        if (++steps%4==0) cars.add(new Cell(random.nextInt(3),0));
    }
    void move(int delta) { playerLane=Math.max(0,Math.min(2,playerLane+delta)); }
    int delay() { return 330; }
}
