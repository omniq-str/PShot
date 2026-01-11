package com.riseupgames.proshot2.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.riseupgames.proshot2.R;
import n0.C0286o;
import q0.T;

/* loaded from: classes.dex */
public class PopupBackground extends FrameLayout {

    /* renamed from: i, reason: collision with root package name */
    public static int f4335i = 0;

    /* renamed from: j, reason: collision with root package name */
    public static int f4336j = 1;

    /* renamed from: k, reason: collision with root package name */
    public static int f4337k = 2;

    /* renamed from: l, reason: collision with root package name */
    public static int f4338l = 3;

    /* renamed from: m, reason: collision with root package name */
    public static int f4339m = 4;

    /* renamed from: n, reason: collision with root package name */
    public static int f4340n = 7;

    /* renamed from: a, reason: collision with root package name */
    Context f4341a;

    /* renamed from: b, reason: collision with root package name */
    private int f4342b;

    /* renamed from: c, reason: collision with root package name */
    final Path f4343c;

    /* renamed from: d, reason: collision with root package name */
    Paint f4344d;

    /* renamed from: e, reason: collision with root package name */
    final int f4345e;

    /* renamed from: f, reason: collision with root package name */
    int f4346f;

    /* renamed from: g, reason: collision with root package name */
    public int f4347g;

    /* renamed from: h, reason: collision with root package name */
    int f4348h;

    class a extends Paint {
        a() {
            setStrokeCap(Paint.Cap.SQUARE);
            setStrokeWidth(T.y(1.0f));
            setAntiAlias(true);
        }
    }

    public PopupBackground(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4343c = new Path();
        this.f4345e = -99999;
        this.f4346f = f4336j;
        this.f4347g = -1;
        this.f4348h = -1;
        this.f4341a = context;
        setWillNotDraw(false);
        this.f4342b = -99999;
        this.f4344d = new a();
    }

    public void a() {
        this.f4342b = -99999;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (this.f4347g == -1) {
            C0286o.h();
            this.f4347g = C0286o.f5646o;
        }
        if (this.f4348h == -1) {
            C0286o.h();
            this.f4348h = C0286o.f5652r;
        }
        this.f4344d.setStyle(Paint.Style.FILL);
        this.f4344d.setColor(this.f4348h);
        this.f4343c.reset();
        float fY = T.y(getResources().getDimension(R.dimen.cornerRadius));
        float fY2 = T.y(8.0f);
        float fY3 = T.y(f4340n);
        float fC = T.C(3.0f, this.f4341a);
        int i2 = this.f4346f;
        if (i2 == f4338l) {
            float f2 = width - fY3;
            float f3 = f2 - fC;
            float f4 = fY - fC;
            this.f4343c.moveTo(f3, f4);
            float f5 = f2 - fY;
            this.f4343c.quadTo(f3, fC, f5 - fC, fC);
            this.f4343c.lineTo(fY, fC);
            this.f4343c.quadTo(fC, fC, fC, fY);
            float f6 = (height - fY) - fC;
            this.f4343c.lineTo(fC, f6);
            float f7 = height - fC;
            this.f4343c.quadTo(fC, f7, f4, f7);
            this.f4343c.lineTo(f5, f7);
            this.f4343c.quadTo(f3, f7, f3, f6);
            float fY4 = (height / 2.0f) + T.y(this.f4342b);
            this.f4343c.lineTo(f3, fY4 + fY2);
            this.f4343c.lineTo(width - fC, fY4);
            this.f4343c.lineTo(f3, fY4 - fY2);
            this.f4343c.lineTo(f3, fY);
        } else if (i2 == f4337k) {
            float f8 = fY3 + fC;
            float f9 = fY + fC;
            this.f4343c.moveTo(f8, f9);
            float f10 = fY3 + fY;
            this.f4343c.quadTo(f8, fC, f10 + fC, fC);
            float f11 = width - fY;
            this.f4343c.lineTo(f11, fC);
            float f12 = width - fC;
            this.f4343c.quadTo(f12, fC, f12, f9);
            float f13 = (height - fY) - fC;
            this.f4343c.lineTo(f12, f13);
            float f14 = height - fC;
            this.f4343c.quadTo(f12, f14, f11 - fC, f14);
            this.f4343c.lineTo(f10, f14);
            this.f4343c.quadTo(f8, f14, fY3 - fC, f13);
            float fY5 = (height / 2.0f) + T.y(this.f4342b);
            this.f4343c.lineTo(f8, fY5 + fY2);
            this.f4343c.lineTo(fC, fY5);
            this.f4343c.lineTo(f8, fY5 - fY2);
            this.f4343c.lineTo(f8, fY);
        } else if (i2 == f4335i) {
            float f15 = fY + fC;
            float f16 = f15 + fY3;
            this.f4343c.moveTo(fC, f16);
            float f17 = fC + fY3;
            this.f4343c.quadTo(fC, f17, f15, f17);
            float f18 = width / 2.0f;
            this.f4343c.lineTo(f18 - fY2, fY3);
            this.f4343c.lineTo(f18, fC);
            this.f4343c.lineTo(f18 + fY2, fY3);
            float f19 = width - fY;
            this.f4343c.lineTo(f19, f17);
            float f20 = width - fC;
            this.f4343c.quadTo(f20, f17, f20, f16);
            float f21 = (height - fY) - fC;
            this.f4343c.lineTo(f20, f21);
            float f22 = height - fC;
            this.f4343c.quadTo(f20, f22, f19 - fC, f22);
            this.f4343c.lineTo(fY, f22);
            this.f4343c.quadTo(fC, f22, fC, f21);
            this.f4343c.lineTo(fC, fY + fY3 + fC);
        } else if (i2 == f4336j) {
            float f23 = fY + fC;
            this.f4343c.moveTo(fC, f23);
            this.f4343c.quadTo(fC, fC, f23, fC);
            float f24 = width - fY;
            this.f4343c.lineTo(f24 - fY2, fC);
            float f25 = (width - fC) - fY2;
            this.f4343c.quadTo(f25, fC, f25, f23);
            float f26 = ((height - fY) - fC) - fY3;
            this.f4343c.lineTo(f25, f26);
            float f27 = height - fC;
            float f28 = f27 - fY3;
            this.f4343c.quadTo(f25, f28, (f24 - fC) - fY2, f28);
            float fY6 = (width / 2.0f) + T.y(this.f4342b);
            float f29 = fY2 / 2.0f;
            float f30 = height - fY3;
            this.f4343c.lineTo(fY6 + f29, f30);
            float f31 = fY6 - f29;
            this.f4343c.lineTo(f31, f27);
            this.f4343c.lineTo(f31 - fY2, f30);
            this.f4343c.lineTo(fY, f28);
            this.f4343c.quadTo(fC, f28, fC, f26);
            this.f4343c.lineTo(fC, f23);
        } else if (i2 == f4339m) {
            float f32 = fY + fC;
            this.f4343c.moveTo(fC, f32);
            this.f4343c.quadTo(fC, fC, f32, fC);
            float f33 = width - fY;
            this.f4343c.lineTo(f33, fC);
            float f34 = width - fC;
            this.f4343c.quadTo(f34, fC, f34, f32);
            float f35 = (height - fY) - fC;
            this.f4343c.lineTo(f34, f35);
            float f36 = height - fC;
            this.f4343c.quadTo(f34, f36, f33 - fC, f36);
            this.f4343c.lineTo(fY, f36);
            this.f4343c.quadTo(fC, f36, fC, f35);
            this.f4343c.lineTo(fC, f32);
        }
        canvas.drawPath(this.f4343c, this.f4344d);
        this.f4344d.setStyle(Paint.Style.STROKE);
        this.f4344d.setColor(this.f4347g);
        canvas.drawPath(this.f4343c, this.f4344d);
    }

    public void setBGColor(int i2) {
        this.f4348h = i2;
        invalidate();
    }

    public void setCarrotLocation(int i2) {
        this.f4346f = i2;
        invalidate();
    }
}
