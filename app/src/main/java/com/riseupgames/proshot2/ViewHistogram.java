package com.riseupgames.proshot2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import androidx.fragment.app.AbstractActivityC0157u;
import java.util.Arrays;
import n0.C0286o;
import q0.T;

/* loaded from: classes.dex */
public class ViewHistogram extends View {

    /* renamed from: a, reason: collision with root package name */
    Context f4103a;

    /* renamed from: b, reason: collision with root package name */
    Paint f4104b;

    /* renamed from: c, reason: collision with root package name */
    Paint f4105c;

    /* renamed from: d, reason: collision with root package name */
    Path f4106d;

    /* renamed from: e, reason: collision with root package name */
    Path f4107e;

    /* renamed from: f, reason: collision with root package name */
    int[] f4108f;

    /* renamed from: g, reason: collision with root package name */
    int f4109g;

    class a extends Paint {
        a() {
            setStrokeCap(Paint.Cap.ROUND);
            setAntiAlias(false);
        }
    }

    class b extends Paint {
        b() {
            setStrokeCap(Paint.Cap.SQUARE);
            setStrokeWidth(T.y(1.0f));
            setAntiAlias(true);
        }
    }

    public ViewHistogram(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4106d = new Path();
        this.f4107e = new Path();
        this.f4108f = null;
        this.f4109g = 1;
        this.f4103a = context;
        this.f4106d = new Path();
        this.f4104b = new a();
        this.f4105c = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        invalidate();
    }

    public void b() {
        int[] iArr = this.f4108f;
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        Arrays.fill(iArr, 0);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        this.f4107e.reset();
        float fY = T.y(getResources().getDimension(R.dimen.cornerRadius) / 2.0f);
        float fY2 = T.y(1.0f);
        float f2 = width - fY2;
        float f3 = f2 - fY2;
        float f4 = fY - fY2;
        this.f4107e.moveTo(f3, f4);
        float f5 = f2 - fY;
        this.f4107e.quadTo(f3, fY2, f5 - fY2, fY2);
        this.f4107e.lineTo(fY, fY2);
        this.f4107e.quadTo(fY2, fY2, fY2, fY);
        float f6 = (height - fY) - fY2;
        this.f4107e.lineTo(fY2, f6);
        float f7 = height - fY2;
        this.f4107e.quadTo(fY2, f7, f4, f7);
        this.f4107e.lineTo(f5, f7);
        this.f4107e.quadTo(f3, f7, f3, f6);
        this.f4107e.lineTo(f3, f4);
        this.f4105c.setStyle(Paint.Style.FILL);
        this.f4105c.setColor(C0286o.f5652r);
        canvas.drawPath(this.f4107e, this.f4105c);
        float fY3 = T.y(2.0f);
        this.f4106d.reset();
        float f8 = 0.0f;
        this.f4106d.moveTo(0.0f, height - fY3);
        this.f4104b.setStrokeWidth(T.y(1.25f));
        if (this.f4108f == null) {
            return;
        }
        float f9 = height - C0286o.f5578K;
        int strokeWidth = ((int) this.f4104b.getStrokeWidth()) + ((int) fY3);
        int i2 = 0;
        if (C0286o.f5642m.e("HISTOGRAM_TYPE") == 1) {
            float f10 = strokeWidth;
            float f11 = f9 - fY3;
            this.f4106d.moveTo(f10, f11);
            while (true) {
                if (i2 >= this.f4108f.length) {
                    float f12 = width - f10;
                    this.f4106d.lineTo(f12, f8);
                    this.f4106d.lineTo(f12, f11);
                    this.f4104b.setColor(C0286o.f5646o);
                    this.f4104b.setStyle(Paint.Style.FILL);
                    canvas.drawPath(this.f4106d, this.f4104b);
                    this.f4104b.setStrokeWidth(C0286o.f5578K);
                    this.f4104b.setColor(-1);
                    this.f4104b.setStyle(Paint.Style.STROKE);
                    canvas.drawPath(this.f4106d, this.f4104b);
                    return;
                }
                int length = ((int) (i2 * ((width - (fY3 * 2.0f)) / r5.length))) + strokeWidth;
                float fMax = Math.max(f11 - (r5[i2] / 1.2f), ((int) this.f4104b.getStrokeWidth()) + fY3);
                this.f4106d.lineTo(length, fMax);
                i2++;
                f8 = fMax;
            }
        } else if (C0286o.f5642m.e("HISTOGRAM_TYPE") == 2) {
            while (true) {
                if (i2 >= this.f4108f.length) {
                    this.f4104b.setColor(-1);
                    this.f4104b.setStyle(Paint.Style.FILL_AND_STROKE);
                    canvas.drawPath(this.f4106d, this.f4104b);
                    return;
                } else {
                    float length2 = ((int) (i2 * ((width - (fY3 * 2.0f)) / r5.length))) + strokeWidth;
                    float f13 = f9 - fY3;
                    this.f4106d.moveTo(length2, f13);
                    this.f4106d.lineTo(length2, Math.max(f13 - (this.f4108f[i2] / 1.2f), ((int) this.f4104b.getStrokeWidth()) + fY3));
                    i2++;
                }
            }
        } else {
            if (C0286o.f5642m.e("HISTOGRAM_TYPE") != 3) {
                return;
            }
            while (true) {
                if (i2 >= this.f4108f.length) {
                    this.f4104b.setColor(-1);
                    this.f4104b.setStyle(Paint.Style.FILL_AND_STROKE);
                    canvas.drawPath(this.f4106d, this.f4104b);
                    return;
                } else {
                    float f14 = (f9 - fY3) - (r5[i2] / 1.2f);
                    float length3 = ((int) (i2 * ((width - (fY3 * 2.0f)) / r5.length))) + strokeWidth;
                    this.f4106d.moveTo(length3, Math.max(f14, (int) this.f4104b.getStrokeWidth()));
                    this.f4106d.lineTo(length3, Math.max(f14, ((int) this.f4104b.getStrokeWidth()) + fY3));
                    i2++;
                }
            }
        }
    }

    public void setData(int[] iArr) {
        this.f4108f = iArr;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            ((AbstractActivityC0157u) this.f4103a).runOnUiThread(new Runnable() { // from class: n0.U
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5515a.c();
                }
            });
        } else {
            invalidate();
        }
    }

    public void setOrientation(int i2) {
        this.f4109g = i2;
        invalidate();
    }
}
