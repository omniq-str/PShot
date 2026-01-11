package W0;

import java.io.ByteArrayInputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public class h extends a {

    /* renamed from: l, reason: collision with root package name */
    private final int[] f1002l;

    public h(int i2, int i3, int i4, byte[] bArr) throws IOException, I0.e {
        super(i2, i3, i4, bArr);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        if (i2 % 3 != 0) {
            throw new I0.e("PLTE: wrong length: " + i2);
        }
        int i5 = i2 / 3;
        this.f1002l = new int[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            this.f1002l[i6] = ((J0.c.o("red[" + i6 + "]", byteArrayInputStream, "Not a Valid Png File: PLTE Corrupt") & 255) << 16) | (-16777216) | ((J0.c.o("green[" + i6 + "]", byteArrayInputStream, "Not a Valid Png File: PLTE Corrupt") & 255) << 8) | (J0.c.o("blue[" + i6 + "]", byteArrayInputStream, "Not a Valid Png File: PLTE Corrupt") & 255);
        }
    }
}
