package c1;

/* loaded from: classes.dex */
public class c extends a {
    public c(int i2, String str) {
        super(i2, str, 1);
    }

    @Override // c1.a
    public Object e(a1.f fVar) {
        byte[] bArrA = fVar.a();
        return fVar.d() == 1 ? Byte.valueOf(bArrA[0]) : bArrA;
    }
}
