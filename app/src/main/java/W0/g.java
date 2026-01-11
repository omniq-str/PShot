package W0;

import java.io.ByteArrayInputStream;

/* loaded from: classes.dex */
public class g extends a {

    /* renamed from: l, reason: collision with root package name */
    public final int f999l;

    /* renamed from: m, reason: collision with root package name */
    public final int f1000m;

    /* renamed from: n, reason: collision with root package name */
    public final int f1001n;

    public g(int i2, int i3, int i4, byte[] bArr) {
        super(i2, i3, i4, bArr);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        this.f999l = J0.c.l("PixelsPerUnitXAxis", byteArrayInputStream, "Not a Valid Png File: pHYs Corrupt", c());
        this.f1000m = J0.c.l("PixelsPerUnitYAxis", byteArrayInputStream, "Not a Valid Png File: pHYs Corrupt", c());
        this.f1001n = J0.c.o("Unit specifier", byteArrayInputStream, "Not a Valid Png File: pHYs Corrupt");
    }
}
