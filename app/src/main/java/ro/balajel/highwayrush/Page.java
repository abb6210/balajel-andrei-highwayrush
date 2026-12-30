package ro.balajel.highwayrush;

import android.app.Activity;
import android.content.Intent;
import android.view.*;
import android.widget.*;

abstract class Page extends Activity {
    static final int LIME = 0xffbefb54;
    LinearLayout box;

    int dp(int n) { return Math.round(n * getResources().getDisplayMetrics().density); }

    void page(boolean scroll) {
        box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setGravity(Gravity.CENTER);
        int p = dp(scroll ? 24 : 10);
        box.setPadding(p,p,p,p);
        if (scroll) {
            ScrollView wrap = new ScrollView(this);
            wrap.setFillViewport(true);
            wrap.addView(box);
            setContentView(wrap);
        } else setContentView(box);
    }

    TextView label(String value, int size, int color) {
        TextView v = new TextView(this);
        v.setText(value);
        v.setTextSize(size);
        v.setTextColor(color);
        v.setGravity(Gravity.CENTER);
        v.setPadding(0,dp(6),0,dp(6));
        box.addView(v,-1,-2);
        return v;
    }

    Button button(String text, Runnable click) {
        Button b = new Button(this);
        b.setText(text);
        b.setMinHeight(dp(56));
        b.setOnClickListener(v -> click.run());
        box.addView(b,-1,-2);
        return b;
    }

    void open(Class<?> target) { startActivity(new Intent(this,target)); }
}
