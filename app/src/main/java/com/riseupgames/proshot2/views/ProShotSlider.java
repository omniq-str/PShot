package com.riseupgames.proshot2.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import n0.C0286o;
import q0.T;

/* loaded from: classes.dex */
public class ProShotSlider extends View {

    /* renamed from: a, reason: collision with root package name */
    Context f4350a;

    /* renamed from: b, reason: collision with root package name */
    Paint f4351b;

    /* renamed from: c, reason: collision with root package name */
    RectF f4352c;

    /* renamed from: d, reason: collision with root package name */
    RectF f4353d;

    /* renamed from: e, reason: collision with root package name */
    RectF f4354e;

    /* renamed from: f, reason: collision with root package name */
    float f4355f;

    /* renamed from: g, reason: collision with root package name */
    public int f4356g;

    /* renamed from: h, reason: collision with root package name */
    private float f4357h;

    public ProShotSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4351b = new Paint();
        this.f4355f = 0.5f;
        this.f4356g = 1;
        this.f4357h = 0.0f;
        this.f4350a = context;
        this.f4357h = T.y(5.0f);
        this.f4351b = new Paint();
        this.f4352c = new RectF();
        this.f4353d = new RectF();
        this.f4354e = new RectF();
        this.f4351b.setAntiAlias(true);
        this.f4351b.setStrokeCap(Paint.Cap.ROUND);
        this.f4351b.setStyle(Paint.Style.STROKE);
        this.f4351b.setStrokeWidth(this.f4357h);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        Paint paint = this.f4351b;
        C0286o.h();
        paint.setColor(C0286o.f5560B);
        int i2 = this.f4356g;
        if (i2 == 0 || i2 == 8) {
            float f2 = 1.0f - this.f4355f;
            float f3 = this.f4357h;
            float f4 = (width * 0.5f) + (0.1f * f3);
            canvas.drawLine(f4, (f3 * 1.75f) + ((height - (f3 * 1.75f)) * f2), f4, height, this.f4351b);
            if (this.f4355f == 1.0f) {
                Paint paint2 = this.f4351b;
                C0286o.h();
                paint2.setColor(C0286o.f5560B);
            } else {
                Paint paint3 = this.f4351b;
                C0286o.h();
                paint3.setColor(C0286o.f5646o);
            }
            canvas.drawLine(f4, 0.0f, f4, (height - (this.f4357h * 1.25f)) * f2, this.f4351b);
            return;
        }
        float f5 = this.f4357h;
        float f6 = (height * 0.5f) + (0.1f * f5);
        canvas.drawLine(0.0f, f6, (width - (f5 * 1.25f)) * this.f4355f, f6, this.f4351b);
        if (this.f4355f == 1.0f) {
            Paint paint4 = this.f4351b;
            C0286o.h();
            paint4.setColor(C0286o.f5560B);
        } else {
            Paint paint5 = this.f4351b;
            C0286o.h();
            paint5.setColor(C0286o.f5646o);
        }
        float f7 = this.f4357h;
        canvas.drawLine((f7 * 1.75f) + ((width - (f7 * 1.75f)) * this.f4355f), f6, width, f6, this.f4351b);
    }

    public void setPercent(float f2) {
        this.f4355f = f2;
        invalidate();
    }
}
