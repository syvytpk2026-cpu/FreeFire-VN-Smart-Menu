package com.example.ffoverlay;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Kiểm tra quyền Accessibility
        if (!Settings.canDrawOverlays(this)) {
            Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, 
                android.net.Uri.parse("package:" + getPackageName()));
            startActivity(intent);
        }
        // Khởi động service nền
        startService(new Intent(this, FFService.class));
    }
}
