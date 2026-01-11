package c1;

/* loaded from: classes.dex */
public class d extends a {
    public d(int i2, String str) {
        super(i2, str, 8);
    }

    @Override // c1.a
    public Object e(a1.f fVar) {
        byte[] bArrA = fVar.a();
        return fVar.d() == 1 ? Double.valueOf(J0.d.b(bArrA, fVar.b())) : J0.d.d(bArrA, fVar.b());
    }
}
