package ro.balajel.highwayrush;

import android.os.Bundle;
import android.widget.*;

public class MainActivity extends Page {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        page(true);
        label("///    CURSE PE 3 BENZI    ///",14,LIME);
        label("HIGHWAY\nRUSH",46,0xffffffff).setTypeface(android.graphics.Typeface.DEFAULT_BOLD, 3);
        Button start = button("Start", () -> open(GameActivity.class));
        start.setBackgroundTintList(android.content.res.ColorStateList.valueOf(LIME));
        start.setTextColor(0xff0b1220);
        button("Instrucțiuni", () -> open(InstructionsActivity.class));
    }
}
