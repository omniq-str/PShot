package androidx.startup;

import P.b;
import P.c;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    private static volatile a f3394d;

    /* renamed from: e, reason: collision with root package name */
    private static final Object f3395e = new Object();

    /* renamed from: c, reason: collision with root package name */
    final Context f3398c;

    /* renamed from: b, reason: collision with root package name */
    final Set f3397b = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    final Map f3396a = new HashMap();

    a(Context context) {
        this.f3398c = context.getApplicationContext();
    }

    private Object d(Class cls, Set set) {
        Object objB;
        if (Q.a.c()) {
            try {
                Q.a.a(cls.getSimpleName());
            } catch (Throwable th) {
                Q.a.b();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f3396a.containsKey(cls)) {
            objB = this.f3396a.get(cls);
        } else {
            set.add(cls);
            try {
                P.a aVar = (P.a) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = aVar.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!this.f3396a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                objB = aVar.b(this.f3398c);
                set.remove(cls);
                this.f3396a.put(cls, objB);
            } catch (Throwable th2) {
                throw new c(th2);
            }
        }
        Q.a.b();
        return objB;
    }

    public static a e(Context context) {
        if (f3394d == null) {
            synchronized (f3395e) {
                try {
                    if (f3394d == null) {
                        f3394d = new a(context);
                    }
                } finally {
                }
            }
        }
        return f3394d;
    }

    void a() {
        try {
            try {
                Q.a.a("Startup");
                b(this.f3398c.getPackageManager().getProviderInfo(new ComponentName(this.f3398c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
            } catch (PackageManager.NameNotFoundException e2) {
                throw new c(e2);
            }
        } finally {
            Q.a.b();
        }
    }

    void b(Bundle bundle) throws ClassNotFoundException {
        String string = this.f3398c.getString(b.f559a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (P.a.class.isAssignableFrom(cls)) {
                            this.f3397b.add(cls);
                        }
                    }
                }
                Iterator it = this.f3397b.iterator();
                while (it.hasNext()) {
                    d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e2) {
                throw new c(e2);
            }
        }
    }

    Object c(Class cls) {
        Object objD;
        synchronized (f3395e) {
            try {
                objD = this.f3396a.get(cls);
                if (objD == null) {
                    objD = d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objD;
    }

    public Object f(Class cls) {
        return c(cls);
    }

    public boolean g(Class cls) {
        return this.f3397b.contains(cls);
    }
}
