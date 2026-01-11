package d1;

import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public class F extends AbstractC0194a {
    public F(String str, int i2, b1.q qVar) {
        super(str, i2, c1.a.f4028d, -1, qVar);
    }

    @Override // d1.AbstractC0194a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public String b(a1.f fVar) throws I0.e {
        if (fVar.g() != c1.a.f4028d) {
            throw new I0.e("Text field not encoded as bytes.");
        }
        byte[] bArrA = fVar.a();
        return new String(bArrA, 0, (bArrA.length >= 2 && bArrA[bArrA.length + (-1)] == 0 && bArrA[bArrA.length - 2] == 0) ? bArrA.length - 2 : bArrA.length, StandardCharsets.UTF_16LE);
    }
}
