package com.riseupgames.proshot2.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import n0.C0286o;

/* loaded from: classes.dex */
public class ModeDialBGCircleView extends View {

    /* renamed from: a, reason: collision with root package name */
    Context f4331a;

    /* renamed from: b, reason: collision with root package name */
    private Paint f4332b;

    /* renamed from: c, reason: collision with root package name */
    float[] f4333c;

    /* renamed from: d, reason: collision with root package name */
    DashPathEffect f4334d;

    public ModeDialBGCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4332b = new Paint();
        this.f4333c = new float[]{0.75f, 12.0f, 0.75f, 12.0f, 0.75f, 12.0f, 0.75f, 12.0f, 4.0f, 12.0f};
        this.f4334d = new DashPathEffect(this.f4333c, 0.0f);
        this.f4331a = context;
        this.f4332b.setAntiAlias(true);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        this.f4332b.setColor(C0286o.f5650q);
        this.f4332b.setColor(C0286o.f5662w);
        this.f4332b.setStyle(Paint.Style.FILL);
        float f2 = width / 2.0f;
        float f3 = height / 2.0f;
        canvas.drawCircle(f2, f3, f2, this.f4332b);
        this.f4332b.setColor(C0286o.f5646o);
        this.f4332b.setStyle(Paint.Style.STROKE);
        this.f4332b.setStrokeWidth(C0286o.f5578K * 2.5f);
        this.f4332b.setPathEffect(this.f4334d);
        canvas.drawCircle(f2, f3, f2 - (C0286o.f5578K * 13.5f), this.f4332b);
    }
}
