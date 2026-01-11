package androidx.core.widget;

import B.L;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* renamed from: r, reason: collision with root package name */
    private static final int f2617r = ViewConfiguration.getTapTimeout();

    /* renamed from: c, reason: collision with root package name */
    final View f2620c;

    /* renamed from: d, reason: collision with root package name */
    private Runnable f2621d;

    /* renamed from: g, reason: collision with root package name */
    private int f2624g;

    /* renamed from: h, reason: collision with root package name */
    private int f2625h;

    /* renamed from: l, reason: collision with root package name */
    private boolean f2629l;

    /* renamed from: m, reason: collision with root package name */
    boolean f2630m;

    /* renamed from: n, reason: collision with root package name */
    boolean f2631n;

    /* renamed from: o, reason: collision with root package name */
    boolean f2632o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f2633p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f2634q;

    /* renamed from: a, reason: collision with root package name */
    final C0029a f2618a = new C0029a();

    /* renamed from: b, reason: collision with root package name */
    private final Interpolator f2619b = new AccelerateInterpolator();

    /* renamed from: e, reason: collision with root package name */
    private float[] f2622e = {0.0f, 0.0f};

    /* renamed from: f, reason: collision with root package name */
    private float[] f2623f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: i, reason: collision with root package name */
    private float[] f2626i = {0.0f, 0.0f};

    /* renamed from: j, reason: collision with root package name */
    private float[] f2627j = {0.0f, 0.0f};

    /* renamed from: k, reason: collision with root package name */
    private float[] f2628k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    private static class C0029a {

        /* renamed from: a, reason: collision with root package name */
        private int f2635a;

        /* renamed from: b, reason: collision with root package name */
        private int f2636b;

        /* renamed from: c, reason: collision with root package name */
        private float f2637c;

        /* renamed from: d, reason: collision with root package name */
        private float f2638d;

        /* renamed from: j, reason: collision with root package name */
        private float f2644j;

        /* renamed from: k, reason: collision with root package name */
        private int f2645k;

        /* renamed from: e, reason: collision with root package name */
        private long f2639e = Long.MIN_VALUE;

        /* renamed from: i, reason: collision with root package name */
        private long f2643i = -1;

        /* renamed from: f, reason: collision with root package name */
        private long f2640f = 0;

        /* renamed from: g, reason: collision with root package name */
        private int f2641g = 0;

        /* renamed from: h, reason: collision with root package name */
        private int f2642h = 0;

        C0029a() {
        }

        private float e(long j2) {
            if (j2 < this.f2639e) {
                return 0.0f;
            }
            long j3 = this.f2643i;
            if (j3 < 0 || j2 < j3) {
                return a.e((j2 - r0) / this.f2635a, 0.0f, 1.0f) * 0.5f;
            }
            float f2 = this.f2644j;
            return (1.0f - f2) + (f2 * a.e((j2 - j3) / this.f2645k, 0.0f, 1.0f));
        }

        private float g(float f2) {
            return ((-4.0f) * f2 * f2) + (f2 * 4.0f);
        }

        public void a() {
            if (this.f2640f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j2 = jCurrentAnimationTimeMillis - this.f2640f;
            this.f2640f = jCurrentAnimationTimeMillis;
            float f2 = j2 * fG;
            this.f2641g = (int) (this.f2637c * f2);
            this.f2642h = (int) (f2 * this.f2638d);
        }

        public int b() {
            return this.f2641g;
        }

        public int c() {
            return this.f2642h;
        }

        public int d() {
            float f2 = this.f2637c;
            return (int) (f2 / Math.abs(f2));
        }

        public int f() {
            float f2 = this.f2638d;
            return (int) (f2 / Math.abs(f2));
        }

        public boolean h() {
            return this.f2643i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f2643i + ((long) this.f2645k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f2645k = a.f((int) (jCurrentAnimationTimeMillis - this.f2639e), 0, this.f2636b);
            this.f2644j = e(jCurrentAnimationTimeMillis);
            this.f2643i = jCurrentAnimationTimeMillis;
        }

        public void j(int i2) {
            this.f2636b = i2;
        }

        public void k(int i2) {
            this.f2635a = i2;
        }

        public void l(float f2, float f3) {
            this.f2637c = f2;
            this.f2638d = f3;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f2639e = jCurrentAnimationTimeMillis;
            this.f2643i = -1L;
            this.f2640f = jCurrentAnimationTimeMillis;
            this.f2644j = 0.5f;
            this.f2641g = 0;
            this.f2642h = 0;
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f2632o) {
                if (aVar.f2630m) {
                    aVar.f2630m = false;
                    aVar.f2618a.m();
                }
                C0029a c0029a = a.this.f2618a;
                if (c0029a.h() || !a.this.u()) {
                    a.this.f2632o = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f2631n) {
                    aVar2.f2631n = false;
                    aVar2.c();
                }
                c0029a.a();
                a.this.j(c0029a.b(), c0029a.c());
                L.C(a.this.f2620c, this);
            }
        }
    }

    public a(View view) {
        this.f2620c = view;
        float f2 = Resources.getSystem().getDisplayMetrics().density;
        float f3 = (int) ((1575.0f * f2) + 0.5f);
        o(f3, f3);
        float f4 = (int) ((f2 * 315.0f) + 0.5f);
        p(f4, f4);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f2617r);
        r(500);
        q(500);
    }

    private float d(int i2, float f2, float f3, float f4) {
        float fH = h(this.f2622e[i2], f3, this.f2623f[i2], f2);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f5 = this.f2626i[i2];
        float f6 = this.f2627j[i2];
        float f7 = this.f2628k[i2];
        float f8 = f5 * f4;
        return fH > 0.0f ? e(fH * f8, f6, f7) : -e((-fH) * f8, f6, f7);
    }

    static float e(float f2, float f3, float f4) {
        return f2 > f4 ? f4 : f2 < f3 ? f3 : f2;
    }

    static int f(int i2, int i3, int i4) {
        return i2 > i4 ? i4 : i2 < i3 ? i3 : i2;
    }

    private float g(float f2, float f3) {
        if (f3 == 0.0f) {
            return 0.0f;
        }
        int i2 = this.f2624g;
        if (i2 == 0 || i2 == 1) {
            if (f2 < f3) {
                if (f2 >= 0.0f) {
                    return 1.0f - (f2 / f3);
                }
                if (this.f2632o && i2 == 1) {
                    return 1.0f;
                }
            }
        } else if (i2 == 2 && f2 < 0.0f) {
            return f2 / (-f3);
        }
        return 0.0f;
    }

    private float h(float f2, float f3, float f4, float f5) {
        float interpolation;
        float fE = e(f2 * f3, 0.0f, f4);
        float fG = g(f3 - f5, fE) - g(f5, fE);
        if (fG < 0.0f) {
            interpolation = -this.f2619b.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f2619b.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f2630m) {
            this.f2632o = false;
        } else {
            this.f2618a.i();
        }
    }

    private void v() {
        int i2;
        if (this.f2621d == null) {
            this.f2621d = new b();
        }
        this.f2632o = true;
        this.f2630m = true;
        if (this.f2629l || (i2 = this.f2625h) <= 0) {
            this.f2621d.run();
        } else {
            L.D(this.f2620c, this.f2621d, i2);
        }
        this.f2629l = true;
    }

    public abstract boolean a(int i2);

    public abstract boolean b(int i2);

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f2620c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract void j(int i2, int i3);

    public a k(int i2) {
        this.f2625h = i2;
        return this;
    }

    public a l(int i2) {
        this.f2624g = i2;
        return this;
    }

    public a m(boolean z2) {
        if (this.f2633p && !z2) {
            i();
        }
        this.f2633p = z2;
        return this;
    }

    public a n(float f2, float f3) {
        float[] fArr = this.f2623f;
        fArr[0] = f2;
        fArr[1] = f3;
        return this;
    }

    public a o(float f2, float f3) {
        float[] fArr = this.f2628k;
        fArr[0] = f2 / 1000.0f;
        fArr[1] = f3 / 1000.0f;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f2633p
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r6 = 3
            if (r0 == r6) goto L16
            goto L58
        L16:
            r5.i()
            goto L58
        L1a:
            r5.f2631n = r2
            r5.f2629l = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f2620c
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.d(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f2620c
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.d(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f2618a
            r7.l(r0, r6)
            boolean r6 = r5.f2632o
            if (r6 != 0) goto L58
            boolean r6 = r5.u()
            if (r6 == 0) goto L58
            r5.v()
        L58:
            boolean r6 = r5.f2634q
            if (r6 == 0) goto L61
            boolean r5 = r5.f2632o
            if (r5 == 0) goto L61
            r1 = r2
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public a p(float f2, float f3) {
        float[] fArr = this.f2627j;
        fArr[0] = f2 / 1000.0f;
        fArr[1] = f3 / 1000.0f;
        return this;
    }

    public a q(int i2) {
        this.f2618a.j(i2);
        return this;
    }

    public a r(int i2) {
        this.f2618a.k(i2);
        return this;
    }

    public a s(float f2, float f3) {
        float[] fArr = this.f2622e;
        fArr[0] = f2;
        fArr[1] = f3;
        return this;
    }

    public a t(float f2, float f3) {
        float[] fArr = this.f2626i;
        fArr[0] = f2 / 1000.0f;
        fArr[1] = f3 / 1000.0f;
        return this;
    }

    boolean u() {
        C0029a c0029a = this.f2618a;
        int iF = c0029a.f();
        int iD = c0029a.d();
        return (iF != 0 && b(iF)) || (iD != 0 && a(iD));
    }
}
