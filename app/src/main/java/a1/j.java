package a1;

import a1.i;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class j extends I0.d {

    /* renamed from: d, reason: collision with root package name */
    private static final String f1089d;

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f1090e;

    static {
        I0.c cVar = I0.c.TIFF;
        f1089d = cVar.a();
        f1090e = cVar.d();
    }

    @Override // I0.d
    protected String[] g() {
        return f1090e;
    }

    @Override // I0.d
    protected I0.b[] h() {
        return new I0.b[]{I0.c.TIFF};
    }

    public k l() {
        return new k();
    }

    @Override // I0.d
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public J0.f j(K0.a aVar, k kVar) {
        if (kVar == null) {
            kVar = l();
        }
        I0.a aVarH = I0.a.h();
        l lVar = new l(kVar.a());
        b bVarI = lVar.i(aVar, kVar, aVarH);
        List<c> list = bVarI.f1054b;
        i iVar = new i(bVarI);
        for (c cVar : list) {
            i.a aVar2 = new i.a(lVar.c(), cVar);
            Iterator it = cVar.g().iterator();
            while (it.hasNext()) {
                aVar2.e((f) it.next());
            }
            iVar.b(aVar2);
        }
        return iVar;
    }
}
