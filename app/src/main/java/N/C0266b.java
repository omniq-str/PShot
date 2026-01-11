package n;

import java.util.ArrayList;
import n.C0270f;

/* renamed from: n.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0266b extends j {

    /* renamed from: x0, reason: collision with root package name */
    private int f5229x0 = 0;

    /* renamed from: y0, reason: collision with root package name */
    private ArrayList f5230y0 = new ArrayList(4);

    /* renamed from: z0, reason: collision with root package name */
    private boolean f5231z0 = true;

    public void K0(boolean z2) {
        this.f5231z0 = z2;
    }

    public void L0(int i2) {
        this.f5229x0 = i2;
    }

    @Override // n.C0270f
    public void S() {
        super.S();
        this.f5230y0.clear();
    }

    @Override // n.C0270f
    public void U() {
        m mVarF;
        float f2;
        m mVar;
        int i2 = this.f5229x0;
        float f3 = Float.MAX_VALUE;
        if (i2 != 0) {
            if (i2 == 1) {
                mVarF = this.f5346w.f();
            } else if (i2 == 2) {
                mVarF = this.f5345v.f();
            } else if (i2 != 3) {
                return;
            } else {
                mVarF = this.f5347x.f();
            }
            f3 = 0.0f;
        } else {
            mVarF = this.f5344u.f();
        }
        int size = this.f5230y0.size();
        m mVar2 = null;
        for (int i3 = 0; i3 < size; i3++) {
            m mVar3 = (m) this.f5230y0.get(i3);
            if (mVar3.f5418b != 1) {
                return;
            }
            int i4 = this.f5229x0;
            if (i4 == 0 || i4 == 2) {
                f2 = mVar3.f5408h;
                if (f2 < f3) {
                    mVar = mVar3.f5407g;
                    mVar2 = mVar;
                    f3 = f2;
                }
            } else {
                f2 = mVar3.f5408h;
                if (f2 > f3) {
                    mVar = mVar3.f5407g;
                    mVar2 = mVar;
                    f3 = f2;
                }
            }
        }
        m.e.x();
        mVarF.f5407g = mVar2;
        mVarF.f5408h = f3;
        mVarF.b();
        int i5 = this.f5229x0;
        if (i5 == 0) {
            this.f5346w.f().l(mVar2, f3);
            return;
        }
        if (i5 == 1) {
            this.f5344u.f().l(mVar2, f3);
        } else if (i5 == 2) {
            this.f5347x.f().l(mVar2, f3);
        } else {
            if (i5 != 3) {
                return;
            }
            this.f5345v.f().l(mVar2, f3);
        }
    }

    @Override // n.C0270f
    public void b(m.e eVar) {
        C0269e[] c0269eArr;
        boolean z2;
        int i2;
        int i3;
        C0269e[] c0269eArr2 = this.f5280C;
        c0269eArr2[0] = this.f5344u;
        c0269eArr2[2] = this.f5345v;
        c0269eArr2[1] = this.f5346w;
        c0269eArr2[3] = this.f5347x;
        int i4 = 0;
        while (true) {
            c0269eArr = this.f5280C;
            if (i4 >= c0269eArr.length) {
                break;
            }
            C0269e c0269e = c0269eArr[i4];
            c0269e.f5258j = eVar.r(c0269e);
            i4++;
        }
        int i5 = this.f5229x0;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        C0269e c0269e2 = c0269eArr[i5];
        for (int i6 = 0; i6 < this.f5401w0; i6++) {
            C0270f c0270f = this.f5400v0[i6];
            if ((this.f5231z0 || c0270f.c()) && ((((i2 = this.f5229x0) == 0 || i2 == 1) && c0270f.s() == C0270f.b.MATCH_CONSTRAINT) || (((i3 = this.f5229x0) == 2 || i3 == 3) && c0270f.B() == C0270f.b.MATCH_CONSTRAINT))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        int i7 = this.f5229x0;
        if (i7 == 0 || i7 == 1 ? u().s() == C0270f.b.WRAP_CONTENT : u().B() == C0270f.b.WRAP_CONTENT) {
            z2 = false;
        }
        for (int i8 = 0; i8 < this.f5401w0; i8++) {
            C0270f c0270f2 = this.f5400v0[i8];
            if (this.f5231z0 || c0270f2.c()) {
                m.i iVarR = eVar.r(c0270f2.f5280C[this.f5229x0]);
                C0269e[] c0269eArr3 = c0270f2.f5280C;
                int i9 = this.f5229x0;
                c0269eArr3[i9].f5258j = iVarR;
                if (i9 == 0 || i9 == 2) {
                    eVar.j(c0269e2.f5258j, iVarR, z2);
                } else {
                    eVar.h(c0269e2.f5258j, iVarR, z2);
                }
            }
        }
        int i10 = this.f5229x0;
        if (i10 == 0) {
            eVar.e(this.f5346w.f5258j, this.f5344u.f5258j, 0, 6);
            if (z2) {
                return;
            }
            eVar.e(this.f5344u.f5258j, this.f5283F.f5346w.f5258j, 0, 5);
            return;
        }
        if (i10 == 1) {
            eVar.e(this.f5344u.f5258j, this.f5346w.f5258j, 0, 6);
            if (z2) {
                return;
            }
            eVar.e(this.f5344u.f5258j, this.f5283F.f5344u.f5258j, 0, 5);
            return;
        }
        if (i10 == 2) {
            eVar.e(this.f5347x.f5258j, this.f5345v.f5258j, 0, 6);
            if (z2) {
                return;
            }
            eVar.e(this.f5345v.f5258j, this.f5283F.f5347x.f5258j, 0, 5);
            return;
        }
        if (i10 == 3) {
            eVar.e(this.f5345v.f5258j, this.f5347x.f5258j, 0, 6);
            if (z2) {
                return;
            }
            eVar.e(this.f5345v.f5258j, this.f5283F.f5345v.f5258j, 0, 5);
        }
    }

    @Override // n.C0270f
    public boolean c() {
        return true;
    }

    @Override // n.C0270f
    public void d(int i2) {
        m mVarF;
        C0270f c0270f = this.f5283F;
        if (c0270f != null && ((g) c0270f).X0(2)) {
            int i3 = this.f5229x0;
            if (i3 == 0) {
                mVarF = this.f5344u.f();
            } else if (i3 == 1) {
                mVarF = this.f5346w.f();
            } else if (i3 == 2) {
                mVarF = this.f5345v.f();
            } else if (i3 != 3) {
                return;
            } else {
                mVarF = this.f5347x.f();
            }
            mVarF.p(5);
            int i4 = this.f5229x0;
            if (i4 == 0 || i4 == 1) {
                this.f5345v.f().l(null, 0.0f);
                this.f5347x.f().l(null, 0.0f);
            } else {
                this.f5344u.f().l(null, 0.0f);
                this.f5346w.f().l(null, 0.0f);
            }
            this.f5230y0.clear();
            for (int i5 = 0; i5 < this.f5401w0; i5++) {
                C0270f c0270f2 = this.f5400v0[i5];
                if (this.f5231z0 || c0270f2.c()) {
                    int i6 = this.f5229x0;
                    m mVarF2 = i6 != 0 ? i6 != 1 ? i6 != 2 ? i6 != 3 ? null : c0270f2.f5347x.f() : c0270f2.f5345v.f() : c0270f2.f5346w.f() : c0270f2.f5344u.f();
                    if (mVarF2 != null) {
                        this.f5230y0.add(mVarF2);
                        mVarF2.a(mVarF);
                    }
                }
            }
        }
    }
}
