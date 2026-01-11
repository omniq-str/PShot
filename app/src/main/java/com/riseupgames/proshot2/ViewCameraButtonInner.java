package com.riseupgames.proshot2;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import n0.C0286o;

/* loaded from: classes.dex */
public class ViewCameraButtonInner extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private Paint f4091a;

    /* renamed from: b, reason: collision with root package name */
    Context f4092b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4093c;

    /* renamed from: d, reason: collision with root package name */
    RectF f4094d;

    /* renamed from: e, reason: collision with root package name */
    private float f4095e;

    public ViewCameraButtonInner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4093c = false;
        this.f4094d = new RectF();
        this.f4095e = 1.0f;
        this.f4092b = context;
        Paint paint = new Paint();
        this.f4091a = paint;
        paint.setColor(C0286o.f5650q);
        this.f4091a.setAntiAlias(true);
        setWillNotDraw(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onDraw(android.graphics.Canvas r34) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.riseupgames.proshot2.ViewCameraButtonInner.onDraw(android.graphics.Canvas):void");
    }

    public void setIsRecordingVideo(boolean z2) {
        if (z2 != this.f4093c) {
            this.f4093c = z2;
            this.f4095e = 0.0f;
        }
    }
}
