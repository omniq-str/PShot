package Z0;

import I0.k;
import J0.f;
import java.io.IOException;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public class b extends I0.d {
    public b() {
        d(ByteOrder.BIG_ENDIAN);
    }

    @Override // I0.d
    protected String[] g() {
        return I0.c.RGBE.d();
    }

    @Override // I0.d
    protected I0.b[] h() {
        return new I0.b[]{I0.c.RGBE};
    }

    @Override // I0.d
    public /* bridge */ /* synthetic */ f j(K0.a aVar, k kVar) {
        android.support.v4.media.session.b.a(kVar);
        return l(aVar, null);
    }

    public f l(K0.a aVar, c cVar) throws IOException {
        d dVar = new d(aVar);
        try {
            f fVarA = dVar.a();
            dVar.close();
            return fVarA;
        } catch (Throwable th) {
            try {
                dVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
