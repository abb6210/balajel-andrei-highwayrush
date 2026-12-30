package ro.balajel.highwayrush;

import android.os.Bundle;

public class InstructionsActivity extends Page {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        page(true);
        label("INSTRUCȚIUNI",26,LIME);
        label("Conduci mașina verde. Cu Stânga și Dreapta schimbi câte o bandă la fiecare apăsare.",18,-1);
        label("Primești un punct când o mașină trece de tine. Dacă ajungeți pe aceeași celulă, ai pierdut.",18,-1);
        label("Adună monedele aurii separat de scor. La fiecare 10 mașini evitate, traficul accelerează.",18,-1);
        label("Restart începe o cursă nouă de la zero.",18,-1);
        button("Înapoi",this::finish);
    }
}
