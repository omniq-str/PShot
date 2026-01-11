package com.riseupgames.proshot2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import n0.C0286o;
import q0.T;

/* loaded from: classes.dex */
public class ViewCameraButton extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private Paint f4084a;

    /* renamed from: b, reason: collision with root package name */
    Context f4085b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4086c;

    /* renamed from: d, reason: collision with root package name */
    boolean f4087d;

    /* renamed from: e, reason: collision with root package name */
    float f4088e;

    /* renamed from: f, reason: collision with root package name */
    RectF f4089f;

    /* renamed from: g, reason: collision with root package name */
    RectF f4090g;

    public ViewCameraButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4086c = false;
        this.f4087d = false;
        this.f4088e = 0.0f;
        this.f4089f = new RectF();
        this.f4090g = new RectF();
        this.f4085b = context;
        Paint paint = new Paint();
        this.f4084a = paint;
        paint.setColor(C0286o.f5650q);
        this.f4084a.setAntiAlias(true);
        setWillNotDraw(false);
    }

    public void a() {
        this.f4087d = true;
        invalidate();
    }

    public void b() {
        this.f4087d = false;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        int i2 = C0286o.f5574I;
        if (this.f4086c) {
            i2 = 0;
        }
        this.f4084a.setStrokeCap(Paint.Cap.BUTT);
        float f2 = width / 2.0f;
        float fY = f2 - T.y(3.0f);
        float f3 = height / 2.0f;
        if (this.f4087d) {
            this.f4084a.setStrokeWidth(C0286o.f5578K * 2.25f);
            this.f4084a.setColor(C0286o.f5560B);
            this.f4084a.setAlpha(96);
            this.f4084a.setStyle(Paint.Style.STROKE);
            this.f4084a.setStrokeCap(Paint.Cap.ROUND);
            this.f4089f.set(f2 - fY, f3 - fY, f2 + fY, f3 + fY);
            canvas.drawArc(this.f4089f, 0.0f, 360.0f, false, this.f4084a);
            this.f4084a.setColor(C0286o.f5650q);
            this.f4084a.setAlpha(255);
            canvas.drawArc(this.f4089f, 270.0f, this.f4088e * 360.0f, false, this.f4084a);
            return;
        }
        if (i2 == 0) {
            this.f4084a.setStrokeWidth(C0286o.f5578K * 1.95f);
            this.f4084a.setColor(C0286o.f5560B);
            this.f4084a.setAlpha(128);
            this.f4084a.setStyle(Paint.Style.STROKE);
            this.f4084a.setStrokeCap(Paint.Cap.ROUND);
            this.f4089f.set(f2 - fY, f3 - fY, f2 + fY, f3 + fY);
            canvas.drawArc(this.f4089f, 0.0f, 360.0f, false, this.f4084a);
            return;
        }
        if (i2 == 1) {
            this.f4084a.setStrokeWidth(C0286o.f5578K * 2.0f);
            this.f4084a.setColor(-1);
            this.f4084a.setAlpha(255);
            this.f4084a.setStyle(Paint.Style.STROKE);
            this.f4084a.setStrokeCap(Paint.Cap.ROUND);
            this.f4089f.set(f2 - fY, f3 - fY, f2 + fY, f3 + fY);
            canvas.drawArc(this.f4089f, 0.0f, 360.0f, false, this.f4084a);
            return;
        }
        if (i2 == 2) {
            float fY2 = fY + T.y(1.0f);
            this.f4084a.setPathEffect(new DashPathEffect(new float[]{C0286o.f5578K * 1.5f, T.y(3.0f)}, 0.0f));
            this.f4084a.setStrokeWidth(C0286o.f5578K * 3.0f);
            this.f4084a.setColor(C0286o.f5560B);
            this.f4084a.setStyle(Paint.Style.STROKE);
            this.f4089f.set(f2 - fY2, f3 - fY2, f2 + fY2, f3 + fY2);
            canvas.drawArc(this.f4089f, 90.0f, 360.0f, false, this.f4084a);
            this.f4084a.setPathEffect(null);
            return;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                return;
            }
            float fY3 = fY + T.y(1.0f);
            this.f4084a.setPathEffect(new DashPathEffect(new float[]{C0286o.f5578K * 1.5f, T.y(3.0f)}, 0.0f));
            this.f4084a.setStrokeWidth(C0286o.f5578K * 3.0f);
            this.f4084a.setColor(C0286o.f5560B);
            this.f4084a.setAlpha(192);
            this.f4084a.setStyle(Paint.Style.STROKE);
            this.f4089f.set(f2 - fY3, f3 - fY3, f2 + fY3, f3 + fY3);
            canvas.drawArc(this.f4089f, 0.0f, 360.0f, false, this.f4084a);
            this.f4084a.setPathEffect(null);
            return;
        }
        float fY4 = fY + T.y(0.5f);
        this.f4084a.setStrokeWidth(C0286o.f5578K * 2.0f);
        this.f4084a.setColor(C0286o.f5560B);
        this.f4084a.setAlpha(192);
        this.f4084a.setStyle(Paint.Style.STROKE);
        this.f4084a.setStrokeCap(Paint.Cap.ROUND);
        this.f4089f.set(f2 - fY4, f3 - fY4, f2 + fY4, f3 + fY4);
        float f4 = 52;
        canvas.drawArc(this.f4089f, 8, f4, false, this.f4084a);
        canvas.drawArc(this.f4089f, 68, f4, false, this.f4084a);
        canvas.drawArc(this.f4089f, 128, f4, false, this.f4084a);
        canvas.drawArc(this.f4089f, 188, f4, false, this.f4084a);
        canvas.drawArc(this.f4089f, 248, f4, false, this.f4084a);
        canvas.drawArc(this.f4089f, 308, f4, false, this.f4084a);
    }

    public void setCountdownPercent(float f2) {
        this.f4088e = 1.0f - f2;
        invalidate();
    }

    public void setIgnoreDriveMode(boolean z2) {
        this.f4086c = z2;
        invalidate();
    }
}
