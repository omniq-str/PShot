package com.riseupgames.proshot2.views;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import java.util.Timer;
import n0.C0286o;

/* loaded from: classes.dex */
public class AutoFitTextureView extends TextureView {

    /* renamed from: a, reason: collision with root package name */
    private int f4313a;

    /* renamed from: b, reason: collision with root package name */
    private int f4314b;

    /* renamed from: c, reason: collision with root package name */
    private Handler f4315c;

    /* renamed from: d, reason: collision with root package name */
    Timer f4316d;

    /* renamed from: e, reason: collision with root package name */
    float f4317e;

    /* renamed from: f, reason: collision with root package name */
    float f4318f;

    /* renamed from: g, reason: collision with root package name */
    int f4319g;

    public AutoFitTextureView(Context context) {
        this(context, null);
    }

    public void a(int i2, int i3) {
        if (i2 < 0 || i3 < 0) {
            throw new IllegalArgumentException("Size cannot be negative.");
        }
        this.f4313a = i2;
        this.f4314b = i3;
        requestLayout();
    }

    public float getAspectRatio() {
        return this.f4313a / this.f4314b;
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        int i4;
        super.onMeasure(i2, i3);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int i5 = this.f4313a;
        if (i5 == 0 || (i4 = this.f4314b) == 0) {
            setMeasuredDimension(size, size2);
        } else if (size < (size2 * i5) / i4) {
            setMeasuredDimension(size, (i4 * size) / i5);
        } else {
            setMeasuredDimension((i5 * size2) / i4, size2);
        }
    }

    public AutoFitTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AutoFitTextureView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4313a = 0;
        this.f4314b = 0;
        this.f4316d = new Timer();
        this.f4317e = 0.0f;
        this.f4318f = C0286o.f5602W / 1000.0f;
        this.f4319g = 16;
        this.f4315c = new Handler();
    }
}
