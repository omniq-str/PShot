package m;

import java.util.Arrays;
import java.util.HashMap;
import m.i;
import n.C0269e;
import n.C0270f;

/* loaded from: classes.dex */
public class e {

    /* renamed from: q, reason: collision with root package name */
    private static int f5154q = 1000;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f5155r = 0;

    /* renamed from: c, reason: collision with root package name */
    private a f5158c;

    /* renamed from: f, reason: collision with root package name */
    b[] f5161f;

    /* renamed from: l, reason: collision with root package name */
    final c f5167l;

    /* renamed from: p, reason: collision with root package name */
    private final a f5171p;

    /* renamed from: a, reason: collision with root package name */
    int f5156a = 0;

    /* renamed from: b, reason: collision with root package name */
    private HashMap f5157b = null;

    /* renamed from: d, reason: collision with root package name */
    private int f5159d = 32;

    /* renamed from: e, reason: collision with root package name */
    private int f5160e = 32;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5162g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean[] f5163h = new boolean[32];

    /* renamed from: i, reason: collision with root package name */
    int f5164i = 1;

    /* renamed from: j, reason: collision with root package name */
    int f5165j = 0;

    /* renamed from: k, reason: collision with root package name */
    private int f5166k = 32;

    /* renamed from: m, reason: collision with root package name */
    private i[] f5168m = new i[f5154q];

    /* renamed from: n, reason: collision with root package name */
    private int f5169n = 0;

    /* renamed from: o, reason: collision with root package name */
    private b[] f5170o = new b[32];

    interface a {
        void a(i iVar);

        i b(e eVar, boolean[] zArr);

        void c(a aVar);

        void clear();

        i getKey();
    }

    public e() {
        this.f5161f = null;
        this.f5161f = new b[32];
        D();
        c cVar = new c();
        this.f5167l = cVar;
        this.f5158c = new d(cVar);
        this.f5171p = new b(cVar);
    }

    private final int C(a aVar, boolean z2) {
        for (int i2 = 0; i2 < this.f5164i; i2++) {
            this.f5163h[i2] = false;
        }
        boolean z3 = false;
        int i3 = 0;
        while (!z3) {
            i3++;
            if (i3 >= this.f5164i * 2) {
                return i3;
            }
            if (aVar.getKey() != null) {
                this.f5163h[aVar.getKey().f5176b] = true;
            }
            i iVarB = aVar.b(this, this.f5163h);
            if (iVarB != null) {
                boolean[] zArr = this.f5163h;
                int i4 = iVarB.f5176b;
                if (zArr[i4]) {
                    return i3;
                }
                zArr[i4] = true;
            }
            if (iVarB != null) {
                float f2 = Float.MAX_VALUE;
                int i5 = -1;
                for (int i6 = 0; i6 < this.f5165j; i6++) {
                    b bVar = this.f5161f[i6];
                    if (bVar.f5146a.f5181g != i.a.UNRESTRICTED && !bVar.f5150e && bVar.s(iVarB)) {
                        float f3 = bVar.f5149d.f(iVarB);
                        if (f3 < 0.0f) {
                            float f4 = (-bVar.f5147b) / f3;
                            if (f4 < f2) {
                                i5 = i6;
                                f2 = f4;
                            }
                        }
                    }
                }
                if (i5 > -1) {
                    b bVar2 = this.f5161f[i5];
                    bVar2.f5146a.f5177c = -1;
                    bVar2.v(iVarB);
                    i iVar = bVar2.f5146a;
                    iVar.f5177c = i5;
                    iVar.f(bVar2);
                }
            }
            z3 = true;
        }
        return i3;
    }

    private void D() {
        int i2 = 0;
        while (true) {
            b[] bVarArr = this.f5161f;
            if (i2 >= bVarArr.length) {
                return;
            }
            b bVar = bVarArr[i2];
            if (bVar != null) {
                this.f5167l.f5151a.b(bVar);
            }
            this.f5161f[i2] = null;
            i2++;
        }
    }

    private final void F(b bVar) {
        if (this.f5165j > 0) {
            bVar.f5149d.o(bVar, this.f5161f);
            if (bVar.f5149d.f5135a == 0) {
                bVar.f5150e = true;
            }
        }
    }

    private i a(i.a aVar, String str) {
        i iVar = (i) this.f5167l.f5152b.c();
        if (iVar == null) {
            iVar = new i(aVar, str);
            iVar.e(aVar, str);
        } else {
            iVar.d();
            iVar.e(aVar, str);
        }
        int i2 = this.f5169n;
        int i3 = f5154q;
        if (i2 >= i3) {
            int i4 = i3 * 2;
            f5154q = i4;
            this.f5168m = (i[]) Arrays.copyOf(this.f5168m, i4);
        }
        i[] iVarArr = this.f5168m;
        int i5 = this.f5169n;
        this.f5169n = i5 + 1;
        iVarArr[i5] = iVar;
        return iVar;
    }

    private void g(b bVar) {
        bVar.d(this, 0);
    }

    private final void m(b bVar) {
        b bVar2 = this.f5161f[this.f5165j];
        if (bVar2 != null) {
            this.f5167l.f5151a.b(bVar2);
        }
        b[] bVarArr = this.f5161f;
        int i2 = this.f5165j;
        bVarArr[i2] = bVar;
        i iVar = bVar.f5146a;
        iVar.f5177c = i2;
        this.f5165j = i2 + 1;
        iVar.f(bVar);
    }

    private void o() {
        for (int i2 = 0; i2 < this.f5165j; i2++) {
            b bVar = this.f5161f[i2];
            bVar.f5146a.f5179e = bVar.f5147b;
        }
    }

    public static b t(e eVar, i iVar, i iVar2, i iVar3, float f2, boolean z2) {
        b bVarS = eVar.s();
        if (z2) {
            eVar.g(bVarS);
        }
        return bVarS.i(iVar, iVar2, iVar3, f2);
    }

    private int v(a aVar) {
        for (int i2 = 0; i2 < this.f5165j; i2++) {
            b bVar = this.f5161f[i2];
            if (bVar.f5146a.f5181g != i.a.UNRESTRICTED && bVar.f5147b < 0.0f) {
                boolean z2 = false;
                int i3 = 0;
                while (!z2) {
                    i3++;
                    float f2 = Float.MAX_VALUE;
                    int i4 = -1;
                    int i5 = -1;
                    int i6 = 0;
                    int i7 = 0;
                    while (true) {
                        if (i6 >= this.f5165j) {
                            break;
                        }
                        b bVar2 = this.f5161f[i6];
                        if (bVar2.f5146a.f5181g != i.a.UNRESTRICTED && !bVar2.f5150e && bVar2.f5147b < 0.0f) {
                            for (int i8 = 1; i8 < this.f5164i; i8++) {
                                i iVar = this.f5167l.f5153c[i8];
                                float f3 = bVar2.f5149d.f(iVar);
                                if (f3 > 0.0f) {
                                    for (int i9 = 0; i9 < 7; i9++) {
                                        float f4 = iVar.f5180f[i9] / f3;
                                        if ((f4 < f2 && i9 == i7) || i9 > i7) {
                                            f2 = f4;
                                            i4 = i6;
                                            i5 = i8;
                                            i7 = i9;
                                        }
                                    }
                                }
                            }
                        }
                        i6++;
                    }
                    if (i4 != -1) {
                        b bVar3 = this.f5161f[i4];
                        bVar3.f5146a.f5177c = -1;
                        bVar3.v(this.f5167l.f5153c[i5]);
                        i iVar2 = bVar3.f5146a;
                        iVar2.f5177c = i4;
                        iVar2.f(bVar3);
                    } else {
                        z2 = true;
                    }
                    if (i3 > this.f5164i / 2) {
                        z2 = true;
                    }
                }
                return i3;
            }
        }
        return 0;
    }

    public static f x() {
        return null;
    }

    private void z() {
        int i2 = this.f5159d * 2;
        this.f5159d = i2;
        this.f5161f = (b[]) Arrays.copyOf(this.f5161f, i2);
        c cVar = this.f5167l;
        cVar.f5153c = (i[]) Arrays.copyOf(cVar.f5153c, this.f5159d);
        int i3 = this.f5159d;
        this.f5163h = new boolean[i3];
        this.f5160e = i3;
        this.f5166k = i3;
    }

    public void A() {
        if (!this.f5162g) {
            B(this.f5158c);
            return;
        }
        for (int i2 = 0; i2 < this.f5165j; i2++) {
            if (!this.f5161f[i2].f5150e) {
                B(this.f5158c);
                return;
            }
        }
        o();
    }

    void B(a aVar) {
        F((b) aVar);
        v(aVar);
        C(aVar, false);
        o();
    }

    public void E() {
        c cVar;
        int i2 = 0;
        while (true) {
            cVar = this.f5167l;
            i[] iVarArr = cVar.f5153c;
            if (i2 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i2];
            if (iVar != null) {
                iVar.d();
            }
            i2++;
        }
        cVar.f5152b.a(this.f5168m, this.f5169n);
        this.f5169n = 0;
        Arrays.fill(this.f5167l.f5153c, (Object) null);
        HashMap map = this.f5157b;
        if (map != null) {
            map.clear();
        }
        this.f5156a = 0;
        this.f5158c.clear();
        this.f5164i = 1;
        for (int i3 = 0; i3 < this.f5165j; i3++) {
            this.f5161f[i3].f5148c = false;
        }
        D();
        this.f5165j = 0;
    }

    public void b(C0270f c0270f, C0270f c0270f2, float f2, int i2) {
        C0269e.d dVar = C0269e.d.LEFT;
        i iVarR = r(c0270f.h(dVar));
        C0269e.d dVar2 = C0269e.d.TOP;
        i iVarR2 = r(c0270f.h(dVar2));
        C0269e.d dVar3 = C0269e.d.RIGHT;
        i iVarR3 = r(c0270f.h(dVar3));
        C0269e.d dVar4 = C0269e.d.BOTTOM;
        i iVarR4 = r(c0270f.h(dVar4));
        i iVarR5 = r(c0270f2.h(dVar));
        i iVarR6 = r(c0270f2.h(dVar2));
        i iVarR7 = r(c0270f2.h(dVar3));
        i iVarR8 = r(c0270f2.h(dVar4));
        b bVarS = s();
        double d2 = f2;
        double d3 = i2;
        bVarS.p(iVarR2, iVarR4, iVarR6, iVarR8, (float) (Math.sin(d2) * d3));
        d(bVarS);
        b bVarS2 = s();
        bVarS2.p(iVarR, iVarR3, iVarR5, iVarR7, (float) (Math.cos(d2) * d3));
        d(bVarS2);
    }

    public void c(i iVar, i iVar2, int i2, float f2, i iVar3, i iVar4, int i3, int i4) {
        b bVarS = s();
        bVarS.g(iVar, iVar2, i2, f2, iVar3, iVar4, i3);
        if (i4 != 6) {
            bVarS.d(this, i4);
        }
        d(bVarS);
    }

    public void d(b bVar) {
        i iVarU;
        if (bVar == null) {
            return;
        }
        boolean z2 = true;
        if (this.f5165j + 1 >= this.f5166k || this.f5164i + 1 >= this.f5160e) {
            z();
        }
        boolean z3 = false;
        if (!bVar.f5150e) {
            F(bVar);
            if (bVar.t()) {
                return;
            }
            bVar.q();
            if (bVar.f(this)) {
                i iVarQ = q();
                bVar.f5146a = iVarQ;
                m(bVar);
                this.f5171p.c(bVar);
                C(this.f5171p, true);
                if (iVarQ.f5177c == -1) {
                    if (bVar.f5146a == iVarQ && (iVarU = bVar.u(iVarQ)) != null) {
                        bVar.v(iVarU);
                    }
                    if (!bVar.f5150e) {
                        bVar.f5146a.f(bVar);
                    }
                    this.f5165j--;
                }
            } else {
                z2 = false;
            }
            if (!bVar.r()) {
                return;
            } else {
                z3 = z2;
            }
        }
        if (z3) {
            return;
        }
        m(bVar);
    }

    public b e(i iVar, i iVar2, int i2, int i3) {
        b bVarS = s();
        bVarS.m(iVar, iVar2, i2);
        if (i3 != 6) {
            bVarS.d(this, i3);
        }
        d(bVarS);
        return bVarS;
    }

    public void f(i iVar, int i2) {
        int i3 = iVar.f5177c;
        if (i3 == -1) {
            b bVarS = s();
            bVarS.h(iVar, i2);
            d(bVarS);
            return;
        }
        b bVar = this.f5161f[i3];
        if (bVar.f5150e) {
            bVar.f5147b = i2;
            return;
        }
        if (bVar.f5149d.f5135a == 0) {
            bVar.f5150e = true;
            bVar.f5147b = i2;
        } else {
            b bVarS2 = s();
            bVarS2.l(iVar, i2);
            d(bVarS2);
        }
    }

    public void h(i iVar, i iVar2, boolean z2) {
        b bVarS = s();
        i iVarU = u();
        iVarU.f5178d = 0;
        bVarS.n(iVar, iVar2, iVarU, 0);
        if (z2) {
            n(bVarS, (int) (bVarS.f5149d.f(iVarU) * (-1.0f)), 1);
        }
        d(bVarS);
    }

    public void i(i iVar, i iVar2, int i2, int i3) {
        b bVarS = s();
        i iVarU = u();
        iVarU.f5178d = 0;
        bVarS.n(iVar, iVar2, iVarU, i2);
        if (i3 != 6) {
            n(bVarS, (int) (bVarS.f5149d.f(iVarU) * (-1.0f)), i3);
        }
        d(bVarS);
    }

    public void j(i iVar, i iVar2, boolean z2) {
        b bVarS = s();
        i iVarU = u();
        iVarU.f5178d = 0;
        bVarS.o(iVar, iVar2, iVarU, 0);
        if (z2) {
            n(bVarS, (int) (bVarS.f5149d.f(iVarU) * (-1.0f)), 1);
        }
        d(bVarS);
    }

    public void k(i iVar, i iVar2, int i2, int i3) {
        b bVarS = s();
        i iVarU = u();
        iVarU.f5178d = 0;
        bVarS.o(iVar, iVar2, iVarU, i2);
        if (i3 != 6) {
            n(bVarS, (int) (bVarS.f5149d.f(iVarU) * (-1.0f)), i3);
        }
        d(bVarS);
    }

    public void l(i iVar, i iVar2, i iVar3, i iVar4, float f2, int i2) {
        b bVarS = s();
        bVarS.j(iVar, iVar2, iVar3, iVar4, f2);
        if (i2 != 6) {
            bVarS.d(this, i2);
        }
        d(bVarS);
    }

    void n(b bVar, int i2, int i3) {
        bVar.e(p(i3, null), i2);
    }

    public i p(int i2, String str) {
        if (this.f5164i + 1 >= this.f5160e) {
            z();
        }
        i iVarA = a(i.a.ERROR, str);
        int i3 = this.f5156a + 1;
        this.f5156a = i3;
        this.f5164i++;
        iVarA.f5176b = i3;
        iVarA.f5178d = i2;
        this.f5167l.f5153c[i3] = iVarA;
        this.f5158c.a(iVarA);
        return iVarA;
    }

    public i q() {
        if (this.f5164i + 1 >= this.f5160e) {
            z();
        }
        i iVarA = a(i.a.SLACK, null);
        int i2 = this.f5156a + 1;
        this.f5156a = i2;
        this.f5164i++;
        iVarA.f5176b = i2;
        this.f5167l.f5153c[i2] = iVarA;
        return iVarA;
    }

    public i r(Object obj) {
        i iVarG = null;
        if (obj == null) {
            return null;
        }
        if (this.f5164i + 1 >= this.f5160e) {
            z();
        }
        if (obj instanceof C0269e) {
            C0269e c0269e = (C0269e) obj;
            iVarG = c0269e.g();
            if (iVarG == null) {
                c0269e.n(this.f5167l);
                iVarG = c0269e.g();
            }
            int i2 = iVarG.f5176b;
            if (i2 == -1 || i2 > this.f5156a || this.f5167l.f5153c[i2] == null) {
                if (i2 != -1) {
                    iVarG.d();
                }
                int i3 = this.f5156a + 1;
                this.f5156a = i3;
                this.f5164i++;
                iVarG.f5176b = i3;
                iVarG.f5181g = i.a.UNRESTRICTED;
                this.f5167l.f5153c[i3] = iVarG;
            }
        }
        return iVarG;
    }

    public b s() {
        b bVar = (b) this.f5167l.f5151a.c();
        if (bVar == null) {
            bVar = new b(this.f5167l);
        } else {
            bVar.w();
        }
        i.b();
        return bVar;
    }

    public i u() {
        if (this.f5164i + 1 >= this.f5160e) {
            z();
        }
        i iVarA = a(i.a.SLACK, null);
        int i2 = this.f5156a + 1;
        this.f5156a = i2;
        this.f5164i++;
        iVarA.f5176b = i2;
        this.f5167l.f5153c[i2] = iVarA;
        return iVarA;
    }

    public c w() {
        return this.f5167l;
    }

    public int y(Object obj) {
        i iVarG = ((C0269e) obj).g();
        if (iVarG != null) {
            return (int) (iVarG.f5179e + 0.5f);
        }
        return 0;
    }
}
