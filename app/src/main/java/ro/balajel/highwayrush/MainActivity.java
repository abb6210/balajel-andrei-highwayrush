package ro.balajel.highwayrush;

import android.os.Bundle;
import android.widget.*;

public class MainActivity extends Page {
    private TextView record;
    @Override protected void onResume() {
        super.onResume();
        record.setText("Record personal   •   "+getSharedPreferences("rush",0).getInt("best",0));
    }
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        page(true);
        ImageView logo=new ImageView(this);
        logo.setImageResource(R.drawable.rush);
        box.addView(logo,dp(80),dp(80));
        label("///    CURSE PE 3 BENZI    ///",14,LIME);
        label("HIGHWAY\nRUSH",46,0xffffffff).setTypeface(android.graphics.Typeface.DEFAULT_BOLD, 3);
        record=label("",18,LIME);
        Button start = button("Start", () -> open(GameActivity.class));
        start.setBackgroundTintList(android.content.res.ColorStateList.valueOf(LIME));
        start.setTextColor(0xff0b1220);
        button("Instrucțiuni", () -> open(InstructionsActivity.class));
        button("Istoric",()->open(HistoryActivity.class));
        button("Clasament online",()->open(RankingActivity.class));
        android.content.SharedPreferences prefs=getSharedPreferences("rush",0);
        String[] speeds={"Relaxat","Normal","Rapid"};
        Button speed=button("Viteză • "+speeds[prefs.getInt("speed",1)],()->{});
        speed.setOnClickListener(v->{
            int next=(prefs.getInt("speed",1)+1)%3;
            prefs.edit().putInt("speed",next).apply();
            speed.setText("Viteză • "+speeds[next]);
        });
    }
}
