package com.example.test;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class WaveView extends View {
    private Paint paint;
    private float phase = 0;
    private boolean isPlaying = false;

    public WaveView(Context context, AttributeSet attrs) {
        super(context, attrs);
        paint = new Paint();
        paint.setColor(0xFF00BFFF);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(5);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isPlaying) return;

        int width = getWidth();
        int height = getHeight();
        float amplitude = height / 4f;
        float frequency = (float) (2 * Math.PI / width);

        for (int x = 0; x < width; x += 10) {
            float y = (float) (amplitude * Math.sin(frequency * x + phase)) + height / 2f;
            canvas.drawCircle(x, y, 5, paint);
        }

        phase += 0.1f;
        postInvalidateDelayed(16);
    }

    public void startAnimation() {
        isPlaying = true;
        invalidate();
    }

    public void stopAnimation() {
        isPlaying = false;
        invalidate();
    }
}
