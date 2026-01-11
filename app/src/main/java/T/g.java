package T;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
class g {

    /* renamed from: a, reason: collision with root package name */
    private final c f876a;

    g(c cVar) {
        this.f876a = cVar;
    }

    protected b a(InputStream inputStream, int i2) throws IOException, d {
        f fVarU = f.u(inputStream, i2, this.f876a);
        b bVar = new b(fVarU.d());
        bVar.u(fVarU.k());
        bVar.f718j = fVarU.o();
        bVar.t(fVarU.j());
        bVar.s(fVarU.i());
        int iH = fVarU.h();
        int iG = fVarU.g();
        if (iH > 0 && iG > 0) {
            bVar.r(iH, iG);
        }
        for (int iT = fVarU.t(); iT != 5; iT = fVarU.t()) {
            if (iT == 0) {
                bVar.a(new i(fVarU.f()));
            } else if (iT == 1) {
                h hVarN = fVarU.n();
                if (!hVarN.z()) {
                    fVarU.M(hVarN);
                } else if (fVarU.p(hVarN.p(), hVarN.t())) {
                    bVar.h(hVarN.p()).i(hVarN);
                } else {
                    Log.w("ExifReader", "skip tag because not registered in the tag table:" + hVarN);
                }
            } else if (iT == 2) {
                h hVarN2 = fVarU.n();
                if (hVarN2.n() == 7) {
                    fVarU.A(hVarN2);
                }
                bVar.h(hVarN2.p()).i(hVarN2);
            } else if (iT == 3) {
                int iE = fVarU.e();
                byte[] bArr = new byte[iE];
                if (iE == fVarU.y(bArr)) {
                    bVar.q(bArr);
                } else {
                    Log.w("ExifReader", "Failed to read the compressed thumbnail");
                }
            } else if (iT == 4) {
                int iM = fVarU.m();
                byte[] bArr2 = new byte[iM];
                if (iM == fVarU.y(bArr2)) {
                    bVar.v(fVarU.l(), bArr2);
                } else {
                    Log.w("ExifReader", "Failed to read the strip bytes");
                }
            }
        }
        return bVar;
    }
}
