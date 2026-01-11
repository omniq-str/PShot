package T;

import T.f;
import android.graphics.Bitmap;
import android.util.Log;
import android.util.SparseIntArray;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteOrder;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.TimeZone;

/* loaded from: classes.dex */
public class c {

    /* renamed from: A, reason: collision with root package name */
    public static final int f719A;

    /* renamed from: A0, reason: collision with root package name */
    public static final int f720A0;
    private static final DateFormat A1;

    /* renamed from: B, reason: collision with root package name */
    public static final int f721B;

    /* renamed from: B0, reason: collision with root package name */
    public static final int f722B0;
    private static final DateFormat B1;

    /* renamed from: C, reason: collision with root package name */
    public static final int f723C;

    /* renamed from: C0, reason: collision with root package name */
    public static final int f724C0;
    private static HashSet C1;

    /* renamed from: D, reason: collision with root package name */
    public static final int f725D;

    /* renamed from: D0, reason: collision with root package name */
    public static final int f726D0;
    protected static HashSet D1;

    /* renamed from: E, reason: collision with root package name */
    public static final int f727E;

    /* renamed from: E0, reason: collision with root package name */
    public static final int f728E0;

    /* renamed from: F, reason: collision with root package name */
    public static final int f729F;

    /* renamed from: F0, reason: collision with root package name */
    public static final int f730F0;

    /* renamed from: G, reason: collision with root package name */
    public static final int f731G;

    /* renamed from: G0, reason: collision with root package name */
    public static final int f732G0;

    /* renamed from: H, reason: collision with root package name */
    public static final int f733H;

    /* renamed from: H0, reason: collision with root package name */
    public static final int f734H0;

    /* renamed from: I, reason: collision with root package name */
    public static final int f735I;

    /* renamed from: I0, reason: collision with root package name */
    public static final int f736I0;

    /* renamed from: J, reason: collision with root package name */
    public static final int f737J;

    /* renamed from: J0, reason: collision with root package name */
    public static final int f738J0;

    /* renamed from: K, reason: collision with root package name */
    public static final int f739K;

    /* renamed from: K0, reason: collision with root package name */
    public static final int f740K0;

    /* renamed from: L, reason: collision with root package name */
    public static final int f741L;

    /* renamed from: L0, reason: collision with root package name */
    public static final int f742L0;

    /* renamed from: M, reason: collision with root package name */
    public static final int f743M;

    /* renamed from: M0, reason: collision with root package name */
    public static final int f744M0;

    /* renamed from: N, reason: collision with root package name */
    public static final int f745N;

    /* renamed from: N0, reason: collision with root package name */
    public static final int f746N0;

    /* renamed from: O, reason: collision with root package name */
    public static final int f747O;

    /* renamed from: O0, reason: collision with root package name */
    public static final int f748O0;

    /* renamed from: P, reason: collision with root package name */
    public static final int f749P;

    /* renamed from: P0, reason: collision with root package name */
    public static final int f750P0;

    /* renamed from: Q, reason: collision with root package name */
    public static final int f751Q;

    /* renamed from: Q0, reason: collision with root package name */
    public static final int f752Q0;

    /* renamed from: R, reason: collision with root package name */
    public static final int f753R;

    /* renamed from: R0, reason: collision with root package name */
    public static final int f754R0;

    /* renamed from: S, reason: collision with root package name */
    public static final int f755S;

    /* renamed from: S0, reason: collision with root package name */
    public static final int f756S0;

    /* renamed from: T, reason: collision with root package name */
    public static final int f757T;

    /* renamed from: T0, reason: collision with root package name */
    public static final int f758T0;

    /* renamed from: U, reason: collision with root package name */
    public static final int f759U;

    /* renamed from: U0, reason: collision with root package name */
    public static final int f760U0;

    /* renamed from: V, reason: collision with root package name */
    public static final int f761V;

    /* renamed from: V0, reason: collision with root package name */
    public static final int f762V0;

    /* renamed from: W, reason: collision with root package name */
    public static final int f763W;

    /* renamed from: W0, reason: collision with root package name */
    public static final int f764W0;

    /* renamed from: X, reason: collision with root package name */
    public static final int f765X;

    /* renamed from: X0, reason: collision with root package name */
    public static final int f766X0;

    /* renamed from: Y, reason: collision with root package name */
    public static final int f767Y;

    /* renamed from: Y0, reason: collision with root package name */
    public static final int f768Y0;

    /* renamed from: Z, reason: collision with root package name */
    public static final int f769Z;

    /* renamed from: Z0, reason: collision with root package name */
    public static final int f770Z0;

    /* renamed from: a0, reason: collision with root package name */
    public static final int f771a0;

    /* renamed from: a1, reason: collision with root package name */
    public static final int f772a1;

    /* renamed from: b0, reason: collision with root package name */
    public static final int f773b0;

    /* renamed from: b1, reason: collision with root package name */
    public static final int f774b1;

    /* renamed from: c0, reason: collision with root package name */
    public static final int f775c0;

    /* renamed from: c1, reason: collision with root package name */
    public static final int f776c1;

    /* renamed from: d0, reason: collision with root package name */
    public static final int f778d0;

    /* renamed from: d1, reason: collision with root package name */
    public static final int f779d1;

    /* renamed from: e0, reason: collision with root package name */
    public static final int f781e0;

    /* renamed from: e1, reason: collision with root package name */
    public static final int f782e1;

    /* renamed from: f0, reason: collision with root package name */
    public static final int f784f0;

    /* renamed from: f1, reason: collision with root package name */
    public static final int f785f1;

    /* renamed from: g0, reason: collision with root package name */
    public static final int f787g0;

    /* renamed from: g1, reason: collision with root package name */
    public static final int f788g1;

    /* renamed from: h0, reason: collision with root package name */
    public static final int f790h0;

    /* renamed from: h1, reason: collision with root package name */
    public static final int f791h1;

    /* renamed from: i0, reason: collision with root package name */
    public static final int f793i0;
    public static final int i1;

    /* renamed from: j0, reason: collision with root package name */
    public static final int f795j0;
    public static final int j1;

    /* renamed from: k0, reason: collision with root package name */
    public static final int f797k0;
    public static final int k1;

    /* renamed from: l, reason: collision with root package name */
    public static final int f798l;

    /* renamed from: l0, reason: collision with root package name */
    public static final int f799l0;
    public static final int l1;

    /* renamed from: m, reason: collision with root package name */
    public static final int f800m;

    /* renamed from: m0, reason: collision with root package name */
    public static final int f801m0;
    public static final int m1;

    /* renamed from: n, reason: collision with root package name */
    public static final int f802n;

    /* renamed from: n0, reason: collision with root package name */
    public static final int f803n0;
    public static final int n1;

    /* renamed from: o, reason: collision with root package name */
    public static final int f804o;

    /* renamed from: o0, reason: collision with root package name */
    public static final int f805o0;
    public static final int o1;

    /* renamed from: p, reason: collision with root package name */
    public static final int f806p;

    /* renamed from: p0, reason: collision with root package name */
    public static final int f807p0;
    public static final int p1;

    /* renamed from: q, reason: collision with root package name */
    public static final int f808q;

    /* renamed from: q0, reason: collision with root package name */
    public static final int f809q0;
    public static final int q1;

    /* renamed from: r, reason: collision with root package name */
    public static final int f810r;

    /* renamed from: r0, reason: collision with root package name */
    public static final int f811r0;
    public static final int r1;

    /* renamed from: s, reason: collision with root package name */
    public static final int f812s;

    /* renamed from: s0, reason: collision with root package name */
    public static final int f813s0;
    public static final int s1;

    /* renamed from: t, reason: collision with root package name */
    public static final int f814t;

    /* renamed from: t0, reason: collision with root package name */
    public static final int f815t0;
    public static final int t1;

    /* renamed from: u, reason: collision with root package name */
    public static final int f816u;

    /* renamed from: u0, reason: collision with root package name */
    public static final int f817u0;
    public static final int u1;

    /* renamed from: v, reason: collision with root package name */
    public static final int f818v;

    /* renamed from: v0, reason: collision with root package name */
    public static final int f819v0;
    public static final int v1;

    /* renamed from: w, reason: collision with root package name */
    public static final int f820w;

    /* renamed from: w0, reason: collision with root package name */
    public static final int f821w0;
    public static final int w1;

    /* renamed from: x, reason: collision with root package name */
    public static final int f822x;

    /* renamed from: x0, reason: collision with root package name */
    public static final int f823x0;
    public static final int x1;

    /* renamed from: y, reason: collision with root package name */
    public static final int f824y;

    /* renamed from: y0, reason: collision with root package name */
    public static final int f825y0;
    public static final int y1;

    /* renamed from: z, reason: collision with root package name */
    public static final int f826z;

    /* renamed from: z0, reason: collision with root package name */
    public static final int f827z0;
    public static final ByteOrder z1;

    /* renamed from: a, reason: collision with root package name */
    private b f828a = new b(z1);

    /* renamed from: b, reason: collision with root package name */
    private final Calendar f829b = Calendar.getInstance(TimeZone.getTimeZone("UTC"));

    /* renamed from: c, reason: collision with root package name */
    private SparseIntArray f830c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final int f777d = e(0, 256);

    /* renamed from: e, reason: collision with root package name */
    public static final int f780e = e(0, 257);

    /* renamed from: f, reason: collision with root package name */
    public static final int f783f = e(0, 258);

    /* renamed from: g, reason: collision with root package name */
    public static final int f786g = e(0, 259);

    /* renamed from: h, reason: collision with root package name */
    public static final int f789h = e(0, 262);

    /* renamed from: i, reason: collision with root package name */
    public static final int f792i = e(0, 270);

    /* renamed from: j, reason: collision with root package name */
    public static final int f794j = e(0, 271);

    /* renamed from: k, reason: collision with root package name */
    public static final int f796k = e(0, 272);

    static {
        int iE = e(0, (short) 273);
        f798l = iE;
        f800m = e(0, (short) 274);
        f802n = e(0, (short) 277);
        f804o = e(0, (short) 278);
        int iE2 = e(0, (short) 279);
        f806p = iE2;
        f808q = e(3, (short) 2);
        f810r = e(0, (short) 282);
        f812s = e(0, (short) 283);
        f814t = e(0, (short) 284);
        f816u = e(0, (short) 296);
        f818v = e(0, (short) 301);
        f820w = e(0, (short) 305);
        f822x = e(0, (short) 306);
        f824y = e(0, (short) 315);
        f826z = e(0, (short) 318);
        f719A = e(0, (short) 319);
        f721B = e(0, (short) 529);
        f723C = e(0, (short) 530);
        f725D = e(0, (short) 531);
        f727E = e(0, (short) 532);
        f729F = e(0, (short) -32104);
        int iE3 = e(0, (short) -30871);
        f731G = iE3;
        int iE4 = e(0, (short) -30683);
        f733H = iE4;
        int iE5 = e(1, (short) 513);
        f735I = iE5;
        int iE6 = e(1, (short) 514);
        f737J = iE6;
        f739K = e(2, (short) -32102);
        f741L = e(2, (short) -32099);
        f743M = e(2, (short) -30686);
        f745N = e(2, (short) -30684);
        f747O = e(2, (short) -30681);
        f749P = e(2, (short) -30680);
        f751Q = e(2, (short) -28672);
        f753R = e(2, (short) -28669);
        f755S = e(2, (short) -28668);
        f757T = e(2, (short) -28415);
        f759U = e(2, (short) -28414);
        f761V = e(2, (short) -28159);
        f763W = e(2, (short) -28158);
        f765X = e(2, (short) -28157);
        f767Y = e(2, (short) -28156);
        f769Z = e(2, (short) -28155);
        f771a0 = e(2, (short) -28154);
        f773b0 = e(2, (short) -28153);
        f775c0 = e(2, (short) -28152);
        f778d0 = e(2, (short) -28151);
        f781e0 = e(2, (short) -28150);
        f784f0 = e(2, (short) -28140);
        f787g0 = e(2, (short) -28036);
        f790h0 = e(2, (short) -28026);
        f793i0 = e(2, (short) -28016);
        f795j0 = e(2, (short) -28015);
        f797k0 = e(2, (short) -28014);
        f799l0 = e(2, (short) -24576);
        f801m0 = e(2, (short) -24575);
        f803n0 = e(2, (short) -24574);
        f805o0 = e(2, (short) -24573);
        f807p0 = e(2, (short) -24572);
        int iE7 = e(2, (short) -24571);
        f809q0 = iE7;
        f811r0 = e(2, (short) -24053);
        f813s0 = e(2, (short) -24052);
        f815t0 = e(2, (short) -24050);
        f817u0 = e(2, (short) -24049);
        f819v0 = e(2, (short) -24048);
        f821w0 = e(2, (short) -24044);
        f823x0 = e(2, (short) -24043);
        f825y0 = e(2, (short) -24041);
        f827z0 = e(2, (short) -23808);
        f720A0 = e(2, (short) -23807);
        f722B0 = e(2, (short) -23806);
        f724C0 = e(2, (short) -23551);
        f726D0 = e(2, (short) -23550);
        f728E0 = e(2, (short) -23549);
        f730F0 = e(2, (short) -23548);
        f732G0 = e(2, (short) -23547);
        f734H0 = e(2, (short) -23546);
        f736I0 = e(2, (short) -23545);
        f738J0 = e(2, (short) -23544);
        f740K0 = e(2, (short) -23543);
        f742L0 = e(2, (short) -23542);
        f744M0 = e(2, (short) -23541);
        f746N0 = e(2, (short) -23540);
        f748O0 = e(2, (short) -23520);
        f750P0 = e(2, (short) -23502);
        f752Q0 = e(2, (short) -23501);
        f754R0 = e(2, (short) -23500);
        f756S0 = e(2, (short) -30672);
        f758T0 = e(4, (short) 0);
        f760U0 = e(4, (short) 1);
        f762V0 = e(4, (short) 2);
        f764W0 = e(4, (short) 3);
        f766X0 = e(4, (short) 4);
        f768Y0 = e(4, (short) 5);
        f770Z0 = e(4, (short) 6);
        f772a1 = e(4, (short) 7);
        f774b1 = e(4, (short) 8);
        f776c1 = e(4, (short) 9);
        f779d1 = e(4, (short) 10);
        f782e1 = e(4, (short) 11);
        f785f1 = e(4, (short) 12);
        f788g1 = e(4, (short) 13);
        f791h1 = e(4, (short) 14);
        i1 = e(4, (short) 15);
        j1 = e(4, (short) 16);
        k1 = e(4, (short) 17);
        l1 = e(4, (short) 18);
        m1 = e(4, (short) 19);
        n1 = e(4, (short) 20);
        o1 = e(4, (short) 21);
        p1 = e(4, (short) 22);
        q1 = e(4, (short) 23);
        r1 = e(4, (short) 24);
        s1 = e(4, (short) 25);
        t1 = e(4, (short) 26);
        u1 = e(4, (short) 27);
        v1 = e(4, (short) 28);
        w1 = e(4, (short) 29);
        x1 = e(4, (short) 30);
        y1 = e(3, (short) 1);
        z1 = ByteOrder.BIG_ENDIAN;
        A1 = new SimpleDateFormat("yyyy:MM:dd");
        B1 = new SimpleDateFormat("yyyy:MM:dd kk:mm:ss");
        HashSet hashSet = new HashSet();
        C1 = hashSet;
        hashSet.add(Short.valueOf(n(iE4)));
        C1.add(Short.valueOf(n(iE3)));
        C1.add(Short.valueOf(n(iE5)));
        C1.add(Short.valueOf(n(iE7)));
        C1.add(Short.valueOf(n(iE)));
        HashSet hashSet2 = new HashSet(C1);
        D1 = hashSet2;
        hashSet2.add(Short.valueOf(n(-1)));
        D1.add(Short.valueOf(n(iE6)));
        D1.add(Short.valueOf(n(iE2)));
    }

    public c() {
        A1.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    private static int A(InputStream inputStream, OutputStream outputStream, b bVar) throws IOException {
        c cVar = new c();
        cVar.s(inputStream, 0);
        outputStream.write(255);
        outputStream.write(216);
        List listJ = cVar.f828a.j();
        if (((f.d) listJ.get(0)).f874b != 224) {
            Log.w("ExifInterface", "first section is not a JFIF or EXIF tag");
            outputStream.write(j.f891a);
        }
        e eVar = new e(cVar);
        eVar.d(bVar);
        eVar.g(outputStream);
        for (int i2 = 0; i2 < listJ.size() - 1; i2++) {
            f.d dVar = (f.d) listJ.get(i2);
            outputStream.write(255);
            outputStream.write(dVar.f874b);
            if (dVar.f874b == w1) {
                Log.e("UGH", dVar.f874b + "");
            }
            outputStream.write(dVar.f875c);
        }
        f.d dVar2 = (f.d) listJ.get(listJ.size() - 1);
        outputStream.write(255);
        outputStream.write(dVar2.f874b);
        outputStream.write(dVar2.f875c);
        return cVar.f828a.f718j;
    }

    public static long d(InputStream inputStream, OutputStream outputStream, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        long j2 = 0;
        while (true) {
            int i3 = inputStream.read(bArr);
            if (-1 == i3) {
                break;
            }
            outputStream.write(bArr, 0, i3);
            j2 += i3;
        }
        if (j2 > 2147483647L) {
            return -1L;
        }
        return (int) j2;
    }

    public static int e(int i2, short s2) {
        return (i2 << 16) | (s2 & 65535);
    }

    protected static int f(int i2) {
        return i2 >>> 24;
    }

    protected static int g(int i2) {
        return i2 & 65535;
    }

    protected static int i(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return 0;
        }
        int[] iArrC = i.c();
        int i2 = 0;
        for (int i3 = 0; i3 < 5; i3++) {
            int length = iArr.length;
            int i4 = 0;
            while (true) {
                if (i4 < length) {
                    if (iArrC[i3] == iArr[i4]) {
                        i2 |= 1 << i3;
                        break;
                    }
                    i4++;
                }
            }
        }
        return i2;
    }

    public static int m(int i2) {
        return i2 >>> 16;
    }

    public static short n(int i2) {
        return (short) i2;
    }

    protected static short o(int i2) {
        return (short) ((i2 >> 16) & 255);
    }

    private void p() {
        int i2 = i(new int[]{0, 1}) << 24;
        int i3 = i2 | 131072;
        this.f830c.put(f794j, i3);
        int i4 = 262144 | i2;
        int i5 = i2 | 262145;
        this.f830c.put(f777d, i5);
        this.f830c.put(f780e, i5);
        this.f830c.put(f783f, 196611 | i2);
        int i6 = i2 | 196609;
        this.f830c.put(f786g, i6);
        this.f830c.put(f789h, i6);
        this.f830c.put(f800m, i6);
        this.f830c.put(f802n, i6);
        this.f830c.put(f814t, i6);
        this.f830c.put(f723C, i2 | 196610);
        this.f830c.put(f725D, i6);
        int i7 = i2 | 327681;
        this.f830c.put(f810r, i7);
        this.f830c.put(f812s, i7);
        this.f830c.put(f816u, i6);
        this.f830c.put(f798l, i4);
        this.f830c.put(f804o, i5);
        this.f830c.put(f806p, i4);
        this.f830c.put(f818v, 197376 | i2);
        this.f830c.put(f826z, 327682 | i2);
        int i8 = 327686 | i2;
        this.f830c.put(f719A, i8);
        this.f830c.put(f721B, i2 | 327683);
        this.f830c.put(f727E, i8);
        this.f830c.put(f822x, i2 | 131092);
        this.f830c.put(f792i, i3);
        this.f830c.put(f796k, i3);
        this.f830c.put(f820w, i3);
        this.f830c.put(f824y, i3);
        this.f830c.put(f729F, i3);
        this.f830c.put(f731G, i5);
        this.f830c.put(f733H, i5);
        int i9 = (i(new int[]{1}) << 24) | 262145;
        this.f830c.put(f735I, i9);
        this.f830c.put(f737J, i9);
        int i10 = i(new int[]{2}) << 24;
        int i11 = i10 | 458752;
        int i12 = i10 | 458756;
        this.f830c.put(f751Q, i12);
        this.f830c.put(f799l0, i12);
        int i13 = 196608 | i10;
        int i14 = 196609 | i10;
        this.f830c.put(f801m0, i14);
        this.f830c.put(f757T, i12);
        int i15 = i10 | 327681;
        this.f830c.put(f759U, i15);
        int i16 = 262145 | i10;
        this.f830c.put(f803n0, i16);
        this.f830c.put(f805o0, i16);
        this.f830c.put(f787g0, i11);
        this.f830c.put(f790h0, i11);
        int i17 = i10 | 131072;
        this.f830c.put(f807p0, i10 | 131085);
        int i18 = i10 | 131092;
        this.f830c.put(f753R, i18);
        this.f830c.put(f755S, i18);
        this.f830c.put(f793i0, i17);
        this.f830c.put(f795j0, i17);
        this.f830c.put(f797k0, i17);
        this.f830c.put(f748O0, 131105 | i10);
        this.f830c.put(f750P0, 655364 | i10);
        this.f830c.put(f752Q0, i17);
        this.f830c.put(f754R0, i17);
        this.f830c.put(f756S0, i14);
        this.f830c.put(f739K, i15);
        this.f830c.put(f741L, i15);
        this.f830c.put(f743M, i14);
        this.f830c.put(f745N, i17);
        this.f830c.put(f747O, i13);
        this.f830c.put(f749P, i11);
        int i19 = 655361 | i10;
        this.f830c.put(f761V, i19);
        this.f830c.put(f763W, i15);
        this.f830c.put(f765X, i19);
        this.f830c.put(f767Y, i19);
        this.f830c.put(f769Z, i15);
        this.f830c.put(f771a0, i15);
        this.f830c.put(f773b0, i14);
        this.f830c.put(f775c0, i14);
        this.f830c.put(f778d0, i14);
        this.f830c.put(f781e0, i15);
        this.f830c.put(f784f0, i13);
        this.f830c.put(f811r0, i15);
        this.f830c.put(f813s0, i11);
        this.f830c.put(f815t0, i15);
        this.f830c.put(f817u0, i15);
        this.f830c.put(f819v0, i14);
        this.f830c.put(f821w0, i10 | 196610);
        this.f830c.put(f823x0, i15);
        this.f830c.put(f825y0, i14);
        int i20 = i10 | 458753;
        this.f830c.put(f827z0, i20);
        this.f830c.put(f720A0, i20);
        this.f830c.put(f722B0, i11);
        this.f830c.put(f724C0, i14);
        this.f830c.put(f726D0, i14);
        this.f830c.put(f728E0, i14);
        this.f830c.put(f730F0, i15);
        this.f830c.put(f732G0, i14);
        this.f830c.put(f734H0, i14);
        this.f830c.put(f736I0, i15);
        this.f830c.put(f738J0, i14);
        this.f830c.put(f740K0, i14);
        this.f830c.put(f742L0, i14);
        this.f830c.put(f744M0, i11);
        this.f830c.put(f746N0, i14);
        this.f830c.put(f809q0, i16);
        int i21 = i(new int[]{4}) << 24;
        this.f830c.put(f758T0, 65540 | i21);
        int i22 = i21 | 131072;
        int i23 = 131074 | i21;
        this.f830c.put(f760U0, i23);
        this.f830c.put(f764W0, i23);
        int i24 = 655363 | i21;
        this.f830c.put(f762V0, i24);
        this.f830c.put(f766X0, i24);
        this.f830c.put(f768Y0, 65537 | i21);
        int i25 = i21 | 327681;
        this.f830c.put(f770Z0, i25);
        this.f830c.put(f772a1, i21 | 327683);
        this.f830c.put(f774b1, i22);
        this.f830c.put(f776c1, i23);
        this.f830c.put(f779d1, i23);
        this.f830c.put(f782e1, i25);
        this.f830c.put(f785f1, i23);
        this.f830c.put(f788g1, i25);
        this.f830c.put(f791h1, i23);
        this.f830c.put(i1, i25);
        this.f830c.put(j1, i23);
        this.f830c.put(k1, i25);
        this.f830c.put(l1, i22);
        this.f830c.put(m1, i23);
        this.f830c.put(n1, i25);
        this.f830c.put(q1, i23);
        this.f830c.put(r1, i25);
        this.f830c.put(s1, i23);
        this.f830c.put(t1, i25);
        int i26 = 458752 | i21;
        this.f830c.put(u1, i26);
        this.f830c.put(v1, i26);
        this.f830c.put(w1, 131083 | i21);
        this.f830c.put(x1, i21 | 196619);
        int i27 = i(new int[]{3}) << 24;
        this.f830c.put(y1, i27 | 131072);
        this.f830c.put(f808q, i27 | 458756);
    }

    protected static boolean q(int i2, int i3) {
        int[] iArrC = i.c();
        int iF = f(i2);
        for (int i4 = 0; i4 < iArrC.length; i4++) {
            if (i3 == iArrC[i4] && ((iF >> i4) & 1) == 1) {
                return true;
            }
        }
        return false;
    }

    protected static boolean r(short s2) {
        return C1.contains(Short.valueOf(s2));
    }

    public h a(int i2, int i3, Object obj) {
        int i4 = l().get(i2);
        if (i4 == 0 || obj == null) {
            return null;
        }
        short sO = o(i4);
        int iG = g(i4);
        boolean z2 = iG != 0;
        if (!q(i4, i3)) {
            return null;
        }
        h hVar = new h(n(i2), sO, iG, i3, z2);
        if (hVar.J(obj)) {
            return hVar;
        }
        return null;
    }

    public h b(int i2, Object obj) {
        return a(i2, m(i2), obj);
    }

    protected h c(int i2) {
        int i3 = l().get(i2);
        if (i3 == 0) {
            return null;
        }
        short sO = o(i3);
        int iG = g(i3);
        return new h(n(i2), sO, iG, m(i2), iG != 0);
    }

    public int h(int i2) {
        if (l().get(i2) == 0) {
            return -1;
        }
        return m(i2);
    }

    public h j(int i2) {
        return k(i2, h(i2));
    }

    public h k(int i2, int i3) {
        if (h.A(i3)) {
            return this.f828a.m(n(i2), i3);
        }
        return null;
    }

    protected SparseIntArray l() {
        if (this.f830c == null) {
            this.f830c = new SparseIntArray();
            p();
        }
        return this.f830c;
    }

    public void s(InputStream inputStream, int i2) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("Argument is null");
        }
        try {
            this.f828a = new g(this).a(inputStream, i2);
        } catch (d e2) {
            throw new IOException("Invalid exif format : " + e2);
        }
    }

    public void t(byte[] bArr, int i2) throws IOException {
        s(new ByteArrayInputStream(bArr), i2);
    }

    public boolean u(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap.compress(Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream)) {
            return v(byteArrayOutputStream.toByteArray());
        }
        return false;
    }

    public boolean v(byte[] bArr) {
        this.f828a.d();
        this.f828a.q(bArr);
        return true;
    }

    public h w(h hVar) {
        return this.f828a.b(hVar);
    }

    public boolean x(int i2, int i3, Object obj) {
        h hVarK = k(i2, i3);
        return hVarK != null && hVarK.J(obj);
    }

    public boolean y(int i2, Object obj) {
        return x(i2, h(i2), obj);
    }

    public void z(Bitmap bitmap, OutputStream outputStream, int i2) throws IOException {
        Log.i("ExifInterface", "writeExif");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        int length = byteArrayOutputStream.toByteArray().length;
        byteArrayOutputStream.close();
        A(byteArrayInputStream, outputStream, this.f828a);
        d(byteArrayInputStream, outputStream, length);
        outputStream.flush();
        outputStream.close();
    }
}
