package com.wabugx.full;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView sv = new ScrollView(this);
        LinearLayout ll = new LinearLayout(this);
        ll.setOrientation(LinearLayout.VERTICAL);
        sv.addView(ll);

        addBtn(ll, "CRASH",    CrashService.class);
        addBtn(ll, "SPAM",     SpamService.class);
        addBtn(ll, "DELAY",    DelayService.class);
        addBtn(ll, "INVISIBLE",InvisibleService.class);

        setContentView(sv);
    }

    private void addBtn(LinearLayout parent, String label, Class<?> svc) {
        Button b = new Button(this);
        b.setText(label);
        b.setOnClickListener(v -> {
            Intent i = new Intent(this, svc);
            startForegroundService(i);
        });
        parent.addView(b);
    }
}
