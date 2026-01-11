package Y0;

import I0.c;
import I0.d;
import I0.k;
import J0.f;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public class a extends d {

    /* renamed from: d, reason: collision with root package name */
    private static final String f1015d;

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f1016e;

    static {
        c cVar = c.PSD;
        f1015d = cVar.a();
        f1016e = cVar.d();
    }

    public a() {
        super.d(ByteOrder.BIG_ENDIAN);
    }

    @Override // I0.d
    protected String[] g() {
        return (String[]) f1016e.clone();
    }

    @Override // I0.d
    protected I0.b[] h() {
        return new I0.b[]{c.PSD};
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
