package ro.balajel.highwayrush;

import android.os.Bundle;
import androidx.recyclerview.widget.*;

public class HistoryActivity extends Page {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        page(false);
        button("Înapoi",this::finish);
        RecyclerView list=new RecyclerView(this);
        list.setLayoutManager(new LinearLayoutManager(this));
        box.addView(list);
        History.queue.execute(()->{
            var data=History.store(this).recent();
            runOnUiThread(()->list.setAdapter(new RoundAdapter(data)));
        });
    }
}
