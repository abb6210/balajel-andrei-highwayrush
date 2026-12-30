package ro.balajel.highwayrush;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;

public class HistoryActivity extends FragmentActivity {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.history);
        findViewById(R.id.back).setOnClickListener(v->finish());
        if (b==null) getSupportFragmentManager().beginTransaction()
                .replace(R.id.content,new HistoryFragment()).commit();
    }
}
