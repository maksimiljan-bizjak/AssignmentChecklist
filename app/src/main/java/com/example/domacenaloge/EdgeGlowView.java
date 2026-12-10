package com.example.domacenaloge;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class EdgeGlowView extends View {

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private float progress = 1f;

    public EdgeGlowView(Context context, AttributeSet attrs) {
        super(context, attrs);
        setLayerType(LAYER_TYPE_SOFTWARE, null); // BlurMaskFilter deluje samo tako
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(24);
        paint.setColor(Color.rgb(124, 77, 255));
        paint.setMaskFilter(new BlurMaskFilter(30, BlurMaskFilter.Blur.NORMAL));
    }

    public void play() {
        ValueAnimator animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(1500);
        animator.addUpdateListener(animation -> {
            progress = (float) animation.getAnimatedValue();
            invalidate();
        });
        animator.start();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (progress >= 1f) {
            return;
        }
        paint.setAlpha((int) (255 * (1 - progress)));
        canvas.drawRoundRect(12, 12, getWidth() - 12, getHeight() - 12, 60, 60, paint);
    }
}
