package com.lytningfocus.app;

import android.os.Bundle;
import androidx.core.view.WindowCompat;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Lets our own web content (now that viewport-fit=cover is set)
        // draw its own black background underneath the status bar and
        // nav bar, instead of Android painting its own default color there.
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
    }
}