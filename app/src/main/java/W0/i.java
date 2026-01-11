package W0;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public class i extends a {

    /* renamed from: l, reason: collision with root package name */
    public final double f1003l;

    /* renamed from: m, reason: collision with root package name */
    public final double f1004m;

    /* renamed from: n, reason: collision with root package name */
    public final int f1005n;

    public i(int i2, int i3, int i4, byte[] bArr) throws I0.e {
        super(i2, i3, i4, bArr);
        byte b2 = bArr[0];
        this.f1005n = b2;
        if (b2 != 1 && b2 != 2) {
            throw new I0.e("PNG sCAL invalid unit specifier: " + ((int) b2));
        }
        int iD = J0.c.d(bArr);
        if (iD < 0) {
            throw new I0.e("PNG sCAL x and y axis value separator not found.");
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        this.f1003l = e(new String(bArr, 1, iD - 1, charset));
        int i5 = iD + 1;
        if (i5 >= i2) {
            throw new I0.e("PNG sCAL chunk missing the y axis value.");
        }
        this.f1004m = e(new String(bArr, i5, i2 - i5, charset));
    }

    private double e(String str) throws I0.e {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            throw new I0.e("PNG sCAL error reading axis value - " + str);
        }
    }
}
