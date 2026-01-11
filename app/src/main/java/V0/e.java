package V0;

import W0.g;
import W0.h;
import W0.i;
import W0.j;
import W0.k;
import W0.l;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public class e extends I0.d {

    /* renamed from: d, reason: collision with root package name */
    private static final Logger f970d = Logger.getLogger(e.class.getName());

    /* renamed from: e, reason: collision with root package name */
    private static final String f971e;

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f972f;

    static {
        I0.c cVar = I0.c.PNG;
        f971e = cVar.a();
        f972f = cVar.d();
    }

    private boolean m(int i2, a[] aVarArr) {
        if (aVarArr == null) {
            return true;
        }
        for (a aVar : aVarArr) {
            if (aVar.f953b == i2) {
                return true;
            }
        }
        return false;
    }

    private List n(K0.a aVar, a[] aVarArr, boolean z2) throws IOException {
        InputStream inputStreamC = aVar.c();
        try {
            p(inputStreamC);
            List listO = o(inputStreamC, aVarArr, z2);
            if (inputStreamC != null) {
                inputStreamC.close();
            }
            return listO;
        } catch (Throwable th) {
            if (inputStreamC != null) {
                try {
                    inputStreamC.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private List o(InputStream inputStream, a[] aVarArr, boolean z2) throws IOException, I0.e {
        int iL;
        byte[] bArrQ;
        ArrayList arrayList = new ArrayList();
        do {
            int iL2 = J0.c.l("Length", inputStream, "Not a Valid PNG File", c());
            if (iL2 < 0) {
                throw new I0.e("Invalid PNG chunk length: " + iL2);
            }
            iL = J0.c.l("ChunkType", inputStream, "Not a Valid PNG File", c());
            Logger logger = f970d;
            Level level = Level.FINEST;
            if (logger.isLoggable(level)) {
                J0.c.i("ChunkType", iL);
                b("Length", iL2, 4);
            }
            boolean zM = m(iL, aVarArr);
            if (zM) {
                bArrQ = J0.c.q("Chunk Data", inputStream, iL2, "Not a Valid PNG File: Couldn't read Chunk Data.");
            } else {
                J0.c.u(inputStream, iL2, "Not a Valid PNG File");
                bArrQ = null;
            }
            if (logger.isLoggable(level) && bArrQ != null) {
                b("bytes", bArrQ.length, 4);
            }
            int iL3 = J0.c.l("CRC", inputStream, "Not a Valid PNG File", c());
            if (zM) {
                if (iL == a.iCCP.f953b) {
                    arrayList.add(new W0.c(iL2, iL, iL3, bArrQ));
                } else if (iL == a.tEXt.f953b) {
                    arrayList.add(new j(iL2, iL, iL3, bArrQ));
                } else if (iL == a.zTXt.f953b) {
                    arrayList.add(new k(iL2, iL, iL3, bArrQ));
                } else if (iL == a.IHDR.f953b) {
                    arrayList.add(new W0.e(iL2, iL, iL3, bArrQ));
                } else if (iL == a.PLTE.f953b) {
                    arrayList.add(new h(iL2, iL, iL3, bArrQ));
                } else if (iL == a.pHYs.f953b) {
                    arrayList.add(new g(iL2, iL, iL3, bArrQ));
                } else if (iL == a.sCAL.f953b) {
                    arrayList.add(new i(iL2, iL, iL3, bArrQ));
                } else if (iL == a.IDAT.f953b) {
                    arrayList.add(new W0.d(iL2, iL, iL3, bArrQ));
                } else if (iL == a.gAMA.f953b) {
                    arrayList.add(new W0.b(iL2, iL, iL3, bArrQ));
                } else if (iL == a.iTXt.f953b) {
                    arrayList.add(new W0.f(iL2, iL, iL3, bArrQ));
                } else {
                    arrayList.add(new W0.a(iL2, iL, iL3, bArrQ));
                }
                if (z2) {
                    return arrayList;
                }
            }
        } while (iL != a.IEND.f953b);
        return arrayList;
    }

    @Override // I0.d
    protected String[] g() {
        return (String[]) f972f.clone();
    }

    @Override // I0.d
    protected I0.b[] h() {
        return new I0.b[]{I0.c.PNG};
    }

    @Override // I0.d
    public /* bridge */ /* synthetic */ J0.f j(K0.a aVar, I0.k kVar) {
        android.support.v4.media.session.b.a(kVar);
        return l(aVar, null);
    }

    public J0.f l(K0.a aVar, f fVar) throws IOException {
        List listN = n(aVar, new a[]{a.tEXt, a.zTXt}, false);
        if (listN.isEmpty()) {
            return null;
        }
        J0.e eVar = new J0.e();
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            l lVar = (l) ((W0.a) it.next());
            eVar.c(lVar.e(), lVar.f());
        }
        return eVar;
    }

    public void p(InputStream inputStream) throws IOException, I0.e {
        J0.c.m(inputStream, d.f969a, "Not a Valid PNG Segment: Incorrect Signature");
    }
}
