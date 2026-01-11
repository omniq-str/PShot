package c1;

/* loaded from: classes.dex */
public class f extends a {
    public f(int i2, String str) {
        super(i2, str, 4);
    }

    @Override // c1.a
    public Object e(a1.f fVar) {
        byte[] bArrA = fVar.a();
        return fVar.d() == 1 ? Integer.valueOf(J0.d.j(bArrA, fVar.b())) : J0.d.l(bArrA, fVar.b());
    }
}
