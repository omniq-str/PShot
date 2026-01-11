package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.Q;
import d.AbstractC0189a;
import d.AbstractC0191c;
import d.AbstractC0192d;
import e.AbstractC0200a;
import t.AbstractC0630a;

/* renamed from: androidx.appcompat.widget.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0123k {

    /* renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f2312b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    private static C0123k f2313c;

    /* renamed from: a, reason: collision with root package name */
    private Q f2314a;

    /* renamed from: androidx.appcompat.widget.k$a */
    class a implements Q.c {

        /* renamed from: a, reason: collision with root package name */
        private final int[] f2315a = {d.e.f4513R, d.e.f4511P, d.e.f4515a};

        /* renamed from: b, reason: collision with root package name */
        private final int[] f2316b = {d.e.f4529o, d.e.f4497B, d.e.f4534t, d.e.f4530p, d.e.f4531q, d.e.f4533s, d.e.f4532r};

        /* renamed from: c, reason: collision with root package name */
        private final int[] f2317c = {d.e.f4510O, d.e.f4512Q, d.e.f4525k, d.e.f4506K, d.e.f4507L, d.e.f4508M, d.e.f4509N};

        /* renamed from: d, reason: collision with root package name */
        private final int[] f2318d = {d.e.f4537w, d.e.f4523i, d.e.f4536v};

        /* renamed from: e, reason: collision with root package name */
        private final int[] f2319e = {d.e.f4505J, d.e.f4514S};

        /* renamed from: f, reason: collision with root package name */
        private final int[] f2320f = {d.e.f4517c, d.e.f4521g, d.e.f4518d, d.e.f4522h};

        a() {
        }

        private boolean f(int[] iArr, int i2) {
            for (int i3 : iArr) {
                if (i3 == i2) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i2) {
            int iC = V.c(context, AbstractC0189a.f4475t);
            return new ColorStateList(new int[][]{V.f2185b, V.f2188e, V.f2186c, V.f2192i}, new int[]{V.b(context, AbstractC0189a.f4473r), AbstractC0630a.f(iC, i2), AbstractC0630a.f(iC, i2), i2});
        }

        private ColorStateList i(Context context) {
            return h(context, V.c(context, AbstractC0189a.f4472q));
        }

        private ColorStateList j(Context context) {
            return h(context, V.c(context, AbstractC0189a.f4473r));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i2 = AbstractC0189a.f4477v;
            ColorStateList colorStateListE = V.e(context, i2);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = V.f2185b;
                iArr2[0] = V.b(context, i2);
                iArr[1] = V.f2189f;
                iArr2[1] = V.c(context, AbstractC0189a.f4474s);
                iArr[2] = V.f2192i;
                iArr2[2] = V.c(context, i2);
            } else {
                int[] iArr3 = V.f2185b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = V.f2189f;
                iArr2[1] = V.c(context, AbstractC0189a.f4474s);
                iArr[2] = V.f2192i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(Q q2, Context context, int i2) throws Resources.NotFoundException {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i2);
            Drawable drawableI = q2.i(context, d.e.f4501F);
            Drawable drawableI2 = q2.i(context, d.e.f4502G);
            if ((drawableI instanceof BitmapDrawable) && drawableI.getIntrinsicWidth() == dimensionPixelSize && drawableI.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableI;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableI.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableI2 instanceof BitmapDrawable) && drawableI2.getIntrinsicWidth() == dimensionPixelSize && drawableI2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableI2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableI2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i2, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = C0123k.f2312b;
            }
            drawableMutate.setColorFilter(C0123k.e(i2, mode));
        }

        @Override // androidx.appcompat.widget.Q.c
        public Drawable a(Q q2, Context context, int i2) {
            if (i2 == d.e.f4524j) {
                return new LayerDrawable(new Drawable[]{q2.i(context, d.e.f4523i), q2.i(context, d.e.f4525k)});
            }
            if (i2 == d.e.f4539y) {
                return l(q2, context, AbstractC0192d.f4493c);
            }
            if (i2 == d.e.f4538x) {
                return l(q2, context, AbstractC0192d.f4494d);
            }
            if (i2 == d.e.f4540z) {
                return l(q2, context, AbstractC0192d.f4495e);
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0060 A[RETURN] */
        @Override // androidx.appcompat.widget.Q.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean b(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.C0123k.a()
                int[] r1 = r6.f2315a
                boolean r1 = r6.f(r1, r8)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L14
                int r6 = d.AbstractC0189a.f4476u
            L11:
                r1 = r2
            L12:
                r8 = r4
                goto L49
            L14:
                int[] r1 = r6.f2317c
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L1f
                int r6 = d.AbstractC0189a.f4474s
                goto L11
            L1f:
                int[] r1 = r6.f2318d
                boolean r6 = r6.f(r1, r8)
                r1 = 16842801(0x1010031, float:2.3693695E-38)
                if (r6 == 0) goto L2e
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2c:
                r6 = r1
                goto L11
            L2e:
                int r6 = d.e.f4535u
                if (r8 != r6) goto L41
                r6 = 1109603123(0x42233333, float:40.8)
                int r6 = java.lang.Math.round(r6)
                r8 = 16842800(0x1010030, float:2.3693693E-38)
                r1 = r2
                r5 = r8
                r8 = r6
                r6 = r5
                goto L49
            L41:
                int r6 = d.e.f4526l
                if (r8 != r6) goto L46
                goto L2c
            L46:
                r6 = r3
                r1 = r6
                goto L12
            L49:
                if (r1 == 0) goto L60
                android.graphics.drawable.Drawable r9 = r9.mutate()
                int r6 = androidx.appcompat.widget.V.c(r7, r6)
                android.graphics.PorterDuffColorFilter r6 = androidx.appcompat.widget.C0123k.e(r6, r0)
                r9.setColorFilter(r6)
                if (r8 == r4) goto L5f
                r9.setAlpha(r8)
            L5f:
                return r2
            L60:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0123k.a.b(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.Q.c
        public ColorStateList c(Context context, int i2) {
            if (i2 == d.e.f4527m) {
                return AbstractC0200a.a(context, AbstractC0191c.f4487e);
            }
            if (i2 == d.e.f4504I) {
                return AbstractC0200a.a(context, AbstractC0191c.f4490h);
            }
            if (i2 == d.e.f4503H) {
                return k(context);
            }
            if (i2 == d.e.f4520f) {
                return j(context);
            }
            if (i2 == d.e.f4516b) {
                return g(context);
            }
            if (i2 == d.e.f4519e) {
                return i(context);
            }
            if (i2 == d.e.f4499D || i2 == d.e.f4500E) {
                return AbstractC0200a.a(context, AbstractC0191c.f4489g);
            }
            if (f(this.f2316b, i2)) {
                return V.e(context, AbstractC0189a.f4476u);
            }
            if (f(this.f2319e, i2)) {
                return AbstractC0200a.a(context, AbstractC0191c.f4486d);
            }
            if (f(this.f2320f, i2)) {
                return AbstractC0200a.a(context, AbstractC0191c.f4485c);
            }
            if (i2 == d.e.f4496A) {
                return AbstractC0200a.a(context, AbstractC0191c.f4488f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.Q.c
        public boolean d(Context context, int i2, Drawable drawable) {
            if (i2 == d.e.f4498C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i3 = AbstractC0189a.f4476u;
                m(drawableFindDrawableByLayerId, V.c(context, i3), C0123k.f2312b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), V.c(context, i3), C0123k.f2312b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), V.c(context, AbstractC0189a.f4474s), C0123k.f2312b);
                return true;
            }
            if (i2 != d.e.f4539y && i2 != d.e.f4538x && i2 != d.e.f4540z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), V.b(context, AbstractC0189a.f4476u), C0123k.f2312b);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
            int i4 = AbstractC0189a.f4474s;
            m(drawableFindDrawableByLayerId2, V.c(context, i4), C0123k.f2312b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), V.c(context, i4), C0123k.f2312b);
            return true;
        }

        @Override // androidx.appcompat.widget.Q.c
        public PorterDuff.Mode e(int i2) {
            if (i2 == d.e.f4503H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }
    }

    public static synchronized C0123k b() {
        try {
            if (f2313c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2313c;
    }

    public static synchronized PorterDuffColorFilter e(int i2, PorterDuff.Mode mode) {
        return Q.k(i2, mode);
    }

    public static synchronized void h() {
        if (f2313c == null) {
            C0123k c0123k = new C0123k();
            f2313c = c0123k;
            c0123k.f2314a = Q.g();
            f2313c.f2314a.t(new a());
        }
    }

    static void i(Drawable drawable, X x2, int[] iArr) {
        Q.v(drawable, x2, iArr);
    }

    public synchronized Drawable c(Context context, int i2) {
        return this.f2314a.i(context, i2);
    }

    synchronized Drawable d(Context context, int i2, boolean z2) {
        return this.f2314a.j(context, i2, z2);
    }

    synchronized ColorStateList f(Context context, int i2) {
        return this.f2314a.l(context, i2);
    }

    public synchronized void g(Context context) {
        this.f2314a.r(context);
    }
}
