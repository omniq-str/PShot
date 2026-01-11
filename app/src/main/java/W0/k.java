package W0;

import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.zip.InflaterInputStream;

/* loaded from: classes.dex */
public class k extends l {

    /* renamed from: l, reason: collision with root package name */
    public final String f1009l;

    /* renamed from: m, reason: collision with root package name */
    public final String f1010m;

    public k(int i2, int i3, int i4, byte[] bArr) throws I0.e {
        super(i2, i3, i4, bArr);
        int iD = J0.c.d(bArr);
        if (iD < 0) {
            throw new I0.e("PNG zTXt chunk keyword is unterminated.");
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        this.f1009l = new String(bArr, 0, iD, charset);
        int i5 = iD + 1;
        int i6 = iD + 2;
        byte b2 = bArr[i5];
        if (b2 != 0) {
            throw new I0.e("PNG zTXt chunk has unexpected compression method: " + ((int) b2));
        }
        int length = bArr.length - i6;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, i6, bArr2, 0, length);
        this.f1010m = new String(J0.c.f(new InflaterInputStream(new ByteArrayInputStream(bArr2))), charset);
    }

    @Override // W0.l
    public String e() {
        return this.f1009l;
    }

    @Override // W0.l
    public String f() {
        return this.f1010m;
    }
}
