package N;

import B0.i;
import N.a;

/* loaded from: classes.dex */
public final class d extends a {
    public d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final void b(a.b bVar, Object obj) {
        i.e(bVar, "key");
        a().put(bVar, obj);
    }

    public d(a aVar) {
        i.e(aVar, "initialExtras");
        a().putAll(aVar.a());
    }

    public /* synthetic */ d(a aVar, int i2, B0.e eVar) {
        this((i2 & 1) != 0 ? a.C0012a.f484b : aVar);
    }
}
