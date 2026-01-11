package T;

import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
class e {

    /* renamed from: a, reason: collision with root package name */
    private final c f831a;

    /* renamed from: b, reason: collision with root package name */
    private b f832b;

    /* renamed from: c, reason: collision with root package name */
    private ByteBuffer f833c = ByteBuffer.allocate(4);

    protected e(c cVar) {
        this.f831a = cVar;
    }

    private int a() {
        i iVarH = this.f832b.h(0);
        int iB = b(iVarH, 8);
        iVarH.e(c.n(c.f731G)).G(iB);
        i iVarH2 = this.f832b.h(2);
        int iB2 = b(iVarH2, iB);
        i iVarH3 = this.f832b.h(3);
        if (iVarH3 != null) {
            iVarH2.e(c.n(c.f809q0)).G(iB2);
            iB2 = b(iVarH3, iB2);
        }
        i iVarH4 = this.f832b.h(4);
        if (iVarH4 != null) {
            iVarH.e(c.n(c.f733H)).G(iB2);
            iB2 = b(iVarH4, iB2);
        }
        i iVarH5 = this.f832b.h(1);
        if (iVarH5 != null) {
            iVarH.h(iB2);
            iB2 = b(iVarH5, iB2);
        }
        if (this.f832b.n()) {
            iVarH5.e(c.n(c.f735I)).G(iB2);
            return iB2 + this.f832b.g().length;
        }
        if (!this.f832b.o()) {
            return iB2;
        }
        long[] jArr = new long[this.f832b.l()];
        for (int i2 = 0; i2 < this.f832b.l(); i2++) {
            jArr[i2] = iB2;
            iB2 += this.f832b.k(i2).length;
        }
        iVarH5.e(c.n(c.f798l)).O(jArr);
        return iB2;
    }

    private int b(i iVar, int i2) {
        int iF = i2 + (iVar.f() * 12) + 6;
        for (h hVar : iVar.a()) {
            if (hVar.m() > 4) {
                hVar.E(iF);
                iF += hVar.m();
            }
        }
        return iF;
    }

    private void c() throws IOException {
        i iVarH = this.f832b.h(0);
        if (iVarH == null) {
            iVarH = new i(0);
            this.f832b.a(iVarH);
        }
        c cVar = this.f831a;
        int i2 = c.f731G;
        h hVarC = cVar.c(i2);
        if (hVarC == null) {
            throw new IOException("No definition for crucial exif tag: " + i2);
        }
        iVarH.i(hVarC);
        i iVarH2 = this.f832b.h(2);
        if (iVarH2 == null) {
            iVarH2 = new i(2);
            this.f832b.a(iVarH2);
        }
        if (this.f832b.h(4) != null) {
            c cVar2 = this.f831a;
            int i3 = c.f733H;
            h hVarC2 = cVar2.c(i3);
            if (hVarC2 == null) {
                throw new IOException("No definition for crucial exif tag: " + i3);
            }
            iVarH.i(hVarC2);
        }
        if (this.f832b.h(3) != null) {
            c cVar3 = this.f831a;
            int i4 = c.f809q0;
            h hVarC3 = cVar3.c(i4);
            if (hVarC3 == null) {
                throw new IOException("No definition for crucial exif tag: " + i4);
            }
            iVarH2.i(hVarC3);
        }
        i iVarH3 = this.f832b.h(1);
        if (this.f832b.n()) {
            if (iVarH3 == null) {
                iVarH3 = new i(1);
                this.f832b.a(iVarH3);
            }
            c cVar4 = this.f831a;
            int i5 = c.f735I;
            h hVarC4 = cVar4.c(i5);
            if (hVarC4 == null) {
                throw new IOException("No definition for crucial exif tag: " + i5);
            }
            iVarH3.i(hVarC4);
            c cVar5 = this.f831a;
            int i6 = c.f737J;
            h hVarC5 = cVar5.c(i6);
            if (hVarC5 == null) {
                throw new IOException("No definition for crucial exif tag: " + i6);
            }
            hVarC5.G(this.f832b.g().length);
            iVarH3.i(hVarC5);
            iVarH3.g(c.n(c.f798l));
            iVarH3.g(c.n(c.f806p));
            return;
        }
        if (!this.f832b.o()) {
            if (iVarH3 != null) {
                iVarH3.g(c.n(c.f798l));
                iVarH3.g(c.n(c.f806p));
                iVarH3.g(c.n(c.f735I));
                iVarH3.g(c.n(c.f737J));
                return;
            }
            return;
        }
        if (iVarH3 == null) {
            iVarH3 = new i(1);
            this.f832b.a(iVarH3);
        }
        int iL = this.f832b.l();
        c cVar6 = this.f831a;
        int i7 = c.f798l;
        h hVarC6 = cVar6.c(i7);
        if (hVarC6 == null) {
            throw new IOException("No definition for crucial exif tag: " + i7);
        }
        c cVar7 = this.f831a;
        int i8 = c.f806p;
        h hVarC7 = cVar7.c(i8);
        if (hVarC7 == null) {
            throw new IOException("No definition for crucial exif tag: " + i8);
        }
        long[] jArr = new long[iL];
        for (int i9 = 0; i9 < this.f832b.l(); i9++) {
            jArr[i9] = this.f832b.k(i9).length;
        }
        hVarC7.O(jArr);
        iVarH3.i(hVarC6);
        iVarH3.i(hVarC7);
        iVarH3.g(c.n(c.f735I));
        iVarH3.g(c.n(c.f737J));
    }

    private ArrayList e(b bVar) {
        ArrayList arrayList = new ArrayList();
        for (h hVar : bVar.e()) {
            if (hVar.u() == null && !c.r(hVar.t())) {
                bVar.p(hVar.t(), hVar.p());
                arrayList.add(hVar);
            }
        }
        return arrayList;
    }

    private void f(k kVar) throws IOException {
        h(this.f832b.h(0), kVar);
        h(this.f832b.h(2), kVar);
        i iVarH = this.f832b.h(3);
        if (iVarH != null) {
            h(iVarH, kVar);
        }
        i iVarH2 = this.f832b.h(4);
        if (iVarH2 != null) {
            h(iVarH2, kVar);
        }
        if (this.f832b.h(1) != null) {
            h(this.f832b.h(1), kVar);
        }
    }

    private void h(i iVar, k kVar) throws IOException {
        h[] hVarArrA = iVar.a();
        kVar.d((short) hVarArrA.length);
        for (h hVar : hVarArrA) {
            kVar.d(hVar.t());
            kVar.d(hVar.n());
            kVar.b(hVar.l());
            if (hVar.m() > 4) {
                kVar.b(hVar.q());
            } else {
                i(hVar, kVar);
                int iM = 4 - hVar.m();
                for (int i2 = 0; i2 < iM; i2++) {
                    kVar.write(0);
                }
            }
        }
        kVar.b(iVar.d());
        for (h hVar2 : hVarArrA) {
            if (hVar2.m() > 4) {
                i(hVar2, kVar);
            }
        }
    }

    static void i(h hVar, k kVar) throws IOException {
        int i2 = 0;
        switch (hVar.n()) {
            case 1:
            case 7:
                byte[] bArr = new byte[hVar.l()];
                hVar.j(bArr);
                kVar.write(bArr);
                break;
            case 2:
                byte[] bArrS = hVar.s();
                if (bArrS.length != hVar.l()) {
                    kVar.write(bArrS);
                    kVar.write(0);
                    break;
                } else {
                    bArrS[bArrS.length - 1] = 0;
                    kVar.write(bArrS);
                    break;
                }
            case 3:
                int iL = hVar.l();
                while (i2 < iL) {
                    kVar.d((short) hVar.x(i2));
                    i2++;
                }
                break;
            case 4:
            case 9:
                int iL2 = hVar.l();
                while (i2 < iL2) {
                    kVar.b((int) hVar.x(i2));
                    i2++;
                }
                break;
            case 5:
            case 10:
                int iL3 = hVar.l();
                while (i2 < iL3) {
                    kVar.c(hVar.r(i2));
                    i2++;
                }
                break;
        }
    }

    private void j(k kVar) throws IOException {
        if (this.f832b.n()) {
            Log.d("ExifOutputStream", "writing thumbnail..");
            kVar.write(this.f832b.g());
        } else if (this.f832b.o()) {
            Log.d("ExifOutputStream", "writing uncompressed strip..");
            for (int i2 = 0; i2 < this.f832b.l(); i2++) {
                kVar.write(this.f832b.k(i2));
            }
        }
    }

    protected void d(b bVar) {
        this.f832b = bVar;
    }

    public void g(OutputStream outputStream) {
        ArrayList arrayListE;
        if (this.f832b == null) {
            return;
        }
        Log.v("ExifOutputStream", "Writing exif data...");
        try {
            arrayListE = e(this.f832b);
        } catch (Exception unused) {
            arrayListE = null;
        }
        c();
        int iA = a() + 8;
        if (iA > 65535) {
            throw new IOException("Exif header is too large (>64Kb)");
        }
        k kVar = new k(new BufferedOutputStream(outputStream, 65536));
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        kVar.a(byteOrder);
        kVar.write(255);
        kVar.write(225);
        kVar.d((short) iA);
        kVar.b(1165519206);
        kVar.d((short) 0);
        if (this.f832b.f() == byteOrder) {
            kVar.d((short) 19789);
        } else {
            kVar.d((short) 18761);
        }
        kVar.a(this.f832b.f());
        kVar.d((short) 42);
        kVar.b(8);
        f(kVar);
        j(kVar);
        if (arrayListE != null) {
            Iterator it = arrayListE.iterator();
            while (it.hasNext()) {
                this.f832b.b((h) it.next());
            }
        }
        kVar.flush();
    }
}
