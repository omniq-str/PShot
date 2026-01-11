package androidx.fragment.app;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import k.C0253a;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public static final U f2996a;

    /* renamed from: b, reason: collision with root package name */
    public static final W f2997b;

    /* renamed from: c, reason: collision with root package name */
    public static final W f2998c;

    static {
        U u2 = new U();
        f2996a = u2;
        f2997b = new V();
        f2998c = u2.b();
    }

    private U() {
    }

    public static final void a(Fragment fragment, Fragment fragment2, boolean z2, C0253a c0253a, boolean z3) {
        B0.i.e(fragment, "inFragment");
        B0.i.e(fragment2, "outFragment");
        B0.i.e(c0253a, "sharedElements");
        if (z2) {
            fragment2.T();
        } else {
            fragment.T();
        }
    }

    private final W b() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("androidx.transition.FragmentTransitionSupport");
            B0.i.c(cls, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            return (W) cls.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void c(C0253a c0253a, C0253a c0253a2) {
        B0.i.e(c0253a, "<this>");
        B0.i.e(c0253a2, "namedViews");
        int size = c0253a.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!c0253a2.containsKey((String) c0253a.i(size))) {
                c0253a.g(size);
            }
        }
    }

    public static final void d(List list, int i2) {
        B0.i.e(list, "views");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i2);
        }
    }
}
