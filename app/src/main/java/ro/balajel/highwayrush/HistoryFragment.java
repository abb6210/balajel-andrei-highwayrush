package ro.balajel.highwayrush;

import android.os.*;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;

public class HistoryFragment extends Fragment {
    @Override public View onCreateView(LayoutInflater inflater,ViewGroup parent,Bundle b) {
        FrameLayout root=new FrameLayout(requireContext());
        RecyclerView list=new RecyclerView(requireContext());
        list.setLayoutManager(new LinearLayoutManager(requireContext()));
        root.addView(list);
        TextView empty=new TextView(requireContext());
        empty.setGravity(Gravity.CENTER);
        empty.setText("Se încarcă…");
        root.addView(empty);
        var app=requireContext().getApplicationContext();
        Handler ui=new Handler(Looper.getMainLooper());
        History.queue.execute(()->{
            var data=History.store(app).recent();
            ui.post(()->{
                if (getView()!=root) return;
                if (data.isEmpty()) empty.setText("Încă nu ai terminat nicio cursă.");
                else empty.setVisibility(View.GONE);
                list.setAdapter(new RoundAdapter(data));
            });
        });
        return root;
    }
}
