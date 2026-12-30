package ro.balajel.highwayrush;

import android.os.*;
import android.widget.*;

public class GameActivity extends Page {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        page(false);
        button("Meniu",this::finish);
    }
}
