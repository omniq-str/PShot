package M0;

import I0.c;
import I0.d;
import I0.k;
import J0.f;
import java.nio.ByteOrder;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public class a extends d {

    /* renamed from: d, reason: collision with root package name */
    private static final Logger f479d = Logger.getLogger(a.class.getName());

    /* renamed from: e, reason: collision with root package name */
    private static final String f480e;

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f481f;

    /* renamed from: g, reason: collision with root package name */
    private static final byte[] f482g;

    static {
        c cVar = c.BMP;
        f480e = cVar.a();
        f481f = cVar.d();
        f482g = new byte[]{66, 77};
    }

    public a() {
        super.d(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // I0.d
    protected String[] g() {
        return f481f;
    }

    @Override // I0.d
    protected I0.b[] h() {
        return new I0.b[]{c.BMP};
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
