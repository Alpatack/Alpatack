package com.alpatack.questapp.ui;

import com.alpatack.questapp.R;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

// Progress ring for level display.
public class RingProgressView extends View {
    private final Paint track = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint arc = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF box = new RectF();
    private float fraction = 0f;

    public RingProgressView(Context c) { super(c); init(c); }
    public RingProgressView(Context c, AttributeSet a) { super(c, a); init(c); }
    public RingProgressView(Context c, AttributeSet a, int s) { super(c, a, s); init(c); }

    private void init(Context c) {
        track.setStyle(Paint.Style.STROKE);
        track.setColor(Color.parseColor("#A996E0"));
        arc.setStyle(Paint.Style.STROKE);
        arc.setStrokeCap(Paint.Cap.ROUND);
        arc.setColor(c.getColor(R.color.purple));
    }

    // Set progress.
    public void setProgress(int current, int max) {
        fraction = max <= 0 ? 0f : Math.max(0f, Math.min(1f, current / (float) max));
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float size = Math.min(getWidth(), getHeight());
        float stroke = size * 0.17f;
        track.setStrokeWidth(stroke);
        arc.setStrokeWidth(stroke);
        float left = (getWidth() - size) / 2f + stroke / 2f;
        float top = (getHeight() - size) / 2f + stroke / 2f;
        box.set(left, top, left + size - stroke, top + size - stroke);
        canvas.drawArc(box, 0, 360, false, track);
        if (fraction > 0f) canvas.drawArc(box, -90, 360f * fraction, false, arc);
    }
}
