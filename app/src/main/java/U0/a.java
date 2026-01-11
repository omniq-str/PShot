package U0;

import I0.c;
import I0.d;
import I0.k;
import J0.f;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public class a extends d {

    /* renamed from: d, reason: collision with root package name */
    private static final String f929d;

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f930e;

    static {
        c cVar = c.PCX;
        f929d = cVar.a();
        f930e = cVar.d();
    }

    public a() {
        super.d(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // I0.d
    protected String[] g() {
        return f930e;
    }

    @Override // I0.d
    protected I0.b[] h() {
        return new I0.b[]{c.PCX};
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
