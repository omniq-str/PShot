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
public class DriveDialTicks extends AbstractC0614j {

    /* renamed from: g, reason: collision with root package name */
    final float f4328g;

    /* renamed from: h, reason: collision with root package name */
    final float f4329h;

    class a extends Paint {
        a() {
            setAntiAlias(true);
            setStyle(Paint.Style.STROKE);
        }
    }

    public DriveDialTicks(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4328g = T.y(10.0f);
        this.f4329h = T.y(9.0f);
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
        this.f7389b.setStrokeWidth(this.f4328g);
        canvas.drawArc(this.f7391d, 147.5f, 39.5f, false, this.f7389b);
        if (this.f7392e == 0) {
            this.f7389b.setColor(i2);
        } else {
            this.f7389b.setColor(iArgb);
        }
        this.f7389b.setStrokeWidth(this.f4329h);
        canvas.drawArc(this.f7391d, 142.0f, 45.5f, false, this.f7389b);
        this.f7389b.setColor(color);
        this.f7389b.setStrokeWidth(this.f4328g);
        canvas.drawArc(this.f7391d, 188.5f, 33.0f, false, this.f7389b);
        if (this.f7392e == 1) {
            this.f7389b.setColor(i2);
        } else {
            this.f7389b.setColor(iArgb);
        }
        this.f7389b.setStrokeWidth(this.f4329h);
        canvas.drawArc(this.f7391d, 189.0f, 32.0f, false, this.f7389b);
        this.f7389b.setColor(color);
        this.f7389b.setStrokeWidth(this.f4328g);
        canvas.drawArc(this.f7391d, 222.0f, 33.5f, false, this.f7389b);
        if (this.f7392e == 2) {
            this.f7389b.setColor(i2);
        } else {
            this.f7389b.setColor(iArgb);
        }
        this.f7389b.setStrokeWidth(this.f4329h);
        canvas.drawArc(this.f7391d, 222.5f, 32.5f, false, this.f7389b);
        this.f7389b.setColor(color);
        this.f7389b.setStrokeWidth(this.f4328g);
        canvas.drawArc(this.f7391d, 256.0f, 33.5f, false, this.f7389b);
        if (this.f7392e == 3) {
            this.f7389b.setColor(i2);
        } else {
            this.f7389b.setColor(iArgb);
        }
        this.f7389b.setStrokeWidth(this.f4329h);
        canvas.drawArc(this.f7391d, 256.5f, 32.5f, false, this.f7389b);
        this.f7389b.setColor(color);
        this.f7389b.setStrokeWidth(this.f4328g);
        canvas.drawArc(this.f7391d, 290.0f, 36.0f, false, this.f7389b);
        if (this.f7392e == 4) {
            this.f7389b.setColor(i2);
        } else {
            this.f7389b.setColor(iArgb);
        }
        this.f7389b.setStrokeWidth(this.f4329h);
        canvas.drawArc(this.f7391d, 290.5f, 38.0f, false, this.f7389b);
    }
}
