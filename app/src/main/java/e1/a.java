package e1;

import I0.c;
import I0.d;
import I0.k;
import J0.f;

/* loaded from: classes.dex */
public class a extends d {

    /* renamed from: d, reason: collision with root package name */
    private static final String f4793d;

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f4794e;

    static {
        c cVar = c.WBMP;
        f4793d = cVar.a();
        f4794e = cVar.d();
    }

    @Override // I0.d
    protected String[] g() {
        return f4794e;
    }

    @Override // I0.d
    protected I0.b[] h() {
        return new I0.b[]{c.WBMP};
    }

    @Override // I0.d
    public /* bridge */ /* synthetic */ f j(K0.a aVar, k kVar) {
        android.support.v4.media.session.b.a(kVar);
        return l(aVar, null);
    }

    public f l(K0.a aVar, b bVar) {
        return null;
    }
}
