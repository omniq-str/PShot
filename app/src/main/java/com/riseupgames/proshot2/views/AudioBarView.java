package com.riseupgames.proshot2.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import n0.C0286o;

/* loaded from: classes.dex */
public class AudioBarView extends View {

    /* renamed from: a, reason: collision with root package name */
    Context f4301a;

    /* renamed from: b, reason: collision with root package name */
    Paint f4302b;

    /* renamed from: c, reason: collision with root package name */
    Path f4303c;

    /* renamed from: d, reason: collision with root package name */
    final float f4304d;

    /* renamed from: e, reason: collision with root package name */
    float f4305e;

    /* renamed from: f, reason: collision with root package name */
    float f4306f;

    /* renamed from: g, reason: collision with root package name */
    int f4307g;

    /* renamed from: h, reason: collision with root package name */
    float f4308h;

    /* renamed from: i, reason: collision with root package name */
    float f4309i;

    /* renamed from: j, reason: collision with root package name */
    public int f4310j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f4311k;

    /* renamed from: l, reason: collision with root package name */
    int[] f4312l;

    public AudioBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4302b = new Paint();
        this.f4303c = new Path();
        this.f4304d = 30.0f;
        this.f4305e = 0.0f;
        this.f4306f = 0.0f;
        this.f4307g = -1;
        this.f4308h = 0.0f;
        this.f4309i = 0.0f;
        this.f4310j = 1;
        this.f4311k = false;
        this.f4312l = new int[]{-1, -1, -1, -1, Color.argb(255, 255, 224, 0), -65536};
        this.f4301a = context;
        this.f4302b.setAntiAlias(true);
        this.f4302b.setStrokeCap(Paint.Cap.BUTT);
        this.f4302b.setStyle(Paint.Style.STROKE);
        float f2 = C0286o.f5578K;
        this.f4305e = 1.9f * f2;
        this.f4306f = f2 * 1.0f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f2;
        float f3;
        super.onDraw(canvas);
        this.f4303c.reset();
        float width = getWidth();
        float height = getHeight();
        float f4 = this.f4305e;
        float f5 = (width - (f4 * 29.0f)) / 30.0f;
        float f6 = f5 + f4;
        float f7 = this.f4306f;
        float f8 = (height - (f7 / 2.0f)) / 2.0f;
        int i2 = this.f4310j;
        float f9 = 0.0f;
        if (i2 == 0 || i2 == 8) {
            float f10 = (height - (29.0f * f4)) / 30.0f;
            float f11 = f4 + f10;
            float f12 = (width - (f7 / 2.0f)) / 2.0f;
            this.f4303c.moveTo(f12, 0.0f);
            while (true) {
                f2 = this.f4308h;
                if (f9 >= (height - f11) * f2) {
                    break;
                }
                this.f4303c.lineTo(f12, f9 + f10);
                f9 += f11;
                this.f4303c.moveTo(f12, f9);
            }
            if (f2 == 1.0f) {
                this.f4303c.lineTo(f12, height * f2);
            }
            this.f4302b.setStrokeWidth(width - this.f4306f);
            if (!this.f4311k) {
                this.f4302b.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getHeight(), this.f4312l, (float[]) null, Shader.TileMode.CLAMP));
            }
        } else {
            this.f4303c.moveTo(0.0f, f8);
            while (true) {
                f3 = this.f4308h;
                if (f9 >= (width - f6) * f3) {
                    break;
                }
                this.f4303c.lineTo(f9 + f5, f8);
                f9 += f6;
                this.f4303c.moveTo(f9, f8);
            }
            if (f3 == 1.0f) {
                this.f4303c.lineTo(width * f3, f8);
            }
            this.f4302b.setStrokeWidth(height - this.f4306f);
            if (!this.f4311k) {
                this.f4302b.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, this.f4312l, (float[]) null, Shader.TileMode.CLAMP));
            }
        }
        this.f4302b.setColor(this.f4307g);
        canvas.drawPath(this.f4303c, this.f4302b);
    }

    public void setProgress(float f2) {
        float f3 = (int) (30.0f * f2);
        if (this.f4309i != f3) {
            this.f4308h = f2;
            this.f4309i = f3;
            invalidate();
        }
    }

    public void setTickColor(int i2) {
        this.f4307g = i2;
        invalidate();
    }
}
