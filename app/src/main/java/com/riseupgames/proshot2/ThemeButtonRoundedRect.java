package com.riseupgames.proshot2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import n0.C0286o;
import q0.T;

/* loaded from: classes.dex */
public class ThemeButtonRoundedRect extends View {

    /* renamed from: a, reason: collision with root package name */
    Context f4080a;

    /* renamed from: b, reason: collision with root package name */
    Paint f4081b;

    /* renamed from: c, reason: collision with root package name */
    int f4082c;

    /* renamed from: d, reason: collision with root package name */
    boolean f4083d;

    public ThemeButtonRoundedRect(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4081b = new Paint();
        this.f4082c = -16777216;
        this.f4083d = false;
        this.f4080a = context;
        Paint paint = new Paint();
        this.f4081b = paint;
        paint.setAntiAlias(true);
        this.f4081b.setStyle(Paint.Style.FILL);
    }

    public int getColor() {
        return this.f4082c;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        int iY = (int) T.y(2.75f);
        int iY2 = (int) T.y(getResources().getDimension(R.dimen.cornerRadius));
        this.f4081b.setColor(this.f4082c);
        float f2 = C0286o.f5578K;
        float f3 = iY;
        float f4 = width;
        float f5 = height;
        float f6 = iY2;
        canvas.drawRoundRect(f2 + f3, f2 + f3, (f4 - f2) - f3, (f5 - f2) - f3, f6, f6, this.f4081b);
        if (this.f4083d) {
            this.f4081b.setColor(Color.argb(64, 0, 0, 0));
            float f7 = f4 * 0.5f;
            float f8 = f5 * 0.5f;
            canvas.drawCircle(f7, f8, 0.31f * f5, this.f4081b);
            this.f4081b.setColor(-16777216);
            this.f4081b.setStrokeWidth(C0286o.f5578K * 2.0f);
            this.f4081b.setStrokeCap(Paint.Cap.ROUND);
            float f9 = 0.6f * f5;
            canvas.drawLine(f4 * 0.375f, f8, f7, f9, this.f4081b);
            canvas.drawLine(f7, f9, f4 * 0.625f, f5 * 0.4f, this.f4081b);
        }
    }

    public void setColor(int i2) {
        this.f4082c = i2;
        invalidate();
    }

    @Override // android.view.View
    public void setSelected(boolean z2) {
        this.f4083d = z2;
        invalidate();
    }
}
