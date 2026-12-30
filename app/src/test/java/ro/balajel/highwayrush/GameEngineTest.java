package ro.balajel.highwayrush;

import org.junit.*;
import static org.junit.Assert.*;
import static ro.balajel.highwayrush.GameState.*;

public class GameEngineTest {
    private final GameState s=new GameState();
    @Before public void clear() { s.cars.clear(); s.coins.clear(); }

    @Test public void collisionEndsRound() {
        s.cars.add(new Cell(1,LAST-1));
        s.update();
        assertEquals(Status.GAME_OVER,s.status);
        assertEquals(0,s.score);
    }

    @Test public void sideCollisionAndFreeze() {
        s.cars.add(new Cell(0,LAST));
        s.move(-1);
        s.move(1);
        s.update();
        assertEquals(Status.GAME_OVER,s.status);
        assertEquals(0,s.playerLane);
        assertEquals(0,s.steps);
    }

    @Test public void onePointAfterExit() {
        s.cars.add(new Cell(2,LAST-1));
        s.update();
        assertEquals(0,s.score);
        s.update();
        s.update();
        assertEquals(1,s.score);
    }

    @Test public void laneBounds() {
        s.move(-1); s.move(-1);
        assertEquals(0,s.playerLane);
        s.move(1); s.move(1); s.move(1);
        assertEquals(2,s.playerLane);
    }

    @Test public void coinOnlyOnce() {
        s.coins.add(new Cell(2,LAST));
        s.move(1); s.move(-1); s.move(1);
        assertEquals(1,s.collected);
        assertEquals(0,s.score);
    }

    @Test public void speedThreshold() {
        s.score=9;
        s.cars.add(new Cell(2,LAST));
        assertEquals(s.initial,s.delay());
        s.update();
        assertEquals(s.initial-20,s.delay());
        s.score=10000;
        assertTrue(s.delay()>0);
    }

    @Test public void restart() {
        s.initial=230;
        s.score=25; s.collected=5; s.playerLane=2;
        s.status=Status.GAME_OVER;
        s.reset();
        assertEquals(1,s.playerLane);
        assertEquals(0,s.score);
        assertEquals(0,s.collected);
        assertEquals(230,s.delay());
        assertEquals(Status.RUNNING,s.status);
        assertEquals(1,s.cars.size());
        assertEquals(0,s.cars.get(0).row);
        assertNotEquals(s.cars.get(0).col,s.coins.get(0).col);
    }

    @Test public void longRun() {
        s.random.setSeed(42);
        s.reset();
        for(int i=0;i<10000;i++) {
            for(Cell car:s.cars)
                if(car.row==LAST-1 && car.col==s.playerLane) s.move(car.col==2?-1:1);
            s.update();
            assertEquals(Status.RUNNING,s.status);
            assertTrue(s.cars.size()<=3);
            assertTrue(s.coins.size()<=2);
        }
        assertEquals(2498,s.score);
    }
}
