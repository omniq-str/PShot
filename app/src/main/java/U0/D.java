package u0;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import t0.C0644e;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class D extends C {
    public static Map d() {
        x xVar = x.f7450a;
        B0.i.c(xVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return xVar;
    }

    public static final Map e(Map map) {
        B0.i.e(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? map : C.c(map) : AbstractC0651A.d();
    }

    public static final void f(Map map, Iterable iterable) {
        B0.i.e(map, "<this>");
        B0.i.e(iterable, "pairs");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            C0644e c0644e = (C0644e) it.next();
            map.put(c0644e.a(), c0644e.d());
        }
    }

    public static Map g(Iterable iterable) {
        B0.i.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return e(h(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return AbstractC0651A.d();
        }
        if (size != 1) {
            return h(iterable, new LinkedHashMap(AbstractC0651A.a(collection.size())));
        }
        return C.b((C0644e) (iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next()));
    }

    public static final Map h(Iterable iterable, Map map) {
        B0.i.e(iterable, "<this>");
        B0.i.e(map, "destination");
        f(map, iterable);
        return map;
    }
}
