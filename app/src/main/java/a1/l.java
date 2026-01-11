package a1;

import a1.c;
import a1.h;
import b1.s;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class l extends J0.b {

    /* renamed from: c, reason: collision with root package name */
    private final boolean f1096c;

    private static class a implements b {

        /* renamed from: a, reason: collision with root package name */
        private g f1097a;

        /* renamed from: b, reason: collision with root package name */
        private final List f1098b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private final List f1099c = new ArrayList();

        /* renamed from: d, reason: collision with root package name */
        private final boolean f1100d;

        a(k kVar) {
            this.f1100d = kVar.b();
        }

        @Override // a1.l.b
        public boolean a() {
            return this.f1100d;
        }

        @Override // a1.l.b
        public boolean b() {
            return true;
        }

        @Override // a1.l.b
        public boolean c(f fVar) {
            this.f1099c.add(fVar);
            return true;
        }

        @Override // a1.l.b
        public boolean d(c cVar) {
            this.f1098b.add(cVar);
            return true;
        }

        @Override // a1.l.b
        public boolean e(g gVar) {
            this.f1097a = gVar;
            return true;
        }

        public a1.b f() {
            return new a1.b(this.f1097a, this.f1098b, this.f1099c);
        }
    }

    public interface b {
        boolean a();

        boolean b();

        boolean c(f fVar);

        boolean d(c cVar);

        boolean e(g gVar);
    }

    public l(boolean z2) {
        this.f1096c = z2;
    }

    private a1.a e(K0.a aVar, c cVar) throws I0.e {
        c.a aVarJ = cVar.j();
        long j2 = aVarJ.f1063a;
        int iD = aVarJ.f1064b;
        if (iD + j2 > aVar.d()) {
            iD = (int) (aVar.d() - j2);
        }
        byte[] bArrA = aVar.a(j2, iD);
        if (!this.f1096c || (iD >= 2 && (((bArrA[bArrA.length - 2] & 255) << 8) | (bArrA[bArrA.length - 1] & 255)) == 65497)) {
            return new a1.a(j2, iD, bArrA);
        }
        throw new I0.e("JPEG EOI marker could not be found at expected location");
    }

    private ByteOrder f(int i2) throws I0.e {
        if (i2 == 73) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (i2 == 77) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new I0.e("Invalid TIFF byte order " + (i2 & 255));
    }

    private h g(K0.a aVar, c cVar) throws I0.e {
        int i2;
        List listM = cVar.m();
        h.a[] aVarArr = new h.a[listM.size()];
        for (int i3 = 0; i3 < listM.size(); i3++) {
            c.a aVar2 = (c.a) listM.get(i3);
            aVarArr[i3] = new h.a(aVar2.f1063a, aVar2.f1064b, aVar.a(aVar2.f1063a, aVar2.f1064b));
        }
        if (cVar.p()) {
            f fVarE = cVar.e(s.f3977s);
            if (fVarE != null) {
                i2 = fVarE.i();
            } else {
                f fVarE2 = cVar.e(s.f3947d);
                i2 = fVarE2 != null ? fVarE2.i() : Integer.MAX_VALUE;
            }
            return new h.b(aVarArr, i2);
        }
        f fVarE3 = cVar.e(s.f3935U);
        if (fVarE3 == null) {
            throw new I0.e("Can't find tile width field.");
        }
        int i4 = fVarE3.i();
        f fVarE4 = cVar.e(s.f3936V);
        if (fVarE4 != null) {
            return new h.c(aVarArr, i4, fVarE4.i());
        }
        throw new I0.e("Can't find tile length field.");
    }

    private void j(K0.a aVar, I0.a aVar2, b bVar) throws IOException {
        g gVarM = m(aVar);
        if (bVar.e(gVarM)) {
            k(aVar, gVarM.f1078f, 0, aVar2, bVar, new ArrayList());
        }
    }

    private boolean k(K0.a aVar, long j2, int i2, I0.a aVar2, b bVar, List list) {
        return l(aVar, j2, i2, aVar2, bVar, false, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a5 A[Catch: all -> 0x00ae, TryCatch #5 {all -> 0x00ae, blocks: (B:6:0x0023, B:12:0x0033, B:13:0x003b, B:17:0x004a, B:21:0x0086, B:22:0x008a, B:26:0x009b, B:29:0x00a6, B:33:0x00b2, B:36:0x00b7, B:37:0x00e1, B:38:0x00e2, B:44:0x010b, B:46:0x0132, B:48:0x0138, B:49:0x013f, B:51:0x0145, B:52:0x014c, B:57:0x0158, B:59:0x015e, B:62:0x0173, B:64:0x017b, B:66:0x0192, B:76:0x01a5, B:79:0x01ad, B:72:0x019e, B:77:0x01a9, B:81:0x01b7, B:83:0x01bd, B:88:0x01d3, B:93:0x01dd), top: B:111:0x0023, inners: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean l(K0.a r29, long r30, int r32, I0.a r33, a1.l.b r34, boolean r35, java.util.List r36) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.l.l(K0.a, long, int, I0.a, a1.l$b, boolean, java.util.List):boolean");
    }

    private g m(K0.a aVar) throws IOException {
        InputStream inputStreamC = aVar.c();
        try {
            g gVarN = n(inputStreamC);
            if (inputStreamC != null) {
                inputStreamC.close();
            }
            return gVarN;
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

    private g n(InputStream inputStream) throws IOException, I0.e {
        byte bO = J0.c.o("BYTE_ORDER_1", inputStream, "Not a Valid TIFF File");
        byte bO2 = J0.c.o("BYTE_ORDER_2", inputStream, "Not a Valid TIFF File");
        if (bO != bO2) {
            throw new I0.e("Byte Order bytes don't match (" + ((int) bO) + ", " + ((int) bO2) + ").");
        }
        ByteOrder byteOrderF = f(bO);
        d(byteOrderF);
        int iK = J0.c.k("tiffVersion", inputStream, "Not a Valid TIFF File", c());
        if (iK == 42) {
            long jL = J0.c.l("offsetToFirstIFD", inputStream, "Not a Valid TIFF File", c()) & 4294967295L;
            J0.c.u(inputStream, jL - 8, "Not a Valid TIFF File: couldn't find IFDs");
            return new g(byteOrderF, iK, jL);
        }
        throw new I0.e("Unknown Tiff Version: " + iK);
    }

    public void h(K0.a aVar, I0.a aVar2, b bVar) throws IOException {
        j(aVar, aVar2, bVar);
    }

    public a1.b i(K0.a aVar, k kVar, I0.a aVar2) {
        a aVar3 = new a(kVar);
        h(aVar, aVar2, aVar3);
        return aVar3.f();
    }
}
