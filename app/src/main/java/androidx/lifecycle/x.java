package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    private final Map f3292a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Set f3293b = new LinkedHashSet();

    /* renamed from: c, reason: collision with root package name */
    private volatile boolean f3294c = false;

    private static void b(Object obj) throws IOException {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    final void a() {
        this.f3294c = true;
        Map map = this.f3292a;
        if (map != null) {
            synchronized (map) {
                try {
                    Iterator it = this.f3292a.values().iterator();
                    while (it.hasNext()) {
                        b(it.next());
                    }
                } finally {
                }
            }
        }
        Set set = this.f3293b;
        if (set != null) {
            synchronized (set) {
                try {
                    Iterator it2 = this.f3293b.iterator();
                    while (it2.hasNext()) {
                        b((Closeable) it2.next());
                    }
                } finally {
                }
            }
        }
        d();
    }

    Object c(String str) {
        Object obj;
        Map map = this.f3292a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            obj = this.f3292a.get(str);
        }
        return obj;
    }

    protected void d() {
    }
}
