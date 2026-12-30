package ro.balajel.highwayrush;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.*;
import java.util.Collections;

final class Online {
    interface Result { void show(String text); }
    private static final String ERROR="Clasament indisponibil. Verifică internetul și configurarea Firebase.";

    static void sync(Context context,Result result) {
        Context app=context.getApplicationContext();
        if (FirebaseApp.getApps(app).isEmpty()) {
            result.show("Mod local • Firebase nu este configurat.");
            return;
        }
        FirebaseAuth auth=FirebaseAuth.getInstance();
        if (auth.getCurrentUser()!=null) upload(app,auth.getUid(),result);
        else auth.signInAnonymously()
                .addOnSuccessListener(login->upload(app,login.getUser().getUid(),result))
                .addOnFailureListener(error->result.show(ERROR));
    }

    private static void upload(Context app,String uid,Result result) {
        FirebaseFirestore db=FirebaseFirestore.getInstance();
        CollectionReference top=db.collection("scores");
        DocumentReference mine=top.document(uid);
        var prefs=app.getSharedPreferences("rush",0);
        if (!prefs.contains("best")) { read(top,uid,result); return; }
        int best=prefs.getInt("best",0);
        // Tranzacția nu poate înlocui un record mai mare cu un scor vechi.
        db.runTransaction(tx->{
            Long previous=tx.get(mine).getLong("score");
            if (previous==null || best>previous)
                tx.set(mine,Collections.singletonMap("score",best));
            return best;
        }).addOnSuccessListener(value->read(top,uid,result))
          .addOnFailureListener(error->result.show(ERROR));
    }

    private static void read(CollectionReference top,String uid,Result result) {
        top.orderBy("score",Query.Direction.DESCENDING).limit(10).get(Source.SERVER)
            .addOnSuccessListener(rows->{
                StringBuilder out=new StringBuilder();
                int rank=1;
                for (DocumentSnapshot row:rows) {
                    String id=row.getId();
                    String who=id.equals(uid) ? "Tu" : "Pilot "+id.substring(0,Math.min(5,id.length()));
                    out.append(rank++).append(".   ").append(who).append("    •    ")
                       .append(row.getLong("score")).append("\n\n");
                }
                result.show(rows.isEmpty() ? "Niciun scor publicat." : out.toString());
            }).addOnFailureListener(error->result.show(ERROR));
    }
}
