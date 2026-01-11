package u0;

import java.util.Collections;
import java.util.Map;
import t0.C0644e;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class C extends AbstractC0652B {
    public static int a(int i2) {
        if (i2 < 0) {
            return i2;
        }
        if (i2 < 3) {
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) ((i2 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static final Map b(C0644e c0644e) {
        B0.i.e(c0644e, "pair");
        Map mapSingletonMap = Collections.singletonMap(c0644e.e(), c0644e.f());
        B0.i.d(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    public static final Map c(Map map) {
        B0.i.e(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        B0.i.d(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }
}
