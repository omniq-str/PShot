package n;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import n.C0269e;
import n.C0270f;

/* loaded from: classes.dex */
public class g extends q {

    /* renamed from: A0, reason: collision with root package name */
    int f5357A0;

    /* renamed from: B0, reason: collision with root package name */
    int f5358B0;

    /* renamed from: C0, reason: collision with root package name */
    int f5359C0;

    /* renamed from: y0, reason: collision with root package name */
    private p f5377y0;

    /* renamed from: z0, reason: collision with root package name */
    int f5378z0;

    /* renamed from: w0, reason: collision with root package name */
    private boolean f5375w0 = false;

    /* renamed from: x0, reason: collision with root package name */
    protected m.e f5376x0 = new m.e();

    /* renamed from: D0, reason: collision with root package name */
    int f5360D0 = 0;

    /* renamed from: E0, reason: collision with root package name */
    int f5361E0 = 0;

    /* renamed from: F0, reason: collision with root package name */
    C0268d[] f5362F0 = new C0268d[4];

    /* renamed from: G0, reason: collision with root package name */
    C0268d[] f5363G0 = new C0268d[4];

    /* renamed from: H0, reason: collision with root package name */
    public List f5364H0 = new ArrayList();

    /* renamed from: I0, reason: collision with root package name */
    public boolean f5365I0 = false;

    /* renamed from: J0, reason: collision with root package name */
    public boolean f5366J0 = false;

    /* renamed from: K0, reason: collision with root package name */
    public boolean f5367K0 = false;

    /* renamed from: L0, reason: collision with root package name */
    public int f5368L0 = 0;

    /* renamed from: M0, reason: collision with root package name */
    public int f5369M0 = 0;

    /* renamed from: N0, reason: collision with root package name */
    private int f5370N0 = 7;

    /* renamed from: O0, reason: collision with root package name */
    public boolean f5371O0 = false;

    /* renamed from: P0, reason: collision with root package name */
    private boolean f5372P0 = false;

    /* renamed from: Q0, reason: collision with root package name */
    private boolean f5373Q0 = false;

    /* renamed from: R0, reason: collision with root package name */
    int f5374R0 = 0;

    private void P0(C0270f c0270f) {
        int i2 = this.f5360D0 + 1;
        C0268d[] c0268dArr = this.f5363G0;
        if (i2 >= c0268dArr.length) {
            this.f5363G0 = (C0268d[]) Arrays.copyOf(c0268dArr, c0268dArr.length * 2);
        }
        this.f5363G0[this.f5360D0] = new C0268d(c0270f, 0, U0());
        this.f5360D0++;
    }

    private void Q0(C0270f c0270f) {
        int i2 = this.f5361E0 + 1;
        C0268d[] c0268dArr = this.f5362F0;
        if (i2 >= c0268dArr.length) {
            this.f5362F0 = (C0268d[]) Arrays.copyOf(c0268dArr, c0268dArr.length * 2);
        }
        this.f5362F0[this.f5361E0] = new C0268d(c0270f, 1, U0());
        this.f5361E0++;
    }

    private void b1() {
        this.f5360D0 = 0;
        this.f5361E0 = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02c6 A[PHI: r0 r9
  0x02c6: PHI (r0v31 boolean) = (r0v30 boolean), (r0v33 boolean), (r0v33 boolean), (r0v33 boolean) binds: [B:114:0x0289, B:122:0x02ae, B:123:0x02b0, B:125:0x02b6] A[DONT_GENERATE, DONT_INLINE]
  0x02c6: PHI (r9v12 boolean) = (r9v11 boolean), (r9v14 boolean), (r9v14 boolean), (r9v14 boolean) binds: [B:114:0x0289, B:122:0x02ae, B:123:0x02b0, B:125:0x02b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e1  */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v25 */
    @Override // n.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void K0() {
        /*
            Method dump skipped, instructions count: 839
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n.g.K0():void");
    }

    void N0(C0270f c0270f, int i2) {
        if (i2 == 0) {
            P0(c0270f);
        } else if (i2 == 1) {
            Q0(c0270f);
        }
    }

    public boolean O0(m.e eVar) {
        b(eVar);
        int size = this.f5429v0.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0270f c0270f = (C0270f) this.f5429v0.get(i2);
            if (c0270f instanceof g) {
                C0270f.b[] bVarArr = c0270f.f5282E;
                C0270f.b bVar = bVarArr[0];
                C0270f.b bVar2 = bVarArr[1];
                C0270f.b bVar3 = C0270f.b.WRAP_CONTENT;
                if (bVar == bVar3) {
                    c0270f.g0(C0270f.b.FIXED);
                }
                if (bVar2 == bVar3) {
                    c0270f.u0(C0270f.b.FIXED);
                }
                c0270f.b(eVar);
                if (bVar == bVar3) {
                    c0270f.g0(bVar);
                }
                if (bVar2 == bVar3) {
                    c0270f.u0(bVar2);
                }
            } else {
                k.c(this, eVar, c0270f);
                c0270f.b(eVar);
            }
        }
        if (this.f5360D0 > 0) {
            AbstractC0267c.a(this, eVar, 0);
        }
        if (this.f5361E0 > 0) {
            AbstractC0267c.a(this, eVar, 1);
        }
        return true;
    }

    @Override // n.q, n.C0270f
    public void Q() {
        this.f5376x0.E();
        this.f5378z0 = 0;
        this.f5358B0 = 0;
        this.f5357A0 = 0;
        this.f5359C0 = 0;
        this.f5364H0.clear();
        this.f5371O0 = false;
        super.Q();
    }

    public int R0() {
        return this.f5370N0;
    }

    public boolean S0() {
        return false;
    }

    public boolean T0() {
        return this.f5373Q0;
    }

    public boolean U0() {
        return this.f5375w0;
    }

    public boolean V0() {
        return this.f5372P0;
    }

    public void W0() {
        if (!X0(8)) {
            d(this.f5370N0);
        }
        e1();
    }

    public boolean X0(int i2) {
        return (this.f5370N0 & i2) == i2;
    }

    public void Y0(int i2, int i3) {
        n nVar;
        n nVar2;
        C0270f.b bVar = this.f5282E[0];
        C0270f.b bVar2 = C0270f.b.WRAP_CONTENT;
        if (bVar != bVar2 && (nVar2 = this.f5308c) != null) {
            nVar2.h(i2);
        }
        if (this.f5282E[1] == bVar2 || (nVar = this.f5310d) == null) {
            return;
        }
        nVar.h(i3);
    }

    public void Z0() {
        int size = this.f5429v0.size();
        S();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0270f) this.f5429v0.get(i2)).S();
        }
    }

    public void a1() {
        Z0();
        d(this.f5370N0);
    }

    public void c1(int i2) {
        this.f5370N0 = i2;
    }

    @Override // n.C0270f
    public void d(int i2) {
        super.d(i2);
        int size = this.f5429v0.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((C0270f) this.f5429v0.get(i3)).d(i2);
        }
    }

    public void d1(boolean z2) {
        this.f5375w0 = z2;
    }

    public void e1() {
        m mVarF = h(C0269e.d.LEFT).f();
        m mVarF2 = h(C0269e.d.TOP).f();
        mVarF.l(null, 0.0f);
        mVarF2.l(null, 0.0f);
    }

    public void f1(m.e eVar, boolean[] zArr) {
        zArr[2] = false;
        G0(eVar);
        int size = this.f5429v0.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0270f c0270f = (C0270f) this.f5429v0.get(i2);
            c0270f.G0(eVar);
            C0270f.b bVar = c0270f.f5282E[0];
            C0270f.b bVar2 = C0270f.b.MATCH_CONSTRAINT;
            if (bVar == bVar2 && c0270f.D() < c0270f.F()) {
                zArr[2] = true;
            }
            if (c0270f.f5282E[1] == bVar2 && c0270f.r() < c0270f.E()) {
                zArr[2] = true;
            }
        }
    }
}
