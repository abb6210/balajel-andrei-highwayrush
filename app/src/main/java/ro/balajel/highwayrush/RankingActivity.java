package ro.balajel.highwayrush;

import android.os.Bundle;
import android.widget.TextView;

public class RankingActivity extends Page {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        page(true);
        label("TOP 10   /   ONLINE",24,LIME);
        TextView list=label("Se sincronizează…",18,-1);
        button("Înapoi",this::finish);
        list.postDelayed(()->{
            if (!isDestroyed() && list.getText().toString().equals("Se sincronizează…"))
                list.setText("Conexiune lentă. Poți continua să joci offline.");
        },8000);
        Online.sync(this,text->{ if (!isDestroyed()) list.setText(text); });
    }
}
