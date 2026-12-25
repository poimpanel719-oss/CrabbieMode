package com.example.crabbiemode;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.graphics.Typeface;
import android.os.IBinder;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class OverlayService extends Service {
    private WindowManager wm;
    private View bubble, panel;
    private boolean master = true, characters = false, jump = false;
    private WindowManager.LayoutParams params(int w, int h) {
        return new WindowManager.LayoutParams(w,h,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT);
    }
    private TextView text(String s, int size) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size);
        t.setTextColor(Color.WHITE); t.setTypeface(null, Typeface.BOLD);
        t.setPadding(18,12,18,12); return t;
    }
    private Button button(String s) {
        Button b = new Button(this); b.setText(s); return b;
    }
    @Override public void onCreate() {
        super.onCreate();
        wm = (WindowManager)getSystemService(WINDOW_SERVICE);
        bubble = text("MODE",18);
        bubble.setBackgroundColor(Color.rgb(160,25,35));
        WindowManager.LayoutParams bp = params(-2,-2);
        bp.gravity = Gravity.TOP|Gravity.RIGHT; bp.x=20; bp.y=220;
        wm.addView(bubble,bp);
        bubble.setOnClickListener(v -> showPanel());
    }
    private void showPanel() {
        if (panel != null) { wm.removeView(panel); panel=null; return; }
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(14,14,14,14);
        box.setBackgroundColor(Color.rgb(28,28,32));
        TextView heading=text("CRABBIE MOD MENU",18); box.addView(heading);
        Button masterBtn=button("MASTER: ON"); box.addView(masterBtn);
        Button charBtn=button("CHARACTERS: OFF"); box.addView(charBtn);
        Button jumpBtn=button("INFINITE JUMP: OFF"); box.addView(jumpBtn);
        Button close=button("CLOSE"); box.addView(close);
        masterBtn.setOnClickListener(v->{ master=!master; masterBtn.setText("MASTER: "+(master?"ON":"OFF")); charBtn.setEnabled(master); jumpBtn.setEnabled(master); });
        charBtn.setOnClickListener(v->{ characters=!characters; charBtn.setText("CHARACTERS: "+(characters?"ON":"OFF")); });
        jumpBtn.setOnClickListener(v->{ jump=!jump; jumpBtn.setText("INFINITE JUMP: "+(jump?"ON":"OFF")); });
        close.setOnClickListener(v->{ if(panel!=null){wm.removeView(panel);panel=null;} });
        panel=box;
        WindowManager.LayoutParams pp=params(-2,-2);
        pp.gravity=Gravity.TOP|Gravity.RIGHT; pp.x=20; pp.y=280;
        wm.addView(panel,pp);
    }
    @Override public void onDestroy() {
        if (bubble!=null) wm.removeView(bubble);
        if (panel!=null) wm.removeView(panel);
        super.onDestroy();
    }
    @Override public IBinder onBind(Intent i) { return null; }
}
