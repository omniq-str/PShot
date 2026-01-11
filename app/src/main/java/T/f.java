package T;

import android.util.Log;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
class f {

    /* renamed from: E, reason: collision with root package name */
    static final int[] f838E;

    /* renamed from: F, reason: collision with root package name */
    static final int[] f839F;

    /* renamed from: G, reason: collision with root package name */
    static final int[][] f840G;

    /* renamed from: a, reason: collision with root package name */
    private final int f845a;

    /* renamed from: b, reason: collision with root package name */
    private final T.c f846b;

    /* renamed from: d, reason: collision with root package name */
    private final T.a f848d;

    /* renamed from: g, reason: collision with root package name */
    private int f851g;

    /* renamed from: h, reason: collision with root package name */
    private h f852h;

    /* renamed from: i, reason: collision with root package name */
    private c f853i;

    /* renamed from: j, reason: collision with root package name */
    private h f854j;

    /* renamed from: k, reason: collision with root package name */
    private h f855k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f856l;

    /* renamed from: m, reason: collision with root package name */
    private byte[] f857m;

    /* renamed from: n, reason: collision with root package name */
    private int f858n;

    /* renamed from: o, reason: collision with root package name */
    private int f859o;

    /* renamed from: p, reason: collision with root package name */
    private int f860p;

    /* renamed from: q, reason: collision with root package name */
    private int f861q;

    /* renamed from: s, reason: collision with root package name */
    private List f863s;

    /* renamed from: u, reason: collision with root package name */
    private final byte[] f865u;

    /* renamed from: v, reason: collision with root package name */
    private final ByteBuffer f866v;

    /* renamed from: w, reason: collision with root package name */
    private static final Charset f841w = Charset.forName("US-ASCII");

    /* renamed from: x, reason: collision with root package name */
    private static final short f842x = T.c.n(T.c.f731G);

    /* renamed from: y, reason: collision with root package name */
    private static final short f843y = T.c.n(T.c.f733H);

    /* renamed from: z, reason: collision with root package name */
    private static final short f844z = T.c.n(T.c.f809q0);

    /* renamed from: A, reason: collision with root package name */
    private static final short f834A = T.c.n(T.c.f735I);

    /* renamed from: B, reason: collision with root package name */
    private static final short f835B = T.c.n(T.c.f737J);

    /* renamed from: C, reason: collision with root package name */
    private static final short f836C = T.c.n(T.c.f798l);

    /* renamed from: D, reason: collision with root package name */
    private static final short f837D = T.c.n(T.c.f806p);

    /* renamed from: c, reason: collision with root package name */
    private final TreeMap f847c = new TreeMap();

    /* renamed from: e, reason: collision with root package name */
    private int f849e = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f850f = 0;

    /* renamed from: r, reason: collision with root package name */
    private short f862r = 0;

    /* renamed from: t, reason: collision with root package name */
    private int f864t = 0;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        h f867a;

        /* renamed from: b, reason: collision with root package name */
        boolean f868b;

        a(h hVar, boolean z2) {
            this.f867a = hVar;
            this.f868b = z2;
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        int f869a;

        /* renamed from: b, reason: collision with root package name */
        boolean f870b;

        b(int i2, boolean z2) {
            this.f869a = i2;
            this.f870b = z2;
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        int f873a;

        /* renamed from: b, reason: collision with root package name */
        int f874b;

        /* renamed from: c, reason: collision with root package name */
        byte[] f875c;
    }

    static {
        int[] iArr = {16, 11, 12, 14, 12, 10, 16, 14, 13, 14, 18, 17, 16, 19, 24, 40, 26, 24, 22, 22, 24, 49, 35, 37, 29, 40, 58, 51, 61, 60, 57, 51, 56, 55, 64, 72, 92, 78, 64, 68, 87, 69, 55, 56, 80, 109, 81, 87, 95, 98, 103, 104, 103, 62, 77, 113, 121, 112, 100, 120, 92, 101, 103, 99};
        f838E = iArr;
        int[] iArr2 = {17, 18, 18, 24, 21, 24, 47, 26, 26, 47, 99, 66, 56, 66, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99};
        f839F = iArr2;
        f840G = new int[][]{iArr, iArr2};
    }

    private f(InputStream inputStream, int i2, T.c cVar) throws IOException, T.d {
        byte[] bArr = new byte[8];
        this.f865u = bArr;
        this.f866v = ByteBuffer.wrap(bArr);
        if (inputStream == null) {
            throw new IOException("Null argument inputStream to ExifParser");
        }
        Log.v("ExifParser", "Reading exif...");
        this.f863s = new ArrayList(0);
        this.f846b = cVar;
        T.a aVarP = P(inputStream);
        this.f848d = aVarP;
        this.f845a = i2;
        if (aVarP == null) {
            return;
        }
        v(aVarP);
        long jK = aVarP.k();
        if (jK > 2147483647L) {
            throw new T.d("Invalid offset " + jK);
        }
        int i3 = (int) jK;
        this.f858n = i3;
        this.f851g = 0;
        if (q(0) || s()) {
            N(0, jK);
            if (jK <= 8) {
                this.f857m = new byte[0];
                return;
            }
            byte[] bArr2 = new byte[i3 - 8];
            this.f857m = bArr2;
            y(bArr2);
        }
    }

    private int B(byte[] bArr, int i2) {
        this.f866v.rewind();
        this.f866v.put(bArr, i2, 4);
        this.f866v.rewind();
        return this.f866v.getInt();
    }

    private short E(byte[] bArr, int i2) {
        this.f866v.rewind();
        this.f866v.put(bArr, i2, 2);
        this.f866v.rewind();
        return this.f866v.getShort();
    }

    private h H() throws IOException, T.d {
        short sH = this.f848d.h();
        short sH2 = this.f848d.h();
        long jK = this.f848d.k();
        if (jK > 2147483647L) {
            throw new T.d("Number of component is larger then Integer.MAX_VALUE");
        }
        if (!h.B(sH2)) {
            Log.w("ExifParser", String.format("Tag %04x: Invalid data type %d", Short.valueOf(sH), Short.valueOf(sH2)));
            this.f848d.skip(4L);
            return null;
        }
        int i2 = (int) jK;
        h hVar = new h(sH, sH2, i2, this.f851g, i2 != 0);
        if (hVar.m() > 4) {
            long jK2 = this.f848d.k();
            if (jK2 > 2147483647L) {
                throw new T.d("offset is larger then Integer.MAX_VALUE");
            }
            if (jK2 >= this.f858n || jK2 < 8 || sH2 != 7) {
                hVar.E((int) jK2);
            } else {
                int iMin = Math.min(this.f857m.length, i2);
                byte[] bArr = new byte[iMin];
                System.arraycopy(this.f857m, ((int) jK2) - 8, bArr, 0, iMin);
                hVar.L(bArr);
            }
        } else {
            boolean zY = hVar.y();
            hVar.C(false);
            A(hVar);
            hVar.C(zY);
            this.f848d.skip(4 - r1);
            hVar.E(this.f848d.c() - 4);
        }
        return hVar;
    }

    private void L(long j2) {
        this.f847c.put(Integer.valueOf((int) j2), new c(3));
    }

    private void N(int i2, long j2) {
        this.f847c.put(Integer.valueOf((int) j2), new b(i2, q(i2)));
    }

    private void O(int i2, long j2) {
        this.f847c.put(Integer.valueOf((int) j2), new c(4, i2));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:200)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:281)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:281)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    private T.a P(java.io.InputStream r17) throws java.io.IOException, T.d {
        /*
            Method dump skipped, instructions count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: T.f.P(java.io.InputStream):T.a");
    }

    private void R(int i2) throws EOFException {
        this.f848d.p(i2);
        while (!this.f847c.isEmpty() && ((Integer) this.f847c.firstKey()).intValue() < i2) {
            this.f847c.pollFirstEntry();
        }
    }

    static int a(byte[] bArr, int i2) {
        return (bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8);
    }

    private void c(h hVar) {
        if (hVar.l() == 0) {
            return;
        }
        short sT = hVar.t();
        int iP = hVar.p();
        if (sT == f842x && b(iP, T.c.f731G)) {
            if (q(2) || q(3)) {
                N(2, hVar.x(0));
                return;
            }
            return;
        }
        if (sT == f843y && b(iP, T.c.f733H)) {
            if (q(4)) {
                N(4, hVar.x(0));
                return;
            }
            return;
        }
        if (sT == f844z && b(iP, T.c.f809q0)) {
            if (q(3)) {
                N(3, hVar.x(0));
                return;
            }
            return;
        }
        if (sT == f834A && b(iP, T.c.f735I)) {
            if (r()) {
                L(hVar.x(0));
                return;
            }
            return;
        }
        if (sT == f835B && b(iP, T.c.f737J)) {
            if (r()) {
                this.f855k = hVar;
                return;
            }
            return;
        }
        if (sT != f836C || !b(iP, T.c.f798l)) {
            if (sT == f837D && b(iP, T.c.f806p) && r() && hVar.z()) {
                this.f854j = hVar;
                return;
            }
            return;
        }
        if (r()) {
            if (!hVar.z()) {
                this.f847c.put(Integer.valueOf(hVar.q()), new a(hVar, false));
                return;
            }
            for (int i2 = 0; i2 < hVar.l(); i2++) {
                if (hVar.n() == 3) {
                    O(i2, hVar.x(i2));
                } else {
                    O(i2, hVar.x(i2));
                }
            }
        }
    }

    private boolean q(int i2) {
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 == 4 && (this.f845a & 8) != 0 : (this.f845a & 16) != 0 : (this.f845a & 4) != 0 : (this.f845a & 2) != 0 : (this.f845a & 1) != 0;
    }

    private boolean r() {
        return (this.f845a & 32) != 0;
    }

    private boolean s() {
        int i2 = this.f851g;
        if (i2 == 0) {
            return q(2) || q(4) || q(3) || q(1);
        }
        if (i2 == 1) {
            return r();
        }
        if (i2 != 2) {
            return false;
        }
        return q(3);
    }

    protected static f u(InputStream inputStream, int i2, T.c cVar) {
        return new f(inputStream, i2, cVar);
    }

    private void v(T.a aVar) throws T.d, EOFException {
        short sH = aVar.h();
        if (18761 == sH) {
            aVar.m(ByteOrder.LITTLE_ENDIAN);
        } else {
            if (19789 != sH) {
                throw new T.d("Invalid TIFF header");
            }
            aVar.m(ByteOrder.BIG_ENDIAN);
        }
        if (aVar.h() != 42) {
            throw new T.d("Invalid TIFF header");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0074 A[PHI: r2
  0x0074: PHI (r2v3 double) = (r2v2 double), (r2v5 double) binds: [B:23:0x004d, B:31:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void w(byte[] r18, int r19) {
        /*
            r17 = this;
            r0 = r18
            r1 = 2
            r2 = 0
            r4 = 0
            r6 = r1
            r7 = 1
        L8:
            int r8 = r0.length
            if (r6 >= r8) goto L77
            int r8 = r6 + 1
            r6 = r0[r6]
            r9 = r6 & 15
            if (r9 >= r1) goto L17
            int[][] r4 = T.f.f840G
            r4 = r4[r9]
        L17:
            r10 = 0
            r11 = r10
        L19:
            r12 = 64
            r13 = 4636737291354636288(0x4059000000000000, double:100.0)
            if (r11 >= r12) goto L4c
            int r12 = r6 >> 4
            if (r12 == 0) goto L2f
            int r12 = r8 + 1
            r15 = r0[r8]
            int r15 = r15 * 256
            int r8 = r8 + 2
            r12 = r0[r12]
            int r12 = r12 + r15
            goto L38
        L2f:
            int r12 = r8 + 1
            r8 = r0[r8]
            r16 = r12
            r12 = r8
            r8 = r16
        L38:
            r15 = r6
            if (r4 == 0) goto L47
            double r5 = (double) r12
            double r5 = r5 * r13
            r13 = r4[r11]
            double r13 = (double) r13
            double r5 = r5 / r13
            double r2 = r2 + r5
            r5 = 1
            if (r12 == r5) goto L48
            r7 = r10
            goto L48
        L47:
            r5 = 1
        L48:
            int r11 = r11 + 1
            r6 = r15
            goto L19
        L4c:
            r5 = 1
            if (r4 == 0) goto L74
            r10 = 4634204016564240384(0x4050000000000000, double:64.0)
            double r2 = r2 / r10
            if (r7 == 0) goto L55
            goto L68
        L55:
            int r6 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            if (r6 > 0) goto L61
            r10 = 4641240890982006784(0x4069000000000000, double:200.0)
            double r10 = r10 - r2
            r12 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r13 = r10 / r12
            goto L68
        L61:
            r10 = 4662219572839972864(0x40b3880000000000, double:5000.0)
            double r13 = r10 / r2
        L68:
            if (r9 != 0) goto L74
            r9 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r13 = r13 + r9
            int r6 = (int) r13
            r9 = r17
            r9.f859o = r6
        L72:
            r6 = r8
            goto L8
        L74:
            r9 = r17
            goto L72
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: T.f.w(byte[], int):void");
    }

    private void x(byte[] bArr, int i2) {
        if (bArr.length > 7) {
            this.f861q = a(bArr, 3);
            this.f860p = a(bArr, 5);
        }
        this.f862r = (short) i2;
    }

    private int z(InputStream inputStream, byte[] bArr, int i2, int i3) throws IOException {
        int iMin = Math.min(1024, i3);
        int i4 = 0;
        while (true) {
            int i5 = inputStream.read(bArr, i2, iMin);
            if (i5 <= 0) {
                return i4;
            }
            i4 += i5;
            i2 += i5;
            iMin = Math.min(iMin, i3 - i4);
        }
    }

    protected void A(h hVar) throws IOException {
        short sN = hVar.n();
        int iL = hVar.l();
        if (iL >= 1711276032) {
            throw new IOException("size out of bounds");
        }
        if (sN == 2 || sN == 7 || sN == 1) {
            int iL2 = hVar.l();
            if (this.f847c.size() > 0 && ((Integer) this.f847c.firstEntry().getKey()).intValue() < this.f848d.c() + iL2) {
                Object value = this.f847c.firstEntry().getValue();
                if (value instanceof c) {
                    Log.w("ExifParser", "Thumbnail overlaps value for tag: \n" + hVar.toString());
                    Log.w("ExifParser", "Invalid thumbnail offset: " + this.f847c.pollFirstEntry().getKey());
                } else {
                    if (value instanceof b) {
                        Log.w("ExifParser", "Ifd " + ((b) value).f869a + " overlaps value for tag: \n" + hVar.toString());
                    } else if (value instanceof a) {
                        Log.w("ExifParser", "Tag value for tag: \n" + ((a) value).f867a.toString() + " overlaps value for tag: \n" + hVar.toString());
                    }
                    int iIntValue = ((Integer) this.f847c.firstEntry().getKey()).intValue() - this.f848d.c();
                    Log.w("ExifParser", "Invalid size of tag: \n" + hVar.toString() + " setting count to: " + iIntValue);
                    hVar.i(iIntValue);
                }
            }
        }
        int i2 = 0;
        switch (hVar.n()) {
            case 1:
            case 7:
                byte[] bArr = new byte[iL];
                y(bArr);
                hVar.L(bArr);
                return;
            case 2:
                hVar.K(F(iL));
                return;
            case 3:
                int[] iArr = new int[iL];
                while (i2 < iL) {
                    iArr[i2] = K();
                    i2++;
                }
                hVar.N(iArr);
                return;
            case 4:
                long[] jArr = new long[iL];
                while (i2 < iL) {
                    jArr[i2] = I();
                    i2++;
                }
                hVar.O(jArr);
                return;
            case 5:
                l[] lVarArr = new l[iL];
                while (i2 < iL) {
                    lVarArr[i2] = J();
                    i2++;
                }
                hVar.P(lVarArr);
                return;
            case 6:
            case 8:
            default:
                return;
            case 9:
                int[] iArr2 = new int[iL];
                while (i2 < iL) {
                    iArr2[i2] = C();
                    i2++;
                }
                hVar.N(iArr2);
                return;
            case 10:
                l[] lVarArr2 = new l[iL];
                while (i2 < iL) {
                    lVarArr2[i2] = D();
                    i2++;
                }
                hVar.P(lVarArr2);
                return;
        }
    }

    protected int C() {
        return this.f848d.e();
    }

    protected l D() {
        return new l(C(), C());
    }

    protected String F(int i2) {
        return G(i2, f841w);
    }

    protected String G(int i2, Charset charset) {
        return i2 > 0 ? this.f848d.i(i2, charset) : "";
    }

    protected long I() {
        return C() & 4294967295L;
    }

    protected l J() {
        return new l(I(), I());
    }

    protected int K() {
        return this.f848d.h() & 65535;
    }

    protected void M(h hVar) {
        if (hVar.q() >= this.f848d.c()) {
            this.f847c.put(Integer.valueOf(hVar.q()), new a(hVar, true));
        }
    }

    protected void Q() throws IOException, T.d {
        int i2 = this.f849e + 2 + (this.f850f * 12);
        int iC = this.f848d.c();
        if (iC > i2) {
            return;
        }
        if (this.f856l) {
            while (iC < i2) {
                h hVarH = H();
                this.f852h = hVarH;
                iC += 12;
                if (hVarH != null) {
                    c(hVarH);
                }
            }
        } else {
            R(i2);
        }
        long jI = I();
        if (this.f851g == 0) {
            if ((q(1) || r()) && jI > 0) {
                N(1, jI);
            }
        }
    }

    public boolean b(int i2, int i3) {
        int i4 = this.f846b.l().get(i3);
        if (i4 == 0) {
            return false;
        }
        return T.c.q(i4, i2);
    }

    protected ByteOrder d() {
        T.a aVar = this.f848d;
        if (aVar != null) {
            return aVar.a();
        }
        return null;
    }

    protected int e() {
        h hVar = this.f855k;
        if (hVar == null) {
            return 0;
        }
        return (int) hVar.x(0);
    }

    protected int f() {
        return this.f851g;
    }

    public int g() {
        return this.f861q;
    }

    public int h() {
        return this.f860p;
    }

    public short i() {
        return this.f862r;
    }

    public int j() {
        return this.f859o;
    }

    public List k() {
        return this.f863s;
    }

    protected int l() {
        return this.f853i.f871a;
    }

    protected int m() {
        h hVar = this.f854j;
        if (hVar == null) {
            return 0;
        }
        return (int) hVar.x(0);
    }

    protected h n() {
        return this.f852h;
    }

    public int o() {
        return this.f864t;
    }

    public boolean p(int i2, int i3) {
        return this.f846b.l().get(T.c.e(i2, (short) i3)) != 0;
    }

    protected int t() throws IOException, T.d {
        T.a aVar = this.f848d;
        if (aVar == null) {
            return 5;
        }
        int iC = aVar.c();
        int i2 = this.f849e + 2 + (this.f850f * 12);
        if (iC < i2) {
            h hVarH = H();
            this.f852h = hVarH;
            if (hVarH == null) {
                return t();
            }
            if (this.f856l) {
                c(hVarH);
            }
            return 1;
        }
        if (iC == i2) {
            if (this.f851g == 0) {
                long jI = I();
                if ((q(1) || r()) && jI != 0) {
                    N(1, jI);
                }
            } else {
                int iIntValue = this.f847c.size() > 0 ? ((Integer) this.f847c.firstEntry().getKey()).intValue() - this.f848d.c() : 4;
                if (iIntValue < 4) {
                    Log.w("ExifParser", "Invalid size of link to next IFD: " + iIntValue);
                } else {
                    long jI2 = I();
                    if (jI2 != 0) {
                        Log.w("ExifParser", "Invalid link to next IFD: " + jI2);
                    }
                }
            }
        }
        while (this.f847c.size() != 0) {
            Map.Entry entryPollFirstEntry = this.f847c.pollFirstEntry();
            Object value = entryPollFirstEntry.getValue();
            try {
                R(((Integer) entryPollFirstEntry.getKey()).intValue());
                if (value instanceof b) {
                    b bVar = (b) value;
                    this.f851g = bVar.f869a;
                    this.f850f = this.f848d.l();
                    int iIntValue2 = ((Integer) entryPollFirstEntry.getKey()).intValue();
                    this.f849e = iIntValue2;
                    if ((this.f850f * 12) + iIntValue2 + 2 > this.f848d.b()) {
                        Log.w("ExifParser", "Invalid size of IFD " + this.f851g);
                        return 5;
                    }
                    this.f856l = s();
                    if (bVar.f870b) {
                        return 0;
                    }
                    Q();
                } else {
                    if (value instanceof c) {
                        c cVar = (c) value;
                        this.f853i = cVar;
                        return cVar.f872b;
                    }
                    a aVar2 = (a) value;
                    h hVar = aVar2.f867a;
                    this.f852h = hVar;
                    if (hVar.n() != 7) {
                        A(this.f852h);
                        c(this.f852h);
                    }
                    if (aVar2.f868b) {
                        return 2;
                    }
                }
            } catch (IOException unused) {
                Log.w("ExifParser", "Failed to skip to data at: " + entryPollFirstEntry.getKey() + " for " + value.getClass().getName() + ", the file may be broken.");
            }
        }
        return 5;
    }

    protected int y(byte[] bArr) {
        return this.f848d.read(bArr);
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        int f871a;

        /* renamed from: b, reason: collision with root package name */
        int f872b;

        c(int i2) {
            this.f871a = 0;
            this.f872b = i2;
        }

        c(int i2, int i3) {
            this.f872b = i2;
            this.f871a = i3;
        }
    }
}
