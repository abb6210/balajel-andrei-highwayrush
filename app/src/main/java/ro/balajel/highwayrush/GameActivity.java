package ro.balajel.highwayrush;

import android.os.*;
import android.widget.*;

public class GameActivity extends Page {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        page(false);
        box.addView(new BoardView(this,new GameState()),new LinearLayout.LayoutParams(-1,0,1));
        button("Meniu",this::finish);
    }
}
