package P0;

import I0.d;
import I0.k;
import J0.f;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public class a extends d {

    /* renamed from: d, reason: collision with root package name */
    static final int f560d = c.a("icns");

    /* renamed from: e, reason: collision with root package name */
    private static final String f561e;

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f562f;

    static {
        I0.c cVar = I0.c.ICNS;
        f561e = cVar.a();
        f562f = cVar.d();
    }

    public a() {
        super.d(ByteOrder.BIG_ENDIAN);
    }

    @Override // I0.d
    protected String[] g() {
        return f562f;
    }

    @Override // I0.d
    protected I0.b[] h() {
        return new I0.b[]{I0.c.ICNS};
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
