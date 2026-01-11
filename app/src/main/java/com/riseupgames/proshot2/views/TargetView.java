package com.riseupgames.proshot2.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import n0.C0286o;
import q0.T;

/* loaded from: classes.dex */
public class TargetView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    Context f4359a;

    /* renamed from: b, reason: collision with root package name */
    Paint f4360b;

    /* renamed from: c, reason: collision with root package name */
    Paint f4361c;

    /* renamed from: d, reason: collision with root package name */
    Path f4362d;

    /* renamed from: e, reason: collision with root package name */
    Path f4363e;

    /* renamed from: f, reason: collision with root package name */
    float f4364f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f4365g;

    class a extends Paint {
        a() {
            setStrokeCap(Paint.Cap.SQUARE);
            setStrokeWidth(TargetView.this.f4364f);
            setAntiAlias(true);
            setStyle(Paint.Style.STROKE);
        }
    }

    class b extends Paint {
        b() {
            setStrokeCap(Paint.Cap.SQUARE);
            setStrokeWidth(TargetView.this.f4364f);
            setAntiAlias(true);
            setStyle(Paint.Style.STROKE);
        }
    }

    public TargetView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4364f = 0.0f;
        this.f4365g = false;
        this.f4359a = context;
        setWillNotDraw(false);
        this.f4364f = T.y(2.0f);
        this.f4362d = new Path();
        this.f4363e = new Path();
        this.f4360b = new a();
        this.f4361c = new b();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f4362d.reset();
        this.f4363e.reset();
        float width = getWidth();
        float height = getHeight();
        float f2 = this.f4364f * 0.5f;
        float fY = (int) T.y(10.0f);
        this.f4362d.moveTo(fY, f2);
        this.f4362d.lineTo(f2, f2);
        this.f4362d.lineTo(f2, fY);
        float f3 = width - fY;
        this.f4362d.moveTo(f3, f2);
        float f4 = width - f2;
        this.f4362d.lineTo(f4, f2);
        this.f4362d.lineTo(f4, fY);
        float f5 = height - fY;
        this.f4362d.moveTo(f4, f5);
        float f6 = height - f2;
        this.f4362d.lineTo(f4, f6);
        this.f4362d.lineTo(f3, f6);
        this.f4362d.moveTo(f2, f5);
        this.f4362d.lineTo(f2, f6);
        this.f4362d.lineTo(fY, f6);
        this.f4360b.setColor(C0286o.f5560B);
        this.f4360b.setAlpha(192);
        canvas.drawPath(this.f4362d, this.f4360b);
        if (this.f4365g) {
            float f7 = width / 11.0f;
            for (float f8 = f7; f8 <= height; f8 += f7) {
                this.f4363e.moveTo(0.0f, f8);
                this.f4363e.lineTo(f8, 0.0f);
                this.f4363e.moveTo(width - 0.0f, f8);
                this.f4363e.lineTo(f8, height - 0.0f);
            }
            this.f4363e.moveTo(0.0f, height - 0.0f);
            this.f4363e.lineTo(width - 0.0f, 0.0f);
            this.f4361c.setColor(C0286o.f5646o);
            canvas.drawPath(this.f4363e, this.f4361c);
        }
    }
}
