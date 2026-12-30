package ro.balajel.highwayrush;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.text.DateFormat;
import java.util.*;

final class RoundAdapter extends RecyclerView.Adapter<RoundAdapter.Row> {
    private final List<History.Round> data;
    private final DateFormat fmt=DateFormat.getDateTimeInstance(DateFormat.MEDIUM,DateFormat.SHORT);
    RoundAdapter(List<History.Round> rounds) { data=rounds; }
    static class Row extends RecyclerView.ViewHolder {
        Row(TextView v) { super(v); }
    }
    @Override public Row onCreateViewHolder(ViewGroup parent,int type) {
        TextView v=new TextView(parent.getContext());
        v.setLayoutParams(new RecyclerView.LayoutParams(-1,-2));
        v.setPadding(40,32,40,32);
        v.setTextSize(18);
        v.setTextColor(-1);
        return new Row(v);
    }
    @Override public void onBindViewHolder(Row row,int index) {
        History.Round r=data.get(index);
        row.itemView.setBackgroundColor(index%2==0 ? 0xff192638 : 0xff101929);
        ((TextView)row.itemView).setText(fmt.format(new Date(r.date))+"\nScor  "+r.score+"     •     Monede  "+r.coins);
    }
    @Override public int getItemCount() { return data.size(); }
}
