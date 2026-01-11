package N0;

import I0.b;
import I0.c;
import I0.d;
import I0.k;
import J0.f;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public class a extends d {

    /* renamed from: d, reason: collision with root package name */
    private static final String f490d;

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f491e;

    static {
        c cVar = c.DCX;
        f490d = cVar.a();
        f491e = cVar.d();
    }

    public a() {
        super.d(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // I0.d
    protected String[] g() {
        return f491e;
    }

    @Override // I0.d
    protected b[] h() {
        return new b[]{c.DCX};
    }

    @Override // I0.d
    public /* bridge */ /* synthetic */ f j(K0.a aVar, k kVar) {
        android.support.v4.media.session.b.a(kVar);
        return l(aVar, null);
    }

    public f l(K0.a aVar, U0.b bVar) {
        return null;
    }
}
