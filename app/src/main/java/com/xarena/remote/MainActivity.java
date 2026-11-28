package com.xarena.remote;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 50, 30, 30);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("XARENA PHONE CONTROL");
        title.setTextSize(24);
        title.setTextColor(Color.BLACK);
        title.setGravity(Gravity.CENTER);

        TextView status = new TextView(this);
        status.setText("Status: Disconnected");
        status.setTextSize(18);
        status.setTextColor(Color.DKGRAY);
        status.setGravity(Gravity.CENTER);

        Button connect = new Button(this);
        connect.setText("Connect");

        Button disconnect = new Button(this);
        disconnect.setText("Disconnect");

        connect.setOnClickListener(v ->
            status.setText("Status: Waiting for permission")
        );

        disconnect.setOnClickListener(v ->
            status.setText("Status: Disconnected")
        );

        layout.addView(title);
        layout.addView(status);
        layout.addView(connect);
        layout.addView(disconnect);

        setContentView(layout);
    }
}
