package c1;

import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public class b extends a {
    public b(int i2, String str) {
        super(i2, str, 1);
    }

    @Override // c1.a
    public Object e(a1.f fVar) {
        byte[] bArrA = fVar.a();
        int i2 = 1;
        for (int i3 = 0; i3 < bArrA.length - 1; i3++) {
            if (bArrA[i3] == 0) {
                i2++;
            }
        }
        String[] strArr = new String[i2];
        strArr[0] = "";
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < bArrA.length; i6++) {
            if (bArrA[i6] == 0) {
                strArr[i5] = new String(bArrA, i4, i6 - i4, StandardCharsets.UTF_8);
                i5++;
                i4 = i6 + 1;
            }
        }
        if (i4 < bArrA.length) {
            strArr[i5] = new String(bArrA, i4, bArrA.length - i4, StandardCharsets.UTF_8);
        }
        return i2 == 1 ? strArr[0] : strArr;
    }
}
