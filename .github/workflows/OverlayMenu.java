package com.example.ffoverlay;

import android.content.Context;
import android.graphics.PixelFormat;
import android.view.GestureDetector;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;

public class OverlayMenu {
    private WindowManager windowManager;
    private View menuView;
    private GestureDetector gestureDetector;

    public OverlayMenu(Context context) {
        windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        
        // Tạo view menu
        menuView = new TextView(context);
        ((TextView) menuView).setText("Menu FF");
        menuView.setBackgroundColor(0x80000000); // Nền bán trong suốt
        menuView.setLayoutParams(new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ));
        
        // Thêm vào màn hình
        windowManager.addView(menuView, new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            200, 200, // Vị trí ban đầu
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ));

        // Bắt sự kiện chạm 4 ngón (cần thư viện bên thứ 3 hoặc custom gesture detector phức tạp hơn)
        // Ở đây là ví dụ đơn giản: chạm đúp để toggle menu
        gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onDoubleTap(MotionEvent e) {
                // Toggle hiển thị menu
                menuView.setVisibility(menuView.getVisibility() == View.VISIBLE ? View.GONE : View.VISIBLE);
                return true;
            }
        });
        
        menuView.setOnTouchListener((v, event) -> gestureDetector.onTouchEvent(event));
    }
}
