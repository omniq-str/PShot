package X0;

import I0.c;
import I0.d;
import I0.k;
import J0.f;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public class a extends d {

    /* renamed from: d, reason: collision with root package name */
    private static final String f1013d;

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f1014e;

    static {
        c cVar = c.PNM;
        f1013d = cVar.a();
        f1014e = new String[]{c.PAM.a(), c.PBM.a(), c.PGM.a(), cVar.a(), c.PPM.a()};
    }

    public a() {
        super.d(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // I0.d
    protected String[] g() {
        return f1014e;
    }

    @Override // I0.d
    protected I0.b[] h() {
        return new I0.b[]{c.PBM, c.PGM, c.PPM, c.PNM, c.PAM};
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
