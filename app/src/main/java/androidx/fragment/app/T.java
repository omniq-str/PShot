package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.f;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class T {

    /* renamed from: a, reason: collision with root package name */
    private final AbstractC0162z f2968a;

    /* renamed from: b, reason: collision with root package name */
    private final ClassLoader f2969b;

    /* renamed from: d, reason: collision with root package name */
    int f2971d;

    /* renamed from: e, reason: collision with root package name */
    int f2972e;

    /* renamed from: f, reason: collision with root package name */
    int f2973f;

    /* renamed from: g, reason: collision with root package name */
    int f2974g;

    /* renamed from: h, reason: collision with root package name */
    int f2975h;

    /* renamed from: i, reason: collision with root package name */
    boolean f2976i;

    /* renamed from: k, reason: collision with root package name */
    String f2978k;

    /* renamed from: l, reason: collision with root package name */
    int f2979l;

    /* renamed from: m, reason: collision with root package name */
    CharSequence f2980m;

    /* renamed from: n, reason: collision with root package name */
    int f2981n;

    /* renamed from: o, reason: collision with root package name */
    CharSequence f2982o;

    /* renamed from: p, reason: collision with root package name */
    ArrayList f2983p;

    /* renamed from: q, reason: collision with root package name */
    ArrayList f2984q;

    /* renamed from: s, reason: collision with root package name */
    ArrayList f2986s;

    /* renamed from: c, reason: collision with root package name */
    ArrayList f2970c = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    boolean f2977j = true;

    /* renamed from: r, reason: collision with root package name */
    boolean f2985r = false;

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        int f2987a;

        /* renamed from: b, reason: collision with root package name */
        Fragment f2988b;

        /* renamed from: c, reason: collision with root package name */
        boolean f2989c;

        /* renamed from: d, reason: collision with root package name */
        int f2990d;

        /* renamed from: e, reason: collision with root package name */
        int f2991e;

        /* renamed from: f, reason: collision with root package name */
        int f2992f;

        /* renamed from: g, reason: collision with root package name */
        int f2993g;

        /* renamed from: h, reason: collision with root package name */
        f.b f2994h;

        /* renamed from: i, reason: collision with root package name */
        f.b f2995i;

        a() {
        }

        a(int i2, Fragment fragment) {
            this.f2987a = i2;
            this.f2988b = fragment;
            this.f2989c = false;
            f.b bVar = f.b.RESUMED;
            this.f2994h = bVar;
            this.f2995i = bVar;
        }

        a(int i2, Fragment fragment, boolean z2) {
            this.f2987a = i2;
            this.f2988b = fragment;
            this.f2989c = z2;
            f.b bVar = f.b.RESUMED;
            this.f2994h = bVar;
            this.f2995i = bVar;
        }

        a(int i2, Fragment fragment, f.b bVar) {
            this.f2987a = i2;
            this.f2988b = fragment;
            this.f2989c = false;
            this.f2994h = fragment.f2783U;
            this.f2995i = bVar;
        }
    }

    T(AbstractC0162z abstractC0162z, ClassLoader classLoader) {
        this.f2968a = abstractC0162z;
        this.f2969b = classLoader;
    }

    public T b(int i2, Fragment fragment) {
        l(i2, fragment, null, 1);
        return this;
    }

    public T c(int i2, Fragment fragment, String str) {
        l(i2, fragment, str, 1);
        return this;
    }

    public final T d(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.f2772J = viewGroup;
        fragment.f2810r = true;
        return c(viewGroup.getId(), fragment, str);
    }

    public T e(Fragment fragment, String str) {
        l(0, fragment, str, 1);
        return this;
    }

    void f(a aVar) {
        this.f2970c.add(aVar);
        aVar.f2990d = this.f2971d;
        aVar.f2991e = this.f2972e;
        aVar.f2992f = this.f2973f;
        aVar.f2993g = this.f2974g;
    }

    public abstract int g();

    public abstract int h();

    public abstract void i();

    public abstract void j();

    public T k() {
        if (this.f2976i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f2977j = false;
        return this;
    }

    void l(int i2, Fragment fragment, String str, int i3) {
        String str2 = fragment.f2782T;
        if (str2 != null) {
            L.c.f(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.f2764B;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.f2764B + " now " + str);
            }
            fragment.f2764B = str;
        }
        if (i2 != 0) {
            if (i2 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i4 = fragment.f2818z;
            if (i4 != 0 && i4 != i2) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.f2818z + " now " + i2);
            }
            fragment.f2818z = i2;
            fragment.f2763A = i2;
        }
        f(new a(i3, fragment));
    }

    public T m(Fragment fragment) {
        f(new a(3, fragment));
        return this;
    }

    T n(boolean z2, Runnable runnable) {
        if (!z2) {
            k();
        }
        if (this.f2986s == null) {
            this.f2986s = new ArrayList();
        }
        this.f2986s.add(runnable);
        return this;
    }

    public T o(Fragment fragment, f.b bVar) {
        f(new a(10, fragment, bVar));
        return this;
    }

    public T p(boolean z2) {
        this.f2985r = z2;
        return this;
    }
}
