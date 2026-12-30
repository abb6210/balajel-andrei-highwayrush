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
    GameState() { reset(); }
    void reset() {
        score=collected=steps=0;
        playerLane=1;
        status=Status.RUNNING;
        cars.clear();
        coins.clear();
        spawn();
    }

    void spawn() {
        int col=random.nextInt(3);
        cars.add(new Cell(col,0));
        if (steps%8==0) coins.add(new Cell((col+1+random.nextInt(2))%3,0));
    }

    void update() {
        if (status!=Status.RUNNING) return;
        steps++;
        // Un punct numai după ce mașina a ieșit de pe tablă.
        for (Iterator<Cell> i=cars.iterator(); i.hasNext();) {
            if (++i.next().row>LAST) { i.remove(); score++; }
        }
        for (Iterator<Cell> i=coins.iterator(); i.hasNext();)
            if (++i.next().row>LAST) i.remove();
        if (steps%4==0) spawn();
        contact();
    }

    void move(int delta) {
        if (status!=Status.RUNNING || (delta!=-1 && delta!=1)) return;
        playerLane=Math.max(0,Math.min(2,playerLane+delta));
        contact();
    }

    void contact() {
        for (Cell v:cars)
            if (v.row==LAST && v.col==playerLane) { status=Status.GAME_OVER; return; }
        for (Iterator<Cell> i=coins.iterator(); i.hasNext();) {
            Cell v=i.next();
            if (v.row==LAST && v.col==playerLane) { i.remove(); collected++; }
        }
    }

    int delay() { return Math.max(100,initial-20*(score/10)); }
}
