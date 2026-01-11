package c1;

/* loaded from: classes.dex */
public class g extends a {
    public g(int i2, String str) {
        super(i2, str, 8);
    }

    @Override // c1.a
    public Object e(a1.f fVar) {
        byte[] bArrA = fVar.a();
        boolean z2 = fVar.g() != a.f4037m;
        return fVar.d() == 1 ? J0.d.n(bArrA, fVar.b(), z2) : J0.d.p(bArrA, fVar.b(), z2);
    }
}
