package com.riseupgames.proshot2.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import n0.C0286o;
import q0.T;
import t.AbstractC0630a;

/* loaded from: classes.dex */
public class DottedLineView extends View {

    /* renamed from: a, reason: collision with root package name */
    Context f4323a;

    /* renamed from: b, reason: collision with root package name */
    Paint f4324b;

    /* renamed from: c, reason: collision with root package name */
    Path f4325c;

    /* renamed from: d, reason: collision with root package name */
    float[] f4326d;

    /* renamed from: e, reason: collision with root package name */
    DashPathEffect f4327e;

    public DottedLineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4324b = new Paint();
        this.f4325c = new Path();
        this.f4326d = new float[]{3.0f, 12.0f, 0.75f, 12.0f, 0.75f, 12.0f, 0.75f, 12.0f, 0.75f, 12.0f};
        this.f4327e = new DashPathEffect(this.f4326d, 0.0f);
        this.f4323a = context;
        this.f4324b.setAntiAlias(true);
        this.f4324b.setStrokeWidth(T.y(2.0f));
        this.f4324b.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f4325c.reset();
        float width = getWidth();
        float height = (getHeight() / 2.0f) - (C0286o.f5578K / 2.0f);
        this.f4325c.moveTo(0.0f, height);
        this.f4325c.lineTo(width, height);
        this.f4324b.setColor(AbstractC0630a.j(C0286o.f5560B, 200));
        this.f4324b.setPathEffect(this.f4327e);
        canvas.drawPath(this.f4325c, this.f4324b);
    }
}
