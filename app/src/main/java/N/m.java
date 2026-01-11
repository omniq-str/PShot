package n;

import n.C0269e;

/* loaded from: classes.dex */
public class m extends o {

    /* renamed from: c, reason: collision with root package name */
    C0269e f5403c;

    /* renamed from: d, reason: collision with root package name */
    float f5404d;

    /* renamed from: e, reason: collision with root package name */
    m f5405e;

    /* renamed from: f, reason: collision with root package name */
    float f5406f;

    /* renamed from: g, reason: collision with root package name */
    m f5407g;

    /* renamed from: h, reason: collision with root package name */
    float f5408h;

    /* renamed from: j, reason: collision with root package name */
    private m f5410j;

    /* renamed from: k, reason: collision with root package name */
    private float f5411k;

    /* renamed from: i, reason: collision with root package name */
    int f5409i = 0;

    /* renamed from: l, reason: collision with root package name */
    private n f5412l = null;

    /* renamed from: m, reason: collision with root package name */
    private int f5413m = 1;

    /* renamed from: n, reason: collision with root package name */
    private n f5414n = null;

    /* renamed from: o, reason: collision with root package name */
    private int f5415o = 1;

    public m(C0269e c0269e) {
        this.f5403c = c0269e;
    }

    @Override // n.o
    public void e() {
        super.e();
        this.f5405e = null;
        this.f5406f = 0.0f;
        this.f5412l = null;
        this.f5413m = 1;
        this.f5414n = null;
        this.f5415o = 1;
        this.f5407g = null;
        this.f5408h = 0.0f;
        this.f5404d = 0.0f;
        this.f5410j = null;
        this.f5411k = 0.0f;
        this.f5409i = 0;
    }

    @Override // n.o
    public void f() {
        int i2;
        m mVar;
        m mVar2;
        m mVar3;
        m mVar4;
        m mVar5;
        m mVar6;
        float fD;
        float f2;
        m mVar7;
        boolean z2 = true;
        if (this.f5418b == 1 || (i2 = this.f5409i) == 4) {
            return;
        }
        n nVar = this.f5412l;
        if (nVar != null) {
            if (nVar.f5418b != 1) {
                return;
            } else {
                this.f5406f = this.f5413m * nVar.f5416c;
            }
        }
        n nVar2 = this.f5414n;
        if (nVar2 != null) {
            if (nVar2.f5418b != 1) {
                return;
            } else {
                this.f5411k = this.f5415o * nVar2.f5416c;
            }
        }
        if (i2 == 1 && ((mVar7 = this.f5405e) == null || mVar7.f5418b == 1)) {
            if (mVar7 == null) {
                this.f5407g = this;
                this.f5408h = this.f5406f;
            } else {
                this.f5407g = mVar7.f5407g;
                this.f5408h = mVar7.f5408h + this.f5406f;
            }
            b();
            return;
        }
        if (i2 != 2 || (mVar4 = this.f5405e) == null || mVar4.f5418b != 1 || (mVar5 = this.f5410j) == null || (mVar6 = mVar5.f5405e) == null || mVar6.f5418b != 1) {
            if (i2 != 3 || (mVar = this.f5405e) == null || mVar.f5418b != 1 || (mVar2 = this.f5410j) == null || (mVar3 = mVar2.f5405e) == null || mVar3.f5418b != 1) {
                if (i2 == 5) {
                    this.f5403c.f5250b.U();
                    return;
                }
                return;
            }
            m.e.x();
            m mVar8 = this.f5405e;
            this.f5407g = mVar8.f5407g;
            m mVar9 = this.f5410j;
            m mVar10 = mVar9.f5405e;
            mVar9.f5407g = mVar10.f5407g;
            this.f5408h = mVar8.f5408h + this.f5406f;
            mVar9.f5408h = mVar10.f5408h + mVar9.f5406f;
            b();
            this.f5410j.b();
            return;
        }
        m.e.x();
        m mVar11 = this.f5405e;
        this.f5407g = mVar11.f5407g;
        m mVar12 = this.f5410j;
        m mVar13 = mVar12.f5405e;
        mVar12.f5407g = mVar13.f5407g;
        C0269e.d dVar = this.f5403c.f5251c;
        C0269e.d dVar2 = C0269e.d.RIGHT;
        int i3 = 0;
        if (dVar != dVar2 && dVar != C0269e.d.BOTTOM) {
            z2 = false;
        }
        float f3 = z2 ? mVar11.f5408h - mVar13.f5408h : mVar13.f5408h - mVar11.f5408h;
        if (dVar == C0269e.d.LEFT || dVar == dVar2) {
            fD = f3 - r2.f5250b.D();
            f2 = this.f5403c.f5250b.f5303Z;
        } else {
            fD = f3 - r2.f5250b.r();
            f2 = this.f5403c.f5250b.f5305a0;
        }
        int iD = this.f5403c.d();
        int iD2 = this.f5410j.f5403c.d();
        if (this.f5403c.i() == this.f5410j.f5403c.i()) {
            f2 = 0.5f;
            iD2 = 0;
        } else {
            i3 = iD;
        }
        float f4 = i3;
        float f5 = iD2;
        float f6 = (fD - f4) - f5;
        if (z2) {
            m mVar14 = this.f5410j;
            mVar14.f5408h = mVar14.f5405e.f5408h + f5 + (f6 * f2);
            this.f5408h = (this.f5405e.f5408h - f4) - (f6 * (1.0f - f2));
        } else {
            this.f5408h = this.f5405e.f5408h + f4 + (f6 * f2);
            m mVar15 = this.f5410j;
            mVar15.f5408h = (mVar15.f5405e.f5408h - f5) - (f6 * (1.0f - f2));
        }
        b();
        this.f5410j.b();
    }

    void g(m.e eVar) {
        m.i iVarG = this.f5403c.g();
        m mVar = this.f5407g;
        if (mVar == null) {
            eVar.f(iVarG, (int) (this.f5408h + 0.5f));
        } else {
            eVar.e(iVarG, eVar.r(mVar.f5403c), (int) (this.f5408h + 0.5f), 6);
        }
    }

    public void h(int i2, m mVar, int i3) {
        this.f5409i = i2;
        this.f5405e = mVar;
        this.f5406f = i3;
        mVar.a(this);
    }

    public void i(m mVar, int i2) {
        this.f5405e = mVar;
        this.f5406f = i2;
        mVar.a(this);
    }

    public void j(m mVar, int i2, n nVar) {
        this.f5405e = mVar;
        mVar.a(this);
        this.f5412l = nVar;
        this.f5413m = i2;
        nVar.a(this);
    }

    public float k() {
        return this.f5408h;
    }

    public void l(m mVar, float f2) {
        int i2 = this.f5418b;
        if (i2 == 0 || !(this.f5407g == mVar || this.f5408h == f2)) {
            this.f5407g = mVar;
            this.f5408h = f2;
            if (i2 == 1) {
                c();
            }
            b();
        }
    }

    String m(int i2) {
        return i2 == 1 ? "DIRECT" : i2 == 2 ? "CENTER" : i2 == 3 ? "MATCH" : i2 == 4 ? "CHAIN" : i2 == 5 ? "BARRIER" : "UNCONNECTED";
    }

    public void n(m mVar, float f2) {
        this.f5410j = mVar;
        this.f5411k = f2;
    }

    public void o(m mVar, int i2, n nVar) {
        this.f5410j = mVar;
        this.f5414n = nVar;
        this.f5415o = i2;
    }

    public void p(int i2) {
        this.f5409i = i2;
    }

    public void q() {
        C0269e c0269eI = this.f5403c.i();
        if (c0269eI == null) {
            return;
        }
        if (c0269eI.i() == this.f5403c) {
            this.f5409i = 4;
            c0269eI.f().f5409i = 4;
        }
        int iD = this.f5403c.d();
        C0269e.d dVar = this.f5403c.f5251c;
        if (dVar == C0269e.d.RIGHT || dVar == C0269e.d.BOTTOM) {
            iD = -iD;
        }
        i(c0269eI.f(), iD);
    }

    public String toString() {
        if (this.f5418b != 1) {
            return "{ " + this.f5403c + " UNRESOLVED} type: " + m(this.f5409i);
        }
        if (this.f5407g == this) {
            return "[" + this.f5403c + ", RESOLVED: " + this.f5408h + "]  type: " + m(this.f5409i);
        }
        return "[" + this.f5403c + ", RESOLVED: " + this.f5407g + ":" + this.f5408h + "] type: " + m(this.f5409i);
    }
}
