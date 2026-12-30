package ro.balajel.highwayrush;

import android.content.Context;
import android.graphics.*;
import android.view.View;

final class BoardView extends View {
    private final GameState state;
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private float lane, unit;

    BoardView(Context c, GameState state) {
        super(c);
        this.state = state;
    }

    @Override protected void onDraw(Canvas c) {
        super.onDraw(c);
        lane = getWidth()/3f;
        unit = getHeight()/(GameState.LAST+1f);
        c.drawColor(0xff192638);
        p.setColor(0xff53657b);
        for (int i=1;i<=2;i++)
            for (float y=(state.steps%4)*unit/4-unit; y<getHeight() && unit>0; y+=unit)
                c.drawRect(i*lane-2,y,i*lane+2,y+unit*.55f,p);
        for (int i=0;i<18;i++) {
            p.setColor(i%2==0 ? 0xffecf3fa : 0xffff574c);
            float y=i*unit/2;
            c.drawRect(0,y,lane*.045f,y+unit/2,p);
            c.drawRect(getWidth()-lane*.045f,y,getWidth(),y+unit/2,p);
        }
        for (Cell v : state.coins) {
            float x=(v.col+.5f)*lane, y=(v.row+.5f)*unit, r=Math.min(lane,unit)*.25f;
            p.setColor(0xffffb627);
            c.drawCircle(x,y,r,p);
            p.setColor(0xffffe989);
            c.drawCircle(x,y,r*.7f,p);
            p.setColor(0xffb76a14);
            c.drawRect(x-r*.13f,y-r*.45f,x+r*.13f,y+r*.45f,p);
        }
        for (Cell v : state.cars) car(c,v.col,v.row,false);
        car(c,state.playerLane,GameState.LAST,true);
    }

    private void car(Canvas c,int col,int row,boolean player) {
        c.save();
        c.translate((col+.5f)*lane,(row+.5f)*unit);
        float scale=Math.min(lane/62,unit/86);
        c.scale(scale,scale);
        if (!player) c.rotate(180);
        p.setColor(0xff060d18);
        c.drawRoundRect(-21,-27,21,30,5,5,p);
        int color=player ? Page.LIME : (col==1 ? 0xffff765d : 0xff54beff);
        p.setColor(color);
        c.drawRoundRect(-18,-35,18,35,9,9,p);
        p.setColor(0xff10243b);
        c.drawRoundRect(-15,-18,15,23,6,6,p);
        p.setColor(color);
        c.drawRoundRect(-13,-6,13,14,4,4,p);
        for(int x : LIGHTS) {
            p.setColor(0xffffffff);
            c.drawRect(x-4,-32,x+4,-28,p);
            p.setColor(0xffdb2944);
            c.drawRect(x-5,29,x+5,33,p);
        }
        c.restore();
    }
    private static final int[] LIGHTS = {-10,10};
}
