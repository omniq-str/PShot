package l;

import B0.i;
import java.util.LinkedHashMap;
import java.util.Set;

/* renamed from: l.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0260c {

    /* renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f5131a;

    public C0260c(int i2, float f2) {
        this.f5131a = new LinkedHashMap(i2, f2, true);
    }

    public final Object a(Object obj) {
        i.e(obj, "key");
        return this.f5131a.get(obj);
    }

    public final Set b() {
        Set setEntrySet = this.f5131a.entrySet();
        i.d(setEntrySet, "map.entries");
        return setEntrySet;
    }

    public final boolean c() {
        return this.f5131a.isEmpty();
    }

    public final Object d(Object obj, Object obj2) {
        i.e(obj, "key");
        i.e(obj2, "value");
        return this.f5131a.put(obj, obj2);
    }

    public final Object e(Object obj) {
        i.e(obj, "key");
        return this.f5131a.remove(obj);
    }
}
