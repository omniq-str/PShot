package com.riseupgames.proshot2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import n0.C0286o;
import q0.T;

/* loaded from: classes.dex */
public class ViewGrid extends View {

    /* renamed from: a, reason: collision with root package name */
    Context f4096a;

    /* renamed from: b, reason: collision with root package name */
    Paint f4097b;

    /* renamed from: c, reason: collision with root package name */
    Paint f4098c;

    /* renamed from: d, reason: collision with root package name */
    Path f4099d;

    /* renamed from: e, reason: collision with root package name */
    boolean f4100e;

    class a extends Paint {
        a() {
            setStrokeCap(Paint.Cap.SQUARE);
            setStrokeWidth(T.y(1.5f));
            setAntiAlias(false);
            setStyle(Paint.Style.FILL_AND_STROKE);
        }
    }

    class b extends Paint {
        b() {
            setStrokeCap(Paint.Cap.SQUARE);
            setStrokeWidth(T.y(2.0f));
            setAntiAlias(false);
        }
    }

    public ViewGrid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4099d = new Path();
        this.f4100e = false;
        this.f4096a = context;
        this.f4097b = new a();
        this.f4098c = new b();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        this.f4099d.reset();
        if (C0286o.f5642m.e("USER_PREFS_GRID") == 1) {
            float f2 = C0286o.f5580L * 0.5f;
            float f3 = width / 3.0f;
            float f4 = f3 - f2;
            float f5 = height / 3.0f;
            this.f4099d.moveTo(f4, f5);
            float f6 = f3 + f2;
            this.f4099d.lineTo(f6, f5);
            float f7 = f5 - f2;
            this.f4099d.moveTo(f3, f7);
            float f8 = f5 + f2;
            this.f4099d.lineTo(f3, f8);
            float f9 = (width * 2.0f) / 3.0f;
            float f10 = f9 - f2;
            this.f4099d.moveTo(f10, f5);
            float f11 = f9 + f2;
            this.f4099d.lineTo(f11, f5);
            this.f4099d.moveTo(f9, f7);
            this.f4099d.lineTo(f9, f8);
            float f12 = (height * 2.0f) / 3.0f;
            this.f4099d.moveTo(f4, f12);
            this.f4099d.lineTo(f6, f12);
            float f13 = f12 - f2;
            this.f4099d.moveTo(f3, f13);
            float f14 = f2 + f12;
            this.f4099d.lineTo(f3, f14);
            this.f4099d.moveTo(f10, f12);
            this.f4099d.lineTo(f11, f12);
            this.f4099d.moveTo(f9, f13);
            this.f4099d.lineTo(f9, f14);
            if (this.f4100e) {
                this.f4097b.setColor(Color.parseColor("#2FFFFFFF"));
                this.f4098c.setColor(Color.parseColor("#2F000000"));
            } else {
                this.f4097b.setColor(Color.parseColor("#FFFFFFFF"));
                this.f4098c.setColor(Color.parseColor("#B6000000"));
            }
        } else if (C0286o.f5642m.e("USER_PREFS_GRID") == 2) {
            float f15 = width / 3.0f;
            this.f4099d.moveTo(f15, 0.0f);
            this.f4099d.lineTo(f15, height);
            float f16 = (width * 2.0f) / 3.0f;
            this.f4099d.moveTo(f16, 0.0f);
            this.f4099d.lineTo(f16, height);
            float f17 = height / 3.0f;
            this.f4099d.moveTo(0.0f, f17);
            this.f4099d.lineTo(width, f17);
            float f18 = (height * 2.0f) / 3.0f;
            this.f4099d.moveTo(0.0f, f18);
            this.f4099d.lineTo(width, f18);
            if (this.f4100e) {
                this.f4097b.setColor(Color.parseColor("#2FFFFFFF"));
                this.f4098c.setColor(Color.parseColor("#2F000000"));
            } else {
                this.f4097b.setColor(Color.parseColor("#66FFFFFF"));
                this.f4098c.setColor(Color.parseColor("#66000000"));
            }
        } else if (C0286o.f5642m.e("USER_PREFS_GRID") == 3) {
            String[] strArr = C0286o.f5619d;
            float f19 = width / 2.0f;
            this.f4099d.moveTo(f19, 0.0f);
            this.f4099d.lineTo(f19, height);
            float f20 = height / 2.0f;
            this.f4099d.moveTo(0.0f, f20);
            this.f4099d.lineTo(width, f20);
            if (this.f4100e) {
                this.f4097b.setColor(Color.parseColor("#2FFFFFFF"));
                this.f4098c.setColor(Color.parseColor("#2F000000"));
            } else {
                this.f4097b.setColor(Color.parseColor("#66FFFFFF"));
                this.f4098c.setColor(Color.parseColor("#66000000"));
            }
        }
        canvas.drawPath(this.f4099d, this.f4097b);
    }

    public void setDimView(boolean z2) {
        this.f4100e = z2;
        invalidate();
    }
}
