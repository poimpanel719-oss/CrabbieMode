package com.example.crabbiemode;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final int REQUEST_OVERLAY = 100;
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(32,48,32,32);
        root.setBackgroundColor(0xFF151515);
        TextView title = new TextView(this);
        title.setText("CRABBIE MODE MENU");
        title.setTextColor(0xFFFFFFFF); title.setTextSize(24);
        root.addView(title);
        TextView info = new TextView(this);
        info.setText("Floating interface starter\nThis app only displays controls. It does not modify Crabbie Minigames.");
        info.setTextColor(0xFFCCCCCC); info.setTextSize(15);
        root.addView(info);
        Button start = new Button(this);
        start.setText("ACTIVATE FLOATING MODE");
        root.addView(start);
        Button stop = new Button(this);
        stop.setText("STOP FLOATING MODE");
        root.addView(stop);
        start.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                Intent i = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName()));
                startActivityForResult(i, REQUEST_OVERLAY);
            } else {
                startService(new Intent(this, OverlayService.class));
            }
        });
        stop.setOnClickListener(v -> stopService(new Intent(this, OverlayService.class)));
        setContentView(root);
    }
    @Override protected void onActivityResult(int r, int c, Intent d) {
        super.onActivityResult(r,c,d);
        if (r == REQUEST_OVERLAY && Settings.canDrawOverlays(this))
            startService(new Intent(this, OverlayService.class));
    }
}
