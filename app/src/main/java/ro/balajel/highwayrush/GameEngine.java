package ro.balajel.highwayrush;

import java.util.Iterator;
import static ro.balajel.highwayrush.GameState.*;

final class GameEngine {
    private final GameState s;

    GameEngine(GameState state) { s=state; }

    void reset() {
        s.score=s.collected=s.steps=0;
        s.playerLane=1;
        s.status=Status.RUNNING;
        s.cars.clear();
        s.coins.clear();
        spawn();
    }

    void spawn() {
        int col=s.random.nextInt(3);
        s.cars.add(new Cell(col,0));
        if (s.steps%8==0) s.coins.add(new Cell((col+1+s.random.nextInt(2))%3,0));
    }

    void update() {
        if (s.status!=Status.RUNNING) return;
        s.steps++;
        // Un punct numai după ce mașina a ieșit de pe tablă.
        for (Iterator<Cell> i=s.cars.iterator(); i.hasNext();) {
            if (++i.next().row>LAST) { i.remove(); s.score++; }
        }
        for (Iterator<Cell> i=s.coins.iterator(); i.hasNext();)
            if (++i.next().row>LAST) i.remove();
        if (s.steps%4==0) spawn();
        contact();
    }

    void move(int delta) {
        if (s.status!=Status.RUNNING || (delta!=-1 && delta!=1)) return;
        s.playerLane=Math.max(0,Math.min(2,s.playerLane+delta));
        contact();
    }

    void contact() {
        for (Cell v:s.cars)
            if (v.row==LAST && v.col==s.playerLane) { s.status=Status.GAME_OVER; return; }
        for (Iterator<Cell> i=s.coins.iterator(); i.hasNext();) {
            Cell v=i.next();
            if (v.row==LAST && v.col==s.playerLane) { i.remove(); s.collected++; }
        }
    }

    int delay() { return (int)Math.max(85, Math.round(s.initial * Math.pow(0.94,s.score/10))); }
}
