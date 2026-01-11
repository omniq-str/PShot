package T;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
class i {

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f887d = {0, 1, 2, 3, 4};

    /* renamed from: a, reason: collision with root package name */
    private final int f888a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f889b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private int f890c = 0;

    i(int i2) {
        this.f888a = i2;
    }

    protected static int[] c() {
        return f887d;
    }

    protected h[] a() {
        return (h[]) this.f889b.values().toArray(new h[this.f889b.size()]);
    }

    protected int b() {
        return this.f888a;
    }

    protected int d() {
        return this.f890c;
    }

    protected h e(short s2) {
        return (h) this.f889b.get(Short.valueOf(s2));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof i)) {
            i iVar = (i) obj;
            if (iVar.b() == this.f888a && iVar.f() == f()) {
                for (h hVar : iVar.a()) {
                    if (!c.r(hVar.t()) && !hVar.equals((h) this.f889b.get(Short.valueOf(hVar.t())))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    protected int f() {
        return this.f889b.size();
    }

    protected void g(short s2) {
        this.f889b.remove(Short.valueOf(s2));
    }

    protected void h(int i2) {
        this.f890c = i2;
    }

    protected h i(h hVar) {
        hVar.D(this.f888a);
        return (h) this.f889b.put(Short.valueOf(hVar.t()), hVar);
    }
}
