package c1;

/* loaded from: classes.dex */
public class e extends a {
    public e(int i2, String str) {
        super(i2, str, 4);
    }

    @Override // c1.a
    public Object e(a1.f fVar) {
        byte[] bArrA = fVar.a();
        return fVar.d() == 1 ? Float.valueOf(J0.d.f(bArrA, fVar.b())) : J0.d.h(bArrA, fVar.b());
    }
}
