package ro.balajel.highwayrush;

import android.content.Context;
import androidx.room.*;
import java.util.List;
import java.util.concurrent.*;

@Database(entities=History.Round.class,version=1,exportSchema=false)
public abstract class History extends RoomDatabase {
    @Entity(tableName="rounds")
    public static class Round {
        @PrimaryKey(autoGenerate=true) public long id;
        public long date;
        public int score;
        public int coins;
    }

    @Dao public interface Rounds {
        @Insert void add(Round round);
        @Query("SELECT * FROM rounds ORDER BY date DESC, id DESC")
        List<Round> recent();
    }

    public abstract Rounds rounds();
    static final ExecutorService queue=Executors.newSingleThreadExecutor();
    private static History db;

    static synchronized Rounds store(Context context) {
        if (db==null) db=Room.databaseBuilder(context.getApplicationContext(),History.class,"rush.db").build();
        return db.rounds();
    }

    static void save(Context context,int score,int coins) {
        Round r=new Round();
        r.date=System.currentTimeMillis();
        r.score=score;
        r.coins=coins;
        queue.execute(()->store(context).add(r));
    }
}
