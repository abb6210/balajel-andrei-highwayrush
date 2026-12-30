package ro.balajel.highwayrush;

import android.os.*;
import android.widget.*;
import android.view.View;

public class GameActivity extends Page {
    private final GameState state = new GameState();
    private final Handler timer = new Handler(Looper.getMainLooper());
    private BoardView board;
    private boolean saved;
    private Button left,right,restart;
    private TextView hud;
    private final Runnable tick = () -> {
        state.update();
        render();
        schedule();
    };

    private void schedule() {
        timer.removeCallbacks(tick);
        if (state.status == GameState.Status.RUNNING) timer.postDelayed(tick,state.delay());
    }

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        page(false);
        state.initial=430-100*getSharedPreferences("rush",0).getInt("speed",1);
        hud=label("",17,LIME);
        board=new BoardView(this,state);
        box.addView(board,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout root=box;
        box=new LinearLayout(this);
        root.addView(box,-1,-2);
        left=button("◀  Stânga",()->move(-1));
        right=button("Dreapta  ▶",()->move(1));
        for(Button key:new Button[]{left,right})
            key.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));
        box=root;
        restart=button("Restart",()->{ saved=false; state.reset(); render(); schedule(); });
        button("Meniu",this::finish);
        render();
    }

    private void move(int delta) {
        state.move(delta);
        render();
    }

    private void render() {
        board.invalidate();
        boolean lost=state.status==GameState.Status.GAME_OVER;
        hud.setText((lost ? "Ai pierdut!  " : "")+"Scor "+state.score+"   •   Monede "+state.collected);
        left.setEnabled(!lost); right.setEnabled(!lost);
        restart.setVisibility(lost ? View.VISIBLE : View.GONE);
        if (lost && !saved) {
            saved=true;
            timer.removeCallbacks(tick);
            android.content.SharedPreferences prefs=getSharedPreferences("rush",0);
            int best=Math.max(state.score,prefs.getInt("best",0));
            prefs.edit().putInt("best",best).apply();
            History.save(getApplicationContext(),state.score,state.collected);
            Online.sync(this,ignored->{});
        }
    }

    @Override protected void onResume() { super.onResume(); schedule(); }
    @Override protected void onPause() { timer.removeCallbacks(tick); super.onPause(); }
}
