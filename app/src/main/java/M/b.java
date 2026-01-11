package m;

import m.e;
import m.i;

/* loaded from: classes.dex */
public class b implements e.a {

    /* renamed from: d, reason: collision with root package name */
    public final C0262a f5149d;

    /* renamed from: a, reason: collision with root package name */
    i f5146a = null;

    /* renamed from: b, reason: collision with root package name */
    float f5147b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    boolean f5148c = false;

    /* renamed from: e, reason: collision with root package name */
    boolean f5150e = false;

    public b(c cVar) {
        this.f5149d = new C0262a(this, cVar);
    }

    @Override // m.e.a
    public void a(i iVar) {
        int i2 = iVar.f5178d;
        float f2 = 1.0f;
        if (i2 != 1) {
            if (i2 == 2) {
                f2 = 1000.0f;
            } else if (i2 == 3) {
                f2 = 1000000.0f;
            } else if (i2 == 4) {
                f2 = 1.0E9f;
            } else if (i2 == 5) {
                f2 = 1.0E12f;
            }
        }
        this.f5149d.l(iVar, f2);
    }

    @Override // m.e.a
    public i b(e eVar, boolean[] zArr) {
        return this.f5149d.g(zArr, null);
    }

    @Override // m.e.a
    public void c(e.a aVar) {
        if (!(aVar instanceof b)) {
            return;
        }
        b bVar = (b) aVar;
        this.f5146a = null;
        this.f5149d.c();
        int i2 = 0;
        while (true) {
            C0262a c0262a = bVar.f5149d;
            if (i2 >= c0262a.f5135a) {
                return;
            }
            this.f5149d.a(c0262a.h(i2), bVar.f5149d.i(i2), true);
            i2++;
        }
    }

    @Override // m.e.a
    public void clear() {
        this.f5149d.c();
        this.f5146a = null;
        this.f5147b = 0.0f;
    }

    public b d(e eVar, int i2) {
        this.f5149d.l(eVar.p(i2, "ep"), 1.0f);
        this.f5149d.l(eVar.p(i2, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i2) {
        this.f5149d.l(iVar, i2);
        return this;
    }

    boolean f(e eVar) {
        boolean z2;
        i iVarB = this.f5149d.b(eVar);
        if (iVarB == null) {
            z2 = true;
        } else {
            v(iVarB);
            z2 = false;
        }
        if (this.f5149d.f5135a == 0) {
            this.f5150e = true;
        }
        return z2;
    }

    b g(i iVar, i iVar2, int i2, float f2, i iVar3, i iVar4, int i3) {
        if (iVar2 == iVar3) {
            this.f5149d.l(iVar, 1.0f);
            this.f5149d.l(iVar4, 1.0f);
            this.f5149d.l(iVar2, -2.0f);
            return this;
        }
        if (f2 == 0.5f) {
            this.f5149d.l(iVar, 1.0f);
            this.f5149d.l(iVar2, -1.0f);
            this.f5149d.l(iVar3, -1.0f);
            this.f5149d.l(iVar4, 1.0f);
            if (i2 > 0 || i3 > 0) {
                this.f5147b = (-i2) + i3;
            }
        } else if (f2 <= 0.0f) {
            this.f5149d.l(iVar, -1.0f);
            this.f5149d.l(iVar2, 1.0f);
            this.f5147b = i2;
        } else if (f2 >= 1.0f) {
            this.f5149d.l(iVar3, -1.0f);
            this.f5149d.l(iVar4, 1.0f);
            this.f5147b = i3;
        } else {
            float f3 = 1.0f - f2;
            this.f5149d.l(iVar, f3 * 1.0f);
            this.f5149d.l(iVar2, f3 * (-1.0f));
            this.f5149d.l(iVar3, (-1.0f) * f2);
            this.f5149d.l(iVar4, 1.0f * f2);
            if (i2 > 0 || i3 > 0) {
                this.f5147b = ((-i2) * f3) + (i3 * f2);
            }
        }
        return this;
    }

    @Override // m.e.a
    public i getKey() {
        return this.f5146a;
    }

    b h(i iVar, int i2) {
        this.f5146a = iVar;
        float f2 = i2;
        iVar.f5179e = f2;
        this.f5147b = f2;
        this.f5150e = true;
        return this;
    }

    b i(i iVar, i iVar2, i iVar3, float f2) {
        this.f5149d.l(iVar, -1.0f);
        this.f5149d.l(iVar2, 1.0f - f2);
        this.f5149d.l(iVar3, f2);
        return this;
    }

    public b j(i iVar, i iVar2, i iVar3, i iVar4, float f2) {
        this.f5149d.l(iVar, -1.0f);
        this.f5149d.l(iVar2, 1.0f);
        this.f5149d.l(iVar3, f2);
        this.f5149d.l(iVar4, -f2);
        return this;
    }

    public b k(float f2, float f3, float f4, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f5147b = 0.0f;
        if (f3 == 0.0f || f2 == f4) {
            this.f5149d.l(iVar, 1.0f);
            this.f5149d.l(iVar2, -1.0f);
            this.f5149d.l(iVar4, 1.0f);
            this.f5149d.l(iVar3, -1.0f);
        } else if (f2 == 0.0f) {
            this.f5149d.l(iVar, 1.0f);
            this.f5149d.l(iVar2, -1.0f);
        } else if (f4 == 0.0f) {
            this.f5149d.l(iVar3, 1.0f);
            this.f5149d.l(iVar4, -1.0f);
        } else {
            float f5 = (f2 / f3) / (f4 / f3);
            this.f5149d.l(iVar, 1.0f);
            this.f5149d.l(iVar2, -1.0f);
            this.f5149d.l(iVar4, f5);
            this.f5149d.l(iVar3, -f5);
        }
        return this;
    }

    public b l(i iVar, int i2) {
        if (i2 < 0) {
            this.f5147b = i2 * (-1);
            this.f5149d.l(iVar, 1.0f);
        } else {
            this.f5147b = i2;
            this.f5149d.l(iVar, -1.0f);
        }
        return this;
    }

    public b m(i iVar, i iVar2, int i2) {
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z2 = true;
            }
            this.f5147b = i2;
        }
        if (z2) {
            this.f5149d.l(iVar, 1.0f);
            this.f5149d.l(iVar2, -1.0f);
        } else {
            this.f5149d.l(iVar, -1.0f);
            this.f5149d.l(iVar2, 1.0f);
        }
        return this;
    }

    public b n(i iVar, i iVar2, i iVar3, int i2) {
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z2 = true;
            }
            this.f5147b = i2;
        }
        if (z2) {
            this.f5149d.l(iVar, 1.0f);
            this.f5149d.l(iVar2, -1.0f);
            this.f5149d.l(iVar3, -1.0f);
        } else {
            this.f5149d.l(iVar, -1.0f);
            this.f5149d.l(iVar2, 1.0f);
            this.f5149d.l(iVar3, 1.0f);
        }
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i2) {
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z2 = true;
            }
            this.f5147b = i2;
        }
        if (z2) {
            this.f5149d.l(iVar, 1.0f);
            this.f5149d.l(iVar2, -1.0f);
            this.f5149d.l(iVar3, 1.0f);
        } else {
            this.f5149d.l(iVar, -1.0f);
            this.f5149d.l(iVar2, 1.0f);
            this.f5149d.l(iVar3, -1.0f);
        }
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, i iVar4, float f2) {
        this.f5149d.l(iVar3, 0.5f);
        this.f5149d.l(iVar4, 0.5f);
        this.f5149d.l(iVar, -0.5f);
        this.f5149d.l(iVar2, -0.5f);
        this.f5147b = -f2;
        return this;
    }

    void q() {
        float f2 = this.f5147b;
        if (f2 < 0.0f) {
            this.f5147b = f2 * (-1.0f);
            this.f5149d.j();
        }
    }

    boolean r() {
        i iVar = this.f5146a;
        return iVar != null && (iVar.f5181g == i.a.UNRESTRICTED || this.f5147b >= 0.0f);
    }

    boolean s(i iVar) {
        return this.f5149d.d(iVar);
    }

    public boolean t() {
        return this.f5146a == null && this.f5147b == 0.0f && this.f5149d.f5135a == 0;
    }

    public String toString() {
        return x();
    }

    i u(i iVar) {
        return this.f5149d.g(null, iVar);
    }

    void v(i iVar) {
        i iVar2 = this.f5146a;
        if (iVar2 != null) {
            this.f5149d.l(iVar2, -1.0f);
            this.f5146a = null;
        }
        float fM = this.f5149d.m(iVar, true) * (-1.0f);
        this.f5146a = iVar;
        if (fM == 1.0f) {
            return;
        }
        this.f5147b /= fM;
        this.f5149d.e(fM);
    }

    public void w() {
        this.f5146a = null;
        this.f5149d.c();
        this.f5147b = 0.0f;
        this.f5150e = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    java.lang.String x() {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m.b.x():java.lang.String");
    }
}
