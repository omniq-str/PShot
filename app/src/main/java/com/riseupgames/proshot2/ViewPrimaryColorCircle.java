package com.riseupgames.proshot2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import n0.C0286o;

/* loaded from: classes.dex */
public class ViewPrimaryColorCircle extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private Paint f4112a;

    /* renamed from: b, reason: collision with root package name */
    Context f4113b;

    public ViewPrimaryColorCircle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4113b = context;
        Paint paint = new Paint();
        this.f4112a = paint;
        paint.setColor(C0286o.f5650q);
        this.f4112a.setAntiAlias(true);
        setWillNotDraw(false);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        this.f4112a.setStrokeCap(Paint.Cap.BUTT);
        this.f4112a.setColor(C0286o.f5560B);
        this.f4112a.setStyle(Paint.Style.FILL);
        float f2 = width / 2.0f;
        canvas.drawCircle(f2, height / 2.0f, f2, this.f4112a);
    }
}
