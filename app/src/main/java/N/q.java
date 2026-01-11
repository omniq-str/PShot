package n;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class q extends C0270f {

    /* renamed from: v0, reason: collision with root package name */
    protected ArrayList f5429v0 = new ArrayList();

    @Override // n.C0270f
    public void F0() {
        super.F0();
        ArrayList arrayList = this.f5429v0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0270f c0270f = (C0270f) this.f5429v0.get(i2);
            c0270f.n0(p(), q());
            if (!(c0270f instanceof g)) {
                c0270f.F0();
            }
        }
    }

    public void I0(C0270f c0270f) {
        this.f5429v0.add(c0270f);
        if (c0270f.u() != null) {
            ((q) c0270f.u()).L0(c0270f);
        }
        c0270f.p0(this);
    }

    public g J0() {
        C0270f c0270fU = u();
        g gVar = this instanceof g ? (g) this : null;
        while (c0270fU != null) {
            C0270f c0270fU2 = c0270fU.u();
            if (c0270fU instanceof g) {
                gVar = (g) c0270fU;
            }
            c0270fU = c0270fU2;
        }
        return gVar;
    }

    public abstract void K0();

    public void L0(C0270f c0270f) {
        this.f5429v0.remove(c0270f);
        c0270f.p0(null);
    }

    public void M0() {
        this.f5429v0.clear();
    }

    @Override // n.C0270f
    public void Q() {
        this.f5429v0.clear();
        super.Q();
    }

    @Override // n.C0270f
    public void T(m.c cVar) {
        super.T(cVar);
        int size = this.f5429v0.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0270f) this.f5429v0.get(i2)).T(cVar);
        }
    }

    @Override // n.C0270f
    public void n0(int i2, int i3) {
        super.n0(i2, i3);
        int size = this.f5429v0.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((C0270f) this.f5429v0.get(i4)).n0(z(), A());
        }
    }
}
