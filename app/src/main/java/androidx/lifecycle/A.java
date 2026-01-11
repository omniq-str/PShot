package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class A {

    /* renamed from: a, reason: collision with root package name */
    private final Map f3202a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.f3202a.values().iterator();
        while (it.hasNext()) {
            ((x) it.next()).a();
        }
        this.f3202a.clear();
    }

    public final x b(String str) {
        B0.i.e(str, "key");
        return (x) this.f3202a.get(str);
    }

    public final Set c() {
        return new HashSet(this.f3202a.keySet());
    }

    public final void d(String str, x xVar) {
        B0.i.e(str, "key");
        B0.i.e(xVar, "viewModel");
        x xVar2 = (x) this.f3202a.put(str, xVar);
        if (xVar2 != null) {
            xVar2.d();
        }
    }
}
