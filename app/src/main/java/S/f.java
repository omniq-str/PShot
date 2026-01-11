package s;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f7253a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    private static final WeakHashMap f7254b = new WeakHashMap(0);

    /* renamed from: c, reason: collision with root package name */
    private static final Object f7255c = new Object();

    static class a {
        static Drawable a(Resources resources, int i2, Resources.Theme theme) {
            return resources.getDrawable(i2, theme);
        }

        static Drawable b(Resources resources, int i2, int i3, Resources.Theme theme) {
            return resources.getDrawableForDensity(i2, i3, theme);
        }
    }

    static class b {
        static ColorStateList a(Resources resources, int i2, Resources.Theme theme) {
            return resources.getColorStateList(i2, theme);
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        final ColorStateList f7256a;

        /* renamed from: b, reason: collision with root package name */
        final Configuration f7257b;

        /* renamed from: c, reason: collision with root package name */
        final int f7258c;

        c(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f7256a = colorStateList;
            this.f7257b = configuration;
            this.f7258c = theme == null ? 0 : theme.hashCode();
        }
    }

    private static final class d {

        /* renamed from: a, reason: collision with root package name */
        final Resources f7259a;

        /* renamed from: b, reason: collision with root package name */
        final Resources.Theme f7260b;

        d(Resources resources, Resources.Theme theme) {
            this.f7259a = resources;
            this.f7260b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f7259a.equals(dVar.f7259a) && A.c.a(this.f7260b, dVar.f7260b);
        }

        public int hashCode() {
            return A.c.b(this.f7259a, this.f7260b);
        }
    }

    public static abstract class e {
        public static Handler e(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public final void c(final int i2, Handler handler) {
            e(handler).post(new Runnable() { // from class: s.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7263a.f(i2);
                }
            });
        }

        public final void d(final Typeface typeface, Handler handler) {
            e(handler).post(new Runnable() { // from class: s.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7261a.g(typeface);
                }
            });
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public abstract void f(int i2);

        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public abstract void g(Typeface typeface);
    }

    /* renamed from: s.f$f, reason: collision with other inner class name */
    public static final class C0064f {

        /* renamed from: s.f$f$a */
        static class a {
            static void a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        public static void a(Resources.Theme theme) {
            a.a(theme);
        }
    }

    private static void a(d dVar, int i2, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f7255c) {
            try {
                WeakHashMap weakHashMap = f7254b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(dVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(dVar, sparseArray);
                }
                sparseArray.append(i2, new c(colorStateList, dVar.f7259a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.f7258c == r5.hashCode()) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.content.res.ColorStateList b(s.f.d r5, int r6) {
        /*
            java.lang.Object r0 = s.f.f7255c
            monitor-enter(r0)
            java.util.WeakHashMap r1 = s.f.f7254b     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L32
            android.util.SparseArray r1 = (android.util.SparseArray) r1     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L45
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L32
            if (r2 <= 0) goto L45
            java.lang.Object r2 = r1.get(r6)     // Catch: java.lang.Throwable -> L32
            s.f$c r2 = (s.f.c) r2     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L45
            android.content.res.Configuration r3 = r2.f7257b     // Catch: java.lang.Throwable -> L32
            android.content.res.Resources r4 = r5.f7259a     // Catch: java.lang.Throwable -> L32
            android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> L32
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L42
            android.content.res.Resources$Theme r5 = r5.f7260b     // Catch: java.lang.Throwable -> L32
            if (r5 != 0) goto L34
            int r3 = r2.f7258c     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L3e
            goto L34
        L32:
            r5 = move-exception
            goto L48
        L34:
            if (r5 == 0) goto L42
            int r3 = r2.f7258c     // Catch: java.lang.Throwable -> L32
            int r5 = r5.hashCode()     // Catch: java.lang.Throwable -> L32
            if (r3 != r5) goto L42
        L3e:
            android.content.res.ColorStateList r5 = r2.f7256a     // Catch: java.lang.Throwable -> L32
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return r5
        L42:
            r1.remove(r6)     // Catch: java.lang.Throwable -> L32
        L45:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            r5 = 0
            return r5
        L48:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: s.f.b(s.f$d, int):android.content.res.ColorStateList");
    }

    public static ColorStateList c(Resources resources, int i2, Resources.Theme theme) {
        d dVar = new d(resources, theme);
        ColorStateList colorStateListB = b(dVar, i2);
        if (colorStateListB != null) {
            return colorStateListB;
        }
        ColorStateList colorStateListH = h(resources, i2, theme);
        if (colorStateListH == null) {
            return b.a(resources, i2, theme);
        }
        a(dVar, i2, colorStateListH, theme);
        return colorStateListH;
    }

    public static Drawable d(Resources resources, int i2, Resources.Theme theme) {
        return a.a(resources, i2, theme);
    }

    public static Drawable e(Resources resources, int i2, int i3, Resources.Theme theme) {
        return a.b(resources, i2, i3, theme);
    }

    public static Typeface f(Context context, int i2, TypedValue typedValue, int i3, e eVar) {
        if (context.isRestricted()) {
            return null;
        }
        return j(context, i2, typedValue, i3, eVar, null, true, false);
    }

    private static TypedValue g() {
        ThreadLocal threadLocal = f7253a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    private static ColorStateList h(Resources resources, int i2, Resources.Theme theme) {
        if (i(resources, i2)) {
            return null;
        }
        try {
            return s.c.a(resources, resources.getXml(i2), theme);
        } catch (Exception e2) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e2);
            return null;
        }
    }

    private static boolean i(Resources resources, int i2) throws Resources.NotFoundException {
        TypedValue typedValueG = g();
        resources.getValue(i2, typedValueG, true);
        int i3 = typedValueG.type;
        return i3 >= 28 && i3 <= 31;
    }

    private static Typeface j(Context context, int i2, TypedValue typedValue, int i3, e eVar, Handler handler, boolean z2, boolean z3) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        Typeface typefaceK = k(context, resources, typedValue, i2, i3, eVar, handler, z2, z3);
        if (typefaceK != null || eVar != null || z3) {
            return typefaceK;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i2) + " could not be retrieved.");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Typeface k(android.content.Context r16, android.content.res.Resources r17, android.util.TypedValue r18, int r19, int r20, s.f.e r21, android.os.Handler r22, boolean r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s.f.k(android.content.Context, android.content.res.Resources, android.util.TypedValue, int, int, s.f$e, android.os.Handler, boolean, boolean):android.graphics.Typeface");
    }
}
