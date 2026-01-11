package c1;

/* loaded from: classes.dex */
public class h extends a {
    public h(int i2, String str) {
        super(i2, str, 2);
    }

    @Override // c1.a
    public Object e(a1.f fVar) {
        byte[] bArrA = fVar.a();
        return fVar.d() == 1 ? Short.valueOf(J0.d.r(bArrA, fVar.b())) : J0.d.t(bArrA, fVar.b());
    }
}
