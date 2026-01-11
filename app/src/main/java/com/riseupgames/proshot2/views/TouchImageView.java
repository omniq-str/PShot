package com.riseupgames.proshot2.views;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import androidx.appcompat.widget.r;

/* loaded from: classes.dex */
public class TouchImageView extends r {

    /* renamed from: A, reason: collision with root package name */
    private boolean f4368A;

    /* renamed from: B, reason: collision with root package name */
    private m f4369B;

    /* renamed from: C, reason: collision with root package name */
    private int f4370C;

    /* renamed from: D, reason: collision with root package name */
    private int f4371D;

    /* renamed from: E, reason: collision with root package name */
    private int f4372E;

    /* renamed from: F, reason: collision with root package name */
    private int f4373F;

    /* renamed from: G, reason: collision with root package name */
    private float f4374G;

    /* renamed from: H, reason: collision with root package name */
    private float f4375H;

    /* renamed from: I, reason: collision with root package name */
    private float f4376I;

    /* renamed from: J, reason: collision with root package name */
    private float f4377J;

    /* renamed from: K, reason: collision with root package name */
    private ScaleGestureDetector f4378K;

    /* renamed from: L, reason: collision with root package name */
    private GestureDetector f4379L;

    /* renamed from: M, reason: collision with root package name */
    private GestureDetector.OnDoubleTapListener f4380M;

    /* renamed from: N, reason: collision with root package name */
    private View.OnTouchListener f4381N;

    /* renamed from: d, reason: collision with root package name */
    c f4382d;

    /* renamed from: e, reason: collision with root package name */
    private float f4383e;

    /* renamed from: f, reason: collision with root package name */
    private Matrix f4384f;

    /* renamed from: g, reason: collision with root package name */
    private Matrix f4385g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f4386h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f4387i;

    /* renamed from: j, reason: collision with root package name */
    private f f4388j;

    /* renamed from: k, reason: collision with root package name */
    private f f4389k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f4390l;

    /* renamed from: m, reason: collision with root package name */
    private l f4391m;

    /* renamed from: n, reason: collision with root package name */
    private float f4392n;

    /* renamed from: o, reason: collision with root package name */
    private float f4393o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f4394p;

    /* renamed from: q, reason: collision with root package name */
    private float f4395q;

    /* renamed from: r, reason: collision with root package name */
    private float f4396r;

    /* renamed from: s, reason: collision with root package name */
    private float f4397s;

    /* renamed from: t, reason: collision with root package name */
    private float f4398t;

    /* renamed from: u, reason: collision with root package name */
    private float[] f4399u;

    /* renamed from: v, reason: collision with root package name */
    private float f4400v;

    /* renamed from: w, reason: collision with root package name */
    private g f4401w;

    /* renamed from: x, reason: collision with root package name */
    private int f4402x;

    /* renamed from: y, reason: collision with root package name */
    private ImageView.ScaleType f4403y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f4404z;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bitmap f4405a;

        a(Bitmap bitmap) {
            this.f4405a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            TouchImageView.this.setImageBitmap(this.f4405a);
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4407a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f4407a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4407a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4407a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4407a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4407a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4407a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4407a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface c {
        void q(boolean z2);

        void u();
    }

    private class d {

        /* renamed from: a, reason: collision with root package name */
        OverScroller f4408a;

        d(Context context) {
            this.f4408a = new OverScroller(context);
        }

        boolean a() {
            this.f4408a.computeScrollOffset();
            return this.f4408a.computeScrollOffset();
        }

        void b(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.f4408a.fling(i2, i3, i4, i5, i6, i7, i8, i9);
        }

        void c(boolean z2) {
            this.f4408a.forceFinished(z2);
        }

        int d() {
            return this.f4408a.getCurrX();
        }

        int e() {
            return this.f4408a.getCurrY();
        }

        public boolean f() {
            return this.f4408a.isFinished();
        }
    }

    private class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private long f4410a;

        /* renamed from: b, reason: collision with root package name */
        private float f4411b;

        /* renamed from: c, reason: collision with root package name */
        private float f4412c;

        /* renamed from: d, reason: collision with root package name */
        private float f4413d;

        /* renamed from: e, reason: collision with root package name */
        private float f4414e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f4415f;

        /* renamed from: g, reason: collision with root package name */
        private AccelerateDecelerateInterpolator f4416g = new AccelerateDecelerateInterpolator();

        /* renamed from: h, reason: collision with root package name */
        private PointF f4417h;

        /* renamed from: i, reason: collision with root package name */
        private PointF f4418i;

        e(float f2, float f3, float f4, boolean z2) {
            TouchImageView.this.setState(l.ANIMATE_ZOOM);
            this.f4410a = System.currentTimeMillis();
            this.f4411b = TouchImageView.this.f4383e;
            this.f4412c = f2;
            this.f4415f = z2;
            PointF pointFW = TouchImageView.this.W(f3, f4, false);
            float f5 = pointFW.x;
            this.f4413d = f5;
            float f6 = pointFW.y;
            this.f4414e = f6;
            this.f4417h = TouchImageView.this.V(f5, f6);
            this.f4418i = new PointF(TouchImageView.this.f4370C / 2, TouchImageView.this.f4371D / 2);
        }

        private double a(float f2) {
            float f3 = this.f4411b;
            return (f3 + (f2 * (this.f4412c - f3))) / TouchImageView.this.f4383e;
        }

        private float b() {
            return this.f4416g.getInterpolation(Math.min(1.0f, (System.currentTimeMillis() - this.f4410a) / 333.0f));
        }

        private void c(float f2) {
            PointF pointF = this.f4417h;
            float f3 = pointF.x;
            PointF pointF2 = this.f4418i;
            float f4 = f3 + ((pointF2.x - f3) * f2);
            float f5 = pointF.y;
            float f6 = f5 + (f2 * (pointF2.y - f5));
            PointF pointFV = TouchImageView.this.V(this.f4413d, this.f4414e);
            TouchImageView.this.f4384f.postTranslate(f4 - pointFV.x, f6 - pointFV.y);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TouchImageView.this.getDrawable() == null) {
                TouchImageView.this.setState(l.NONE);
                return;
            }
            float fB = b();
            TouchImageView.this.R(a(fB), this.f4413d, this.f4414e, this.f4415f);
            c(fB);
            TouchImageView.this.F();
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.setImageMatrix(touchImageView.f4384f);
            TouchImageView.o(TouchImageView.this);
            if (fB < 1.0f) {
                TouchImageView.this.C(this);
            } else {
                TouchImageView.this.setState(l.NONE);
            }
        }
    }

    public enum f {
        CENTER,
        TOP_LEFT,
        BOTTOM_RIGHT
    }

    private class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        d f4424a;

        /* renamed from: b, reason: collision with root package name */
        int f4425b;

        /* renamed from: c, reason: collision with root package name */
        int f4426c;

        g(int i2, int i3) {
            int imageWidth;
            int i4;
            int imageHeight;
            int i5;
            TouchImageView.this.setState(l.FLING);
            this.f4424a = TouchImageView.this.new d(TouchImageView.this.getContext());
            TouchImageView.this.f4384f.getValues(TouchImageView.this.f4399u);
            int imageWidth2 = (int) TouchImageView.this.f4399u[2];
            int i6 = (int) TouchImageView.this.f4399u[5];
            if (TouchImageView.this.f4387i && TouchImageView.this.O(TouchImageView.this.getDrawable())) {
                imageWidth2 = (int) (imageWidth2 - TouchImageView.this.getImageWidth());
            }
            if (TouchImageView.this.getImageWidth() > TouchImageView.this.f4370C) {
                imageWidth = TouchImageView.this.f4370C - ((int) TouchImageView.this.getImageWidth());
                i4 = 0;
            } else {
                imageWidth = imageWidth2;
                i4 = imageWidth;
            }
            if (TouchImageView.this.getImageHeight() > TouchImageView.this.f4371D) {
                imageHeight = TouchImageView.this.f4371D - ((int) TouchImageView.this.getImageHeight());
                i5 = 0;
            } else {
                imageHeight = i6;
                i5 = imageHeight;
            }
            this.f4424a.b(imageWidth2, i6, i2, i3, imageWidth, i4, imageHeight, i5);
            this.f4425b = imageWidth2;
            this.f4426c = i6;
        }

        public void a() {
            if (this.f4424a != null) {
                TouchImageView.this.setState(l.NONE);
                this.f4424a.c(true);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            TouchImageView.o(TouchImageView.this);
            if (this.f4424a.f()) {
                this.f4424a = null;
                return;
            }
            if (this.f4424a.a()) {
                int iD = this.f4424a.d();
                int iE = this.f4424a.e();
                int i2 = iD - this.f4425b;
                int i3 = iE - this.f4426c;
                this.f4425b = iD;
                this.f4426c = iE;
                TouchImageView.this.f4384f.postTranslate(i2, i3);
                TouchImageView.this.G();
                TouchImageView touchImageView = TouchImageView.this;
                touchImageView.setImageMatrix(touchImageView.f4384f);
                TouchImageView.this.C(this);
            }
        }
    }

    private class h extends GestureDetector.SimpleOnGestureListener {
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (motionEvent == null || !TouchImageView.this.L()) {
                return false;
            }
            boolean zOnDoubleTap = TouchImageView.this.f4380M != null ? TouchImageView.this.f4380M.onDoubleTap(motionEvent) : false;
            if (TouchImageView.this.f4391m != l.NONE) {
                return zOnDoubleTap;
            }
            float f2 = TouchImageView.this.f4400v == 0.0f ? TouchImageView.this.f4396r : TouchImageView.this.f4400v;
            if (TouchImageView.this.f4383e != TouchImageView.this.f4393o) {
                f2 = TouchImageView.this.f4393o;
            }
            TouchImageView.this.C(TouchImageView.this.new e(f2, motionEvent.getX(), motionEvent.getY(), false));
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            if (TouchImageView.this.f4380M != null) {
                return TouchImageView.this.f4380M.onDoubleTapEvent(motionEvent);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            if (TouchImageView.this.f4401w != null) {
                TouchImageView.this.f4401w.a();
            }
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.f4401w = touchImageView.new g((int) f2, (int) f3);
            if (f3 <= 500.0f || Math.abs(f2) >= Math.abs(f3) * 0.5f || TouchImageView.this.M()) {
                TouchImageView touchImageView2 = TouchImageView.this;
                touchImageView2.C(touchImageView2.f4401w);
            } else {
                TouchImageView.this.f4382d.u();
            }
            return super.onFling(motionEvent, motionEvent2, f2, f3);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            TouchImageView.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return TouchImageView.this.f4380M != null ? TouchImageView.this.f4380M.onSingleTapConfirmed(motionEvent) : TouchImageView.this.performClick();
        }

        private h() {
        }
    }

    public interface i {
    }

    private class j implements View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        private PointF f4429a;

        /* JADX WARN: Removed duplicated region for block: B:26:0x00b6  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
            /*
                Method dump skipped, instructions count: 249
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.riseupgames.proshot2.views.TouchImageView.j.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }

        private j() {
            this.f4429a = new PointF();
        }
    }

    private class k extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            TouchImageView.this.R(scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), true);
            TouchImageView.o(TouchImageView.this);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            TouchImageView.this.setState(l.ZOOM);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            super.onScaleEnd(scaleGestureDetector);
            TouchImageView.this.setState(l.NONE);
            float f2 = TouchImageView.this.f4383e;
            boolean z2 = true;
            if (TouchImageView.this.f4383e > TouchImageView.this.f4396r) {
                f2 = TouchImageView.this.f4396r;
            } else if (TouchImageView.this.f4383e < TouchImageView.this.f4393o) {
                f2 = TouchImageView.this.f4393o;
            } else {
                z2 = false;
            }
            float f3 = f2;
            if (z2) {
                TouchImageView.this.C(TouchImageView.this.new e(f3, r3.f4370C / 2, TouchImageView.this.f4371D / 2, true));
            }
        }

        private k() {
        }
    }

    private enum l {
        NONE,
        DRAG,
        ZOOM,
        FLING,
        ANIMATE_ZOOM
    }

    private class m {

        /* renamed from: a, reason: collision with root package name */
        float f4438a;

        /* renamed from: b, reason: collision with root package name */
        float f4439b;

        /* renamed from: c, reason: collision with root package name */
        float f4440c;

        /* renamed from: d, reason: collision with root package name */
        ImageView.ScaleType f4441d;

        m(float f2, float f3, float f4, ImageView.ScaleType scaleType) {
            this.f4438a = f2;
            this.f4439b = f3;
            this.f4440c = f4;
            this.f4441d = scaleType;
        }
    }

    public TouchImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(Runnable runnable) {
        postOnAnimation(runnable);
    }

    private void D(Context context, AttributeSet attributeSet, int i2) {
        super.setClickable(true);
        this.f4402x = getResources().getConfiguration().orientation;
        this.f4378K = new ScaleGestureDetector(context, new k());
        this.f4379L = new GestureDetector(context, new h());
        this.f4384f = new Matrix();
        this.f4385g = new Matrix();
        this.f4399u = new float[9];
        this.f4383e = 1.0f;
        if (this.f4403y == null) {
            this.f4403y = ImageView.ScaleType.FIT_CENTER;
        }
        this.f4393o = 1.0f;
        this.f4396r = 5.0f;
        this.f4397s = 1.0f * 0.75f;
        this.f4398t = 5.0f * 1.25f;
        setImageMatrix(this.f4384f);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(l.NONE);
        this.f4368A = false;
        super.setOnTouchListener(new j());
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, n0.r.f5737Z, i2, 0);
        try {
            if (!isInEditMode()) {
                setZoomEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0061. Please report as an issue. */
    private void E() {
        f fVar = this.f4390l ? this.f4388j : this.f4389k;
        this.f4390l = false;
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0 || this.f4384f == null || this.f4385g == null) {
            return;
        }
        if (this.f4392n == -1.0f) {
            setMinZoom(-1.0f);
            float f2 = this.f4383e;
            float f3 = this.f4393o;
            if (f2 < f3) {
                this.f4383e = f3;
            }
        }
        int I2 = I(drawable);
        int iH = H(drawable);
        float f4 = I2;
        float fMax = this.f4370C / f4;
        float f5 = iH;
        float f6 = this.f4371D / f5;
        int[] iArr = b.f4407a;
        switch (iArr[this.f4403y.ordinal()]) {
            case 1:
                fMax = 1.0f;
                f6 = fMax;
                break;
            case 2:
                fMax = Math.max(fMax, f6);
                f6 = fMax;
                break;
            case 3:
                fMax = Math.min(1.0f, Math.min(fMax, f6));
                f6 = fMax;
            case 4:
            case 5:
            case 6:
                fMax = Math.min(fMax, f6);
                f6 = fMax;
                break;
        }
        int i2 = this.f4370C;
        float f7 = i2 - (fMax * f4);
        int i3 = this.f4371D;
        float f8 = i3 - (f6 * f5);
        this.f4374G = i2 - f7;
        this.f4375H = i3 - f8;
        if (M() || this.f4404z) {
            if (this.f4376I == 0.0f || this.f4377J == 0.0f) {
                Q();
            }
            this.f4385g.getValues(this.f4399u);
            float[] fArr = this.f4399u;
            float f9 = this.f4374G / f4;
            float f10 = this.f4383e;
            fArr[0] = f9 * f10;
            fArr[4] = (this.f4375H / f5) * f10;
            float f11 = fArr[2];
            float f12 = fArr[5];
            this.f4399u[2] = N(f11, f10 * this.f4376I, getImageWidth(), this.f4372E, this.f4370C, I2, fVar);
            this.f4399u[5] = N(f12, this.f4377J * this.f4383e, getImageHeight(), this.f4373F, this.f4371D, iH, fVar);
            this.f4384f.setValues(this.f4399u);
        } else {
            if (this.f4387i && O(drawable)) {
                this.f4384f.setRotate(90.0f);
                this.f4384f.postTranslate(f4, 0.0f);
                this.f4384f.postScale(fMax, f6);
            } else {
                this.f4384f.setScale(fMax, f6);
            }
            int i4 = iArr[this.f4403y.ordinal()];
            if (i4 == 5) {
                this.f4384f.postTranslate(0.0f, 0.0f);
            } else if (i4 != 6) {
                this.f4384f.postTranslate(f7 / 2.0f, f8 / 2.0f);
            } else {
                this.f4384f.postTranslate(f7, f8);
            }
            this.f4383e = 1.0f;
        }
        G();
        setImageMatrix(this.f4384f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        G();
        this.f4384f.getValues(this.f4399u);
        float imageWidth = getImageWidth();
        int i2 = this.f4370C;
        if (imageWidth < i2) {
            float imageWidth2 = (i2 - getImageWidth()) / 2.0f;
            if (this.f4387i && O(getDrawable())) {
                imageWidth2 += getImageWidth();
            }
            this.f4399u[2] = imageWidth2;
        }
        float imageHeight = getImageHeight();
        int i3 = this.f4371D;
        if (imageHeight < i3) {
            this.f4399u[5] = (i3 - getImageHeight()) / 2.0f;
        }
        this.f4384f.setValues(this.f4399u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        this.f4384f.getValues(this.f4399u);
        float[] fArr = this.f4399u;
        this.f4384f.postTranslate(K(fArr[2], this.f4370C, getImageWidth(), (this.f4387i && O(getDrawable())) ? getImageWidth() : 0.0f), K(fArr[5], this.f4371D, getImageHeight(), 0.0f));
    }

    private int H(Drawable drawable) {
        return (O(drawable) && this.f4387i) ? drawable.getIntrinsicWidth() : drawable.getIntrinsicHeight();
    }

    private int I(Drawable drawable) {
        return (O(drawable) && this.f4387i) ? drawable.getIntrinsicHeight() : drawable.getIntrinsicWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float J(float f2, float f3, float f4) {
        if (f4 <= f3) {
            return 0.0f;
        }
        return f2;
    }

    private float K(float f2, float f3, float f4, float f5) {
        float f6;
        if (f4 <= f3) {
            f6 = (f3 + f5) - f4;
        } else {
            f5 = (f3 + f5) - f4;
            f6 = f5;
        }
        if (f2 < f5) {
            return (-f2) + f5;
        }
        if (f2 > f6) {
            return (-f2) + f6;
        }
        return 0.0f;
    }

    private float N(float f2, float f3, float f4, int i2, int i3, int i4, f fVar) {
        float f5 = i3;
        float f6 = 0.5f;
        if (f4 < f5) {
            return (f5 - (i4 * this.f4399u[0])) * 0.5f;
        }
        if (f2 > 0.0f) {
            return -((f4 - f5) * 0.5f);
        }
        if (fVar == f.BOTTOM_RIGHT) {
            f6 = 1.0f;
        } else if (fVar == f.TOP_LEFT) {
            f6 = 0.0f;
        }
        return -(((((-f2) + (i2 * f6)) / f3) * f4) - (f5 * f6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O(Drawable drawable) {
        return (this.f4370C > this.f4371D) != (drawable.getIntrinsicWidth() > drawable.getIntrinsicHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(double d2, float f2, float f3, boolean z2) {
        float f4;
        float f5;
        if (z2) {
            f4 = this.f4397s;
            f5 = this.f4398t;
        } else {
            f4 = this.f4393o;
            f5 = this.f4396r;
        }
        float f6 = this.f4383e;
        float f7 = (float) (f6 * d2);
        this.f4383e = f7;
        if (f7 > f5) {
            this.f4383e = f5;
            d2 = f5 / f6;
        } else if (f7 < f4) {
            this.f4383e = f4;
            d2 = f4 / f6;
        }
        float f8 = (float) d2;
        this.f4384f.postScale(f8, f8, f2, f3);
        F();
        if (d2 > 1.0d) {
            this.f4382d.q(true);
        }
    }

    private int S(int i2, int i3, int i4) {
        return i2 != Integer.MIN_VALUE ? i2 != 0 ? i3 : i4 : Math.min(i4, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageHeight() {
        return this.f4375H * this.f4383e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageWidth() {
        return this.f4374G * this.f4383e;
    }

    static /* bridge */ /* synthetic */ i o(TouchImageView touchImageView) {
        touchImageView.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(l lVar) {
        this.f4391m = lVar;
    }

    public boolean L() {
        return this.f4386h;
    }

    public boolean M() {
        return this.f4383e != 1.0f;
    }

    public void P() {
        this.f4383e = 1.0f;
        E();
    }

    public void Q() {
        Matrix matrix = this.f4384f;
        if (matrix == null || this.f4371D == 0 || this.f4370C == 0) {
            return;
        }
        matrix.getValues(this.f4399u);
        this.f4385g.setValues(this.f4399u);
        this.f4377J = this.f4375H;
        this.f4376I = this.f4374G;
        this.f4373F = this.f4371D;
        this.f4372E = this.f4370C;
    }

    public void T(float f2, float f3, float f4) {
        U(f2, f3, f4, this.f4403y);
    }

    public void U(float f2, float f3, float f4, ImageView.ScaleType scaleType) {
        if (!this.f4368A) {
            this.f4369B = new m(f2, f3, f4, scaleType);
            return;
        }
        if (this.f4392n == -1.0f) {
            setMinZoom(-1.0f);
            float f5 = this.f4383e;
            float f6 = this.f4393o;
            if (f5 < f6) {
                this.f4383e = f6;
            }
        }
        if (scaleType != this.f4403y) {
            setScaleType(scaleType);
        }
        P();
        R(f2, this.f4370C / 2, this.f4371D / 2, true);
        this.f4384f.getValues(this.f4399u);
        this.f4399u[2] = -((f3 * getImageWidth()) - (this.f4370C * 0.5f));
        this.f4399u[5] = -((f4 * getImageHeight()) - (this.f4371D * 0.5f));
        this.f4384f.setValues(this.f4399u);
        G();
        Q();
        setImageMatrix(this.f4384f);
    }

    protected PointF V(float f2, float f3) {
        this.f4384f.getValues(this.f4399u);
        return new PointF(this.f4399u[2] + (getImageWidth() * (f2 / getDrawable().getIntrinsicWidth())), this.f4399u[5] + (getImageHeight() * (f3 / getDrawable().getIntrinsicHeight())));
    }

    protected PointF W(float f2, float f3, boolean z2) {
        this.f4384f.getValues(this.f4399u);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float[] fArr = this.f4399u;
        float f4 = fArr[2];
        float f5 = fArr[5];
        float imageWidth = ((f2 - f4) * intrinsicWidth) / getImageWidth();
        float imageHeight = ((f3 - f5) * intrinsicHeight) / getImageHeight();
        if (z2) {
            imageWidth = Math.min(Math.max(imageWidth, 0.0f), intrinsicWidth);
            imageHeight = Math.min(Math.max(imageHeight, 0.0f), intrinsicHeight);
        }
        return new PointF(imageWidth, imageHeight);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i2) {
        this.f4384f.getValues(this.f4399u);
        float f2 = this.f4399u[2];
        if (getImageWidth() < this.f4370C) {
            return false;
        }
        return (f2 < -1.0f || i2 >= 0) && (Math.abs(f2) + ((float) this.f4370C)) + 10.0f < getImageWidth();
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i2) {
        this.f4384f.getValues(this.f4399u);
        float f2 = this.f4399u[5];
        if (getImageHeight() < this.f4371D) {
            return false;
        }
        if (f2 < -1.0f || i2 >= 0) {
            return (Math.abs(f2) + ((float) this.f4371D)) + 1.0f < getImageHeight() || i2 <= 0;
        }
        return false;
    }

    public float getCurrentZoom() {
        return this.f4383e;
    }

    public float getDoubleTapScale() {
        return this.f4400v;
    }

    public float getMaxZoom() {
        return this.f4396r;
    }

    public float getMinZoom() {
        return this.f4393o;
    }

    public f getOrientationChangeFixedPixel() {
        return this.f4388j;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f4403y;
    }

    public PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return new PointF(0.5f, 0.5f);
        }
        int I2 = I(drawable);
        int iH = H(drawable);
        PointF pointFW = W(this.f4370C / 2, this.f4371D / 2, true);
        pointFW.x /= I2;
        pointFW.y /= iH;
        return pointFW;
    }

    public f getViewSizeChangeFixedPixel() {
        return this.f4389k;
    }

    public RectF getZoomedRect() {
        if (this.f4403y == ImageView.ScaleType.FIT_XY) {
            throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
        }
        PointF pointFW = W(0.0f, 0.0f, true);
        PointF pointFW2 = W(this.f4370C, this.f4371D, true);
        float fI = I(getDrawable());
        float fH = H(getDrawable());
        return new RectF(pointFW.x / fI, pointFW.y / fH, pointFW2.x / fI, pointFW2.y / fH);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i2 = getResources().getConfiguration().orientation;
        if (i2 != this.f4402x) {
            this.f4390l = true;
            this.f4402x = i2;
        }
        Q();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        try {
            this.f4368A = true;
            this.f4404z = true;
            m mVar = this.f4369B;
            if (mVar != null) {
                U(mVar.f4438a, mVar.f4439b, mVar.f4440c, mVar.f4441d);
                this.f4369B = null;
            }
        } catch (RuntimeException e2) {
            e2.printStackTrace();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        Drawable drawable = getDrawable();
        if (drawable != null && drawable.getClass() == BitmapDrawable.class && ((BitmapDrawable) drawable).getBitmap().isRecycled()) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i2, int i3) {
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            setMeasuredDimension(0, 0);
            return;
        }
        int I2 = I(drawable);
        int iH = H(drawable);
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i3);
        int iS = S(mode, size, I2);
        int iS2 = S(mode2, size2, iH);
        if (!this.f4390l) {
            Q();
        }
        setMeasuredDimension((iS - getPaddingLeft()) - getPaddingRight(), (iS2 - getPaddingTop()) - getPaddingBottom());
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f4370C = i2;
        this.f4371D = i3;
        E();
    }

    public void setCameraRollGestureListenerListener(c cVar) {
        this.f4382d = cVar;
    }

    public void setDoubleTapScale(float f2) {
        this.f4400v = f2;
    }

    @Override // androidx.appcompat.widget.r, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        if (!bitmap.isPremultiplied()) {
            bitmap.setPremultiplied(true);
        }
        if (this.f4391m == l.ANIMATE_ZOOM) {
            new Handler().postDelayed(new a(bitmap), 10L);
            return;
        }
        this.f4404z = false;
        super.setImageBitmap(bitmap);
        Q();
        E();
    }

    @Override // androidx.appcompat.widget.r, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f4404z = false;
        super.setImageDrawable(drawable);
        Q();
        E();
    }

    @Override // androidx.appcompat.widget.r, android.widget.ImageView
    public void setImageResource(int i2) {
        this.f4404z = false;
        super.setImageResource(i2);
        Q();
        E();
    }

    @Override // androidx.appcompat.widget.r, android.widget.ImageView
    public void setImageURI(Uri uri) {
        this.f4404z = false;
        super.setImageURI(uri);
        Q();
        E();
    }

    public void setMaxZoom(float f2) {
        this.f4396r = f2;
        this.f4398t = f2 * 1.25f;
        this.f4394p = false;
    }

    public void setMaxZoomRatio(float f2) {
        this.f4395q = f2;
        float f3 = this.f4393o * f2;
        this.f4396r = f3;
        this.f4398t = f3 * 1.25f;
        this.f4394p = true;
    }

    public void setMinZoom(float f2) {
        this.f4392n = f2;
        if (f2 == -1.0f) {
            ImageView.ScaleType scaleType = this.f4403y;
            ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
            if (scaleType == scaleType2 || scaleType == ImageView.ScaleType.CENTER_CROP) {
                Drawable drawable = getDrawable();
                int I2 = I(drawable);
                int iH = H(drawable);
                if (drawable != null && I2 > 0 && iH > 0) {
                    float f3 = this.f4370C / I2;
                    float f4 = this.f4371D / iH;
                    if (this.f4403y == scaleType2) {
                        this.f4393o = Math.min(f3, f4);
                    } else {
                        this.f4393o = Math.min(f3, f4) / Math.max(f3, f4);
                    }
                }
            } else {
                this.f4393o = 1.0f;
            }
        } else {
            this.f4393o = f2;
        }
        if (this.f4394p) {
            setMaxZoomRatio(this.f4395q);
        }
        this.f4397s = this.f4393o * 0.75f;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f4380M = onDoubleTapListener;
    }

    public void setOnTouchImageViewListener(i iVar) {
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f4381N = onTouchListener;
    }

    public void setOrientationChangeFixedPixel(f fVar) {
        this.f4388j = fVar;
    }

    public void setRotateImageToFitScreen(boolean z2) {
        this.f4387i = z2;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.MATRIX;
        if (scaleType == scaleType2) {
            super.setScaleType(scaleType2);
            return;
        }
        this.f4403y = scaleType;
        if (this.f4368A) {
            setZoom(this);
        }
    }

    public void setViewSizeChangeFixedPixel(f fVar) {
        this.f4389k = fVar;
    }

    public void setZoom(float f2) {
        T(f2, 0.5f, 0.5f);
    }

    public void setZoomEnabled(boolean z2) {
        this.f4386h = z2;
    }

    public TouchImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        f fVar = f.CENTER;
        this.f4388j = fVar;
        this.f4389k = fVar;
        this.f4390l = false;
        this.f4394p = false;
        this.f4380M = null;
        this.f4381N = null;
        D(context, attributeSet, i2);
    }

    public void setZoom(TouchImageView touchImageView) {
        PointF scrollPosition = touchImageView.getScrollPosition();
        U(touchImageView.getCurrentZoom(), scrollPosition.x, scrollPosition.y, touchImageView.getScaleType());
    }
}
