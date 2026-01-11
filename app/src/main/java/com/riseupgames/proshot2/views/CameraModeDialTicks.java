package com.riseupgames.proshot2.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import n0.C0286o;
import q0.T;
import s0.AbstractC0614j;

/* loaded from: classes.dex */
public class CameraModeDialTicks extends AbstractC0614j {

    /* renamed from: g, reason: collision with root package name */
    final float f4320g;

    /* renamed from: h, reason: collision with root package name */
    final float f4321h;

    class a extends Paint {
        a() {
            setAntiAlias(true);
            setStyle(Paint.Style.STROKE);
        }
    }

    public CameraModeDialTicks(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4320g = T.y(10.0f);
        this.f4321h = T.y(9.0f);
        this.f7388a = context;
        this.f7389b = new a();
        this.f7390c = new RectF();
        this.f7391d = new RectF();
        this.f7393f = 5;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        float f2 = width / 2.0f;
        float fY = f2 - T.y(5.75f);
        float fY2 = (f2 - T.y(6.25f)) + (T.y(1.0f) / 2.0f);
        float f3 = height / 2.0f;
        this.f7390c.set(f2 - fY, f3 - fY, f2 + fY, fY + f3);
        this.f7391d.set(f2 - fY2, f3 - fY2, f2 + fY2, f3 + fY2);
        C0286o.h();
        int i2 = C0286o.f5650q;
        int color = Color.parseColor("#222222");
        int iArgb = Color.argb(100, Color.red(C0286o.f5650q), Color.green(C0286o.f5650q), Color.blue(C0286o.f5650q));
        this.f7389b.setColor(color);
        this.f7389b.setStrokeWidth(this.f4320g);
        canvas.drawArc(this.f7391d, 122.5f, 36.0f, false, this.f7389b);
        if (this.f7392e == 4) {
            this.f7389b.setColor(i2);
        } else {
            this.f7389b.setColor(iArgb);
        }
        this.f7389b.setStrokeWidth(this.f4321h);
        canvas.drawArc(this.f7391d, 123.0f, 37.5f, false, this.f7389b);
        this.f7389b.setColor(color);
        this.f7389b.setStrokeWidth(this.f4320g);
        canvas.drawArc(this.f7391d, 161.5f, 33.5f, false, this.f7389b);
        if (this.f7392e == 3) {
            this.f7389b.setColor(i2);
        } else {
            this.f7389b.setColor(iArgb);
        }
        this.f7389b.setStrokeWidth(this.f4321h);
        canvas.drawArc(this.f7391d, 162.0f, 32.5f, false, this.f7389b);
        this.f7389b.setColor(color);
        this.f7389b.setStrokeWidth(this.f4320g);
        canvas.drawArc(this.f7391d, 195.5f, 33.25f, false, this.f7389b);
        if (this.f7392e == 2) {
            this.f7389b.setColor(i2);
        } else {
            this.f7389b.setColor(iArgb);
        }
        this.f7389b.setStrokeWidth(this.f4321h);
        canvas.drawArc(this.f7391d, 196.0f, 32.25f, false, this.f7389b);
        this.f7389b.setColor(color);
        this.f7389b.setStrokeWidth(this.f4320g);
        canvas.drawArc(this.f7391d, 229.25f, 33.25f, false, this.f7389b);
        if (this.f7392e == 1) {
            this.f7389b.setColor(i2);
        } else {
            this.f7389b.setColor(iArgb);
        }
        this.f7389b.setStrokeWidth(this.f4321h);
        this.f7389b.setStyle(Paint.Style.STROKE);
        canvas.drawArc(this.f7391d, 229.75f, 32.25f, false, this.f7389b);
        this.f7389b.setColor(color);
        this.f7389b.setStrokeWidth(this.f4320g);
        canvas.drawArc(this.f7391d, 263.0f, 39.0f, false, this.f7389b);
        if (this.f7392e == 0) {
            this.f7389b.setColor(i2);
        } else {
            this.f7389b.setColor(iArgb);
        }
        this.f7389b.setStrokeWidth(this.f4321h);
        canvas.drawArc(this.f7391d, 263.5f, 42.5f, false, this.f7389b);
    }
}
