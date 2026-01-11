package W0;

import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.zip.InflaterInputStream;

/* loaded from: classes.dex */
public class f extends l {

    /* renamed from: l, reason: collision with root package name */
    public final String f995l;

    /* renamed from: m, reason: collision with root package name */
    public final String f996m;

    /* renamed from: n, reason: collision with root package name */
    public final String f997n;

    /* renamed from: o, reason: collision with root package name */
    public final String f998o;

    public f(int i2, int i3, int i4, byte[] bArr) throws I0.e {
        super(i2, i3, i4, bArr);
        int iD = J0.c.d(bArr);
        if (iD < 0) {
            throw new I0.e("PNG iTXt chunk keyword is not terminated.");
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        this.f995l = new String(bArr, 0, iD, charset);
        int i5 = iD + 2;
        byte b2 = bArr[iD + 1];
        if (b2 != 0 && b2 != 1) {
            throw new I0.e("PNG iTXt chunk has invalid compression flag: " + ((int) b2));
        }
        boolean z2 = b2 == 1;
        int i6 = iD + 3;
        byte b3 = bArr[i5];
        if (z2 && b3 != 0) {
            throw new I0.e("PNG iTXt chunk has unexpected compression method: " + ((int) b3));
        }
        int iE = J0.c.e(bArr, i6);
        if (iE < 0) {
            throw new I0.e("PNG iTXt chunk language tag is not terminated.");
        }
        this.f997n = new String(bArr, i6, iE - i6, charset);
        int i7 = iE + 1;
        int iE2 = J0.c.e(bArr, i7);
        if (iE2 < 0) {
            throw new I0.e("PNG iTXt chunk translated keyword is not terminated.");
        }
        Charset charset2 = StandardCharsets.UTF_8;
        this.f998o = new String(bArr, i7, iE2 - i7, charset2);
        int i8 = iE2 + 1;
        if (!z2) {
            this.f996m = new String(bArr, i8, bArr.length - i8, charset2);
            return;
        }
        int length = bArr.length - i8;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, i8, bArr2, 0, length);
        this.f996m = new String(J0.c.f(new InflaterInputStream(new ByteArrayInputStream(bArr2))), charset2);
    }

    @Override // W0.l
    public String e() {
        return this.f995l;
    }

    @Override // W0.l
    public String f() {
        return this.f996m;
    }
}
