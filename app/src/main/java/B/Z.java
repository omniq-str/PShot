package B;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;
import t.C0631b;

/* loaded from: classes.dex */
public class Z {

    /* renamed from: b, reason: collision with root package name */
    public static final Z f39b;

    /* renamed from: a, reason: collision with root package name */
    private final l f40a;

    private static class c extends b {
        c() {
        }

        c(Z z2) {
            super(z2);
        }
    }

    private static class d extends c {
        d() {
        }

        d(Z z2) {
            super(z2);
        }
    }

    private static class e {

        /* renamed from: a, reason: collision with root package name */
        private final Z f43a;

        /* renamed from: b, reason: collision with root package name */
        C0631b[] f44b;

        e() {
            this(new Z((Z) null));
        }

        protected final void a() {
            C0631b[] c0631bArr = this.f44b;
            if (c0631bArr != null) {
                C0631b c0631bF = c0631bArr[m.b(1)];
                C0631b c0631bF2 = this.f44b[m.b(2)];
                if (c0631bF2 == null) {
                    c0631bF2 = this.f43a.f(2);
                }
                if (c0631bF == null) {
                    c0631bF = this.f43a.f(1);
                }
                f(C0631b.a(c0631bF, c0631bF2));
                C0631b c0631b = this.f44b[m.b(16)];
                if (c0631b != null) {
                    e(c0631b);
                }
                C0631b c0631b2 = this.f44b[m.b(32)];
                if (c0631b2 != null) {
                    c(c0631b2);
                }
                C0631b c0631b3 = this.f44b[m.b(64)];
                if (c0631b3 != null) {
                    g(c0631b3);
                }
            }
        }

        abstract Z b();

        abstract void c(C0631b c0631b);

        abstract void d(C0631b c0631b);

        abstract void e(C0631b c0631b);

        abstract void f(C0631b c0631b);

        abstract void g(C0631b c0631b);

        e(Z z2) {
            this.f43a = z2;
        }
    }

    private static class h extends g {
        h(Z z2, WindowInsets windowInsets) {
            super(z2, windowInsets);
        }

        @Override // B.Z.l
        Z a() {
            return Z.u(this.f50c.consumeDisplayCutout());
        }

        @Override // B.Z.f, B.Z.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.f50c, hVar.f50c) && Objects.equals(this.f54g, hVar.f54g) && f.y(this.f55h, hVar.f55h);
        }

        @Override // B.Z.l
        C0088q f() {
            return C0088q.e(this.f50c.getDisplayCutout());
        }

        @Override // B.Z.l
        public int hashCode() {
            return this.f50c.hashCode();
        }

        h(Z z2, h hVar) {
            super(z2, hVar);
        }
    }

    private static class j extends i {

        /* renamed from: r, reason: collision with root package name */
        static final Z f60r = Z.u(WindowInsets.CONSUMED);

        j(Z z2, WindowInsets windowInsets) {
            super(z2, windowInsets);
        }

        @Override // B.Z.f, B.Z.l
        final void d(View view) {
        }

        @Override // B.Z.f, B.Z.l
        public C0631b g(int i2) {
            return C0631b.d(this.f50c.getInsets(n.a(i2)));
        }

        j(Z z2, j jVar) {
            super(z2, jVar);
        }
    }

    private static class k extends j {

        /* renamed from: s, reason: collision with root package name */
        static final Z f61s = Z.u(WindowInsets.CONSUMED);

        k(Z z2, WindowInsets windowInsets) {
            super(z2, windowInsets);
        }

        @Override // B.Z.j, B.Z.f, B.Z.l
        public C0631b g(int i2) {
            return C0631b.d(this.f50c.getInsets(o.a(i2)));
        }

        k(Z z2, k kVar) {
            super(z2, kVar);
        }
    }

    private static class l {

        /* renamed from: b, reason: collision with root package name */
        static final Z f62b = new a().a().a().b().c();

        /* renamed from: a, reason: collision with root package name */
        final Z f63a;

        l(Z z2) {
            this.f63a = z2;
        }

        Z a() {
            return this.f63a;
        }

        Z b() {
            return this.f63a;
        }

        Z c() {
            return this.f63a;
        }

        void d(View view) {
        }

        void e(Z z2) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return o() == lVar.o() && n() == lVar.n() && A.c.a(k(), lVar.k()) && A.c.a(i(), lVar.i()) && A.c.a(f(), lVar.f());
        }

        C0088q f() {
            return null;
        }

        C0631b g(int i2) {
            return C0631b.f7425e;
        }

        C0631b h() {
            return k();
        }

        public int hashCode() {
            return A.c.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        C0631b i() {
            return C0631b.f7425e;
        }

        C0631b j() {
            return k();
        }

        C0631b k() {
            return C0631b.f7425e;
        }

        C0631b l() {
            return k();
        }

        Z m(int i2, int i3, int i4, int i5) {
            return f62b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        public void p(C0631b[] c0631bArr) {
        }

        void q(C0631b c0631b) {
        }

        void r(Z z2) {
        }

        void s(int i2) {
        }
    }

    public static final class m {
        public static int a() {
            return 128;
        }

        static int b(int i2) {
            if (i2 == 1) {
                return 0;
            }
            if (i2 == 2) {
                return 1;
            }
            if (i2 == 4) {
                return 2;
            }
            if (i2 == 8) {
                return 3;
            }
            if (i2 == 16) {
                return 4;
            }
            if (i2 == 32) {
                return 5;
            }
            if (i2 == 64) {
                return 6;
            }
            if (i2 == 128) {
                return 7;
            }
            if (i2 == 256) {
                return 8;
            }
            if (i2 == 512) {
                return 9;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i2);
        }

        public static int c() {
            return 2;
        }

        public static int d() {
            return 519;
        }
    }

    private static final class n {
        static int a(int i2) {
            int iStatusBars;
            int i3 = 0;
            for (int i4 = 1; i4 <= 512; i4 <<= 1) {
                if ((i2 & i4) != 0) {
                    if (i4 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i4 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i4 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i4 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i4 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i4 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i4 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i4 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i3 |= iStatusBars;
                }
            }
            return i3;
        }
    }

    private static final class o {
        static int a(int i2) {
            int iStatusBars;
            int i3 = 0;
            for (int i4 = 1; i4 <= 512; i4 <<= 1) {
                if ((i2 & i4) != 0) {
                    if (i4 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i4 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i4 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i4 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i4 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i4 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i4 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i4 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    } else if (i4 == 512) {
                        iStatusBars = WindowInsets.Type.systemOverlays();
                    }
                    i3 |= iStatusBars;
                }
            }
            return i3;
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            f39b = k.f61s;
        } else if (i2 >= 30) {
            f39b = j.f60r;
        } else {
            f39b = l.f62b;
        }
    }

    private Z(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            this.f40a = new k(this, windowInsets);
        } else if (i2 >= 30) {
            this.f40a = new j(this, windowInsets);
        } else {
            this.f40a = new i(this, windowInsets);
        }
    }

    static C0631b m(C0631b c0631b, int i2, int i3, int i4, int i5) {
        int iMax = Math.max(0, c0631b.f7426a - i2);
        int iMax2 = Math.max(0, c0631b.f7427b - i3);
        int iMax3 = Math.max(0, c0631b.f7428c - i4);
        int iMax4 = Math.max(0, c0631b.f7429d - i5);
        return (iMax == i2 && iMax2 == i3 && iMax3 == i4 && iMax4 == i5) ? c0631b : C0631b.b(iMax, iMax2, iMax3, iMax4);
    }

    public static Z u(WindowInsets windowInsets) {
        return v(windowInsets, null);
    }

    public static Z v(WindowInsets windowInsets, View view) {
        Z z2 = new Z((WindowInsets) A.e.f(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            z2.r(L.q(view));
            z2.d(view.getRootView());
            z2.s(view.getWindowSystemUiVisibility());
        }
        return z2;
    }

    public Z a() {
        return this.f40a.a();
    }

    public Z b() {
        return this.f40a.b();
    }

    public Z c() {
        return this.f40a.c();
    }

    void d(View view) {
        this.f40a.d(view);
    }

    public C0088q e() {
        return this.f40a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Z) {
            return A.c.a(this.f40a, ((Z) obj).f40a);
        }
        return false;
    }

    public C0631b f(int i2) {
        return this.f40a.g(i2);
    }

    public C0631b g() {
        return this.f40a.i();
    }

    public int h() {
        return this.f40a.k().f7429d;
    }

    public int hashCode() {
        l lVar = this.f40a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    public int i() {
        return this.f40a.k().f7426a;
    }

    public int j() {
        return this.f40a.k().f7428c;
    }

    public int k() {
        return this.f40a.k().f7427b;
    }

    public Z l(int i2, int i3, int i4, int i5) {
        return this.f40a.m(i2, i3, i4, i5);
    }

    public boolean n() {
        return this.f40a.n();
    }

    public Z o(int i2, int i3, int i4, int i5) {
        return new a(this).c(C0631b.b(i2, i3, i4, i5)).a();
    }

    void p(C0631b[] c0631bArr) {
        this.f40a.p(c0631bArr);
    }

    void q(C0631b c0631b) {
        this.f40a.q(c0631b);
    }

    void r(Z z2) {
        this.f40a.r(z2);
    }

    void s(int i2) {
        this.f40a.s(i2);
    }

    public WindowInsets t() {
        l lVar = this.f40a;
        if (lVar instanceof f) {
            return ((f) lVar).f50c;
        }
        return null;
    }

    private static class b extends e {

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f42c;

        b() {
            this.f42c = new WindowInsets.Builder();
        }

        @Override // B.Z.e
        Z b() {
            a();
            Z zU = Z.u(this.f42c.build());
            zU.p(this.f44b);
            return zU;
        }

        @Override // B.Z.e
        void c(C0631b c0631b) {
            this.f42c.setMandatorySystemGestureInsets(c0631b.e());
        }

        @Override // B.Z.e
        void d(C0631b c0631b) {
            this.f42c.setStableInsets(c0631b.e());
        }

        @Override // B.Z.e
        void e(C0631b c0631b) {
            this.f42c.setSystemGestureInsets(c0631b.e());
        }

        @Override // B.Z.e
        void f(C0631b c0631b) {
            this.f42c.setSystemWindowInsets(c0631b.e());
        }

        @Override // B.Z.e
        void g(C0631b c0631b) {
            this.f42c.setTappableElementInsets(c0631b.e());
        }

        b(Z z2) {
            WindowInsets.Builder builder;
            super(z2);
            WindowInsets windowInsetsT = z2.t();
            if (windowInsetsT != null) {
                builder = new WindowInsets.Builder(windowInsetsT);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f42c = builder;
        }
    }

    private static class g extends f {

        /* renamed from: n, reason: collision with root package name */
        private C0631b f56n;

        g(Z z2, WindowInsets windowInsets) {
            super(z2, windowInsets);
            this.f56n = null;
        }

        @Override // B.Z.l
        Z b() {
            return Z.u(this.f50c.consumeStableInsets());
        }

        @Override // B.Z.l
        Z c() {
            return Z.u(this.f50c.consumeSystemWindowInsets());
        }

        @Override // B.Z.l
        final C0631b i() {
            if (this.f56n == null) {
                this.f56n = C0631b.b(this.f50c.getStableInsetLeft(), this.f50c.getStableInsetTop(), this.f50c.getStableInsetRight(), this.f50c.getStableInsetBottom());
            }
            return this.f56n;
        }

        @Override // B.Z.l
        boolean n() {
            return this.f50c.isConsumed();
        }

        g(Z z2, g gVar) {
            super(z2, gVar);
            this.f56n = null;
            this.f56n = gVar.f56n;
        }
    }

    private static class f extends l {

        /* renamed from: i, reason: collision with root package name */
        private static boolean f45i = false;

        /* renamed from: j, reason: collision with root package name */
        private static Method f46j;

        /* renamed from: k, reason: collision with root package name */
        private static Class f47k;

        /* renamed from: l, reason: collision with root package name */
        private static Field f48l;

        /* renamed from: m, reason: collision with root package name */
        private static Field f49m;

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets f50c;

        /* renamed from: d, reason: collision with root package name */
        private C0631b[] f51d;

        /* renamed from: e, reason: collision with root package name */
        private C0631b f52e;

        /* renamed from: f, reason: collision with root package name */
        private Z f53f;

        /* renamed from: g, reason: collision with root package name */
        C0631b f54g;

        /* renamed from: h, reason: collision with root package name */
        int f55h;

        f(Z z2, WindowInsets windowInsets) {
            super(z2);
            this.f52e = null;
            this.f50c = windowInsets;
        }

        private C0631b t(int i2, boolean z2) {
            C0631b c0631bA = C0631b.f7425e;
            for (int i3 = 1; i3 <= 512; i3 <<= 1) {
                if ((i2 & i3) != 0) {
                    c0631bA = C0631b.a(c0631bA, u(i3, z2));
                }
            }
            return c0631bA;
        }

        private C0631b v() {
            Z z2 = this.f53f;
            return z2 != null ? z2.g() : C0631b.f7425e;
        }

        private C0631b w(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f45i) {
                x();
            }
            Method method = f46j;
            if (method != null && f47k != null && f48l != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f48l.get(f49m.get(objInvoke));
                    if (rect != null) {
                        return C0631b.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e2) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
                }
            }
            return null;
        }

        private static void x() throws ClassNotFoundException, SecurityException {
            try {
                f46j = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f47k = cls;
                f48l = cls.getDeclaredField("mVisibleInsets");
                f49m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f48l.setAccessible(true);
                f49m.setAccessible(true);
            } catch (ReflectiveOperationException e2) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
            }
            f45i = true;
        }

        static boolean y(int i2, int i3) {
            return (i2 & 6) == (i3 & 6);
        }

        @Override // B.Z.l
        void d(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            C0631b c0631bW = w(view);
            if (c0631bW == null) {
                c0631bW = C0631b.f7425e;
            }
            q(c0631bW);
        }

        @Override // B.Z.l
        void e(Z z2) {
            z2.r(this.f53f);
            z2.q(this.f54g);
            z2.s(this.f55h);
        }

        @Override // B.Z.l
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            f fVar = (f) obj;
            return Objects.equals(this.f54g, fVar.f54g) && y(this.f55h, fVar.f55h);
        }

        @Override // B.Z.l
        public C0631b g(int i2) {
            return t(i2, false);
        }

        @Override // B.Z.l
        final C0631b k() {
            if (this.f52e == null) {
                this.f52e = C0631b.b(this.f50c.getSystemWindowInsetLeft(), this.f50c.getSystemWindowInsetTop(), this.f50c.getSystemWindowInsetRight(), this.f50c.getSystemWindowInsetBottom());
            }
            return this.f52e;
        }

        @Override // B.Z.l
        Z m(int i2, int i3, int i4, int i5) {
            a aVar = new a(Z.u(this.f50c));
            aVar.c(Z.m(k(), i2, i3, i4, i5));
            aVar.b(Z.m(i(), i2, i3, i4, i5));
            return aVar.a();
        }

        @Override // B.Z.l
        boolean o() {
            return this.f50c.isRound();
        }

        @Override // B.Z.l
        public void p(C0631b[] c0631bArr) {
            this.f51d = c0631bArr;
        }

        @Override // B.Z.l
        void q(C0631b c0631b) {
            this.f54g = c0631b;
        }

        @Override // B.Z.l
        void r(Z z2) {
            this.f53f = z2;
        }

        @Override // B.Z.l
        void s(int i2) {
            this.f55h = i2;
        }

        protected C0631b u(int i2, boolean z2) {
            C0631b c0631bG;
            int i3;
            if (i2 == 1) {
                return z2 ? C0631b.b(0, Math.max(v().f7427b, k().f7427b), 0, 0) : (this.f55h & 4) != 0 ? C0631b.f7425e : C0631b.b(0, k().f7427b, 0, 0);
            }
            if (i2 == 2) {
                if (z2) {
                    C0631b c0631bV = v();
                    C0631b c0631bI = i();
                    return C0631b.b(Math.max(c0631bV.f7426a, c0631bI.f7426a), 0, Math.max(c0631bV.f7428c, c0631bI.f7428c), Math.max(c0631bV.f7429d, c0631bI.f7429d));
                }
                if ((this.f55h & 2) != 0) {
                    return C0631b.f7425e;
                }
                C0631b c0631bK = k();
                Z z3 = this.f53f;
                c0631bG = z3 != null ? z3.g() : null;
                int iMin = c0631bK.f7429d;
                if (c0631bG != null) {
                    iMin = Math.min(iMin, c0631bG.f7429d);
                }
                return C0631b.b(c0631bK.f7426a, 0, c0631bK.f7428c, iMin);
            }
            if (i2 != 8) {
                if (i2 == 16) {
                    return j();
                }
                if (i2 == 32) {
                    return h();
                }
                if (i2 == 64) {
                    return l();
                }
                if (i2 != 128) {
                    return C0631b.f7425e;
                }
                Z z4 = this.f53f;
                C0088q c0088qE = z4 != null ? z4.e() : f();
                return c0088qE != null ? C0631b.b(c0088qE.b(), c0088qE.d(), c0088qE.c(), c0088qE.a()) : C0631b.f7425e;
            }
            C0631b[] c0631bArr = this.f51d;
            c0631bG = c0631bArr != null ? c0631bArr[m.b(8)] : null;
            if (c0631bG != null) {
                return c0631bG;
            }
            C0631b c0631bK2 = k();
            C0631b c0631bV2 = v();
            int i4 = c0631bK2.f7429d;
            if (i4 > c0631bV2.f7429d) {
                return C0631b.b(0, 0, 0, i4);
            }
            C0631b c0631b = this.f54g;
            return (c0631b == null || c0631b.equals(C0631b.f7425e) || (i3 = this.f54g.f7429d) <= c0631bV2.f7429d) ? C0631b.f7425e : C0631b.b(0, 0, 0, i3);
        }

        f(Z z2, f fVar) {
            this(z2, new WindowInsets(fVar.f50c));
        }
    }

    private static class i extends h {

        /* renamed from: o, reason: collision with root package name */
        private C0631b f57o;

        /* renamed from: p, reason: collision with root package name */
        private C0631b f58p;

        /* renamed from: q, reason: collision with root package name */
        private C0631b f59q;

        i(Z z2, WindowInsets windowInsets) {
            super(z2, windowInsets);
            this.f57o = null;
            this.f58p = null;
            this.f59q = null;
        }

        @Override // B.Z.l
        C0631b h() {
            if (this.f58p == null) {
                this.f58p = C0631b.d(this.f50c.getMandatorySystemGestureInsets());
            }
            return this.f58p;
        }

        @Override // B.Z.l
        C0631b j() {
            if (this.f57o == null) {
                this.f57o = C0631b.d(this.f50c.getSystemGestureInsets());
            }
            return this.f57o;
        }

        @Override // B.Z.l
        C0631b l() {
            if (this.f59q == null) {
                this.f59q = C0631b.d(this.f50c.getTappableElementInsets());
            }
            return this.f59q;
        }

        @Override // B.Z.f, B.Z.l
        Z m(int i2, int i3, int i4, int i5) {
            return Z.u(this.f50c.inset(i2, i3, i4, i5));
        }

        i(Z z2, i iVar) {
            super(z2, iVar);
            this.f57o = null;
            this.f58p = null;
            this.f59q = null;
        }
    }

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final e f41a;

        public a() {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 34) {
                this.f41a = new d();
            } else if (i2 >= 30) {
                this.f41a = new c();
            } else {
                this.f41a = new b();
            }
        }

        public Z a() {
            return this.f41a.b();
        }

        public a b(C0631b c0631b) {
            this.f41a.d(c0631b);
            return this;
        }

        public a c(C0631b c0631b) {
            this.f41a.f(c0631b);
            return this;
        }

        public a(Z z2) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 34) {
                this.f41a = new d(z2);
            } else if (i2 >= 30) {
                this.f41a = new c(z2);
            } else {
                this.f41a = new b(z2);
            }
        }
    }

    public Z(Z z2) {
        if (z2 != null) {
            l lVar = z2.f40a;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 34 && (lVar instanceof k)) {
                this.f40a = new k(this, (k) lVar);
            } else if (i2 >= 30 && (lVar instanceof j)) {
                this.f40a = new j(this, (j) lVar);
            } else if (lVar instanceof i) {
                this.f40a = new i(this, (i) lVar);
            } else if (lVar instanceof h) {
                this.f40a = new h(this, (h) lVar);
            } else if (lVar instanceof g) {
                this.f40a = new g(this, (g) lVar);
            } else if (lVar instanceof f) {
                this.f40a = new f(this, (f) lVar);
            } else {
                this.f40a = new l(this);
            }
            lVar.e(this);
            return;
        }
        this.f40a = new l(this);
    }
}
