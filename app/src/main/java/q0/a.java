package Q0;

import I0.c;
import I0.d;
import I0.k;
import J0.f;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public class a extends d {

    /* renamed from: d, reason: collision with root package name */
    private static final String f603d;

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f604e;

    static {
        c cVar = c.ICO;
        f603d = cVar.a();
        f604e = cVar.d();
    }

    public a() {
        super.d(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // I0.d
    protected String[] g() {
        return f604e;
    }

    @Override // I0.d
    protected I0.b[] h() {
        return new I0.b[]{c.ICO};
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
