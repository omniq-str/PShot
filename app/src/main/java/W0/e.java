package W0;

import java.io.ByteArrayInputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public class e extends a {

    /* renamed from: l, reason: collision with root package name */
    public final int f988l;

    /* renamed from: m, reason: collision with root package name */
    public final int f989m;

    /* renamed from: n, reason: collision with root package name */
    public final int f990n;

    /* renamed from: o, reason: collision with root package name */
    public final V0.c f991o;

    /* renamed from: p, reason: collision with root package name */
    public final int f992p;

    /* renamed from: q, reason: collision with root package name */
    public final int f993q;

    /* renamed from: r, reason: collision with root package name */
    public final V0.b f994r;

    public e(int i2, int i3, int i4, byte[] bArr) throws IOException, I0.e {
        super(i2, i3, i4, bArr);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        this.f988l = J0.c.l("Width", byteArrayInputStream, "Not a Valid Png File: IHDR Corrupt", c());
        this.f989m = J0.c.l("Height", byteArrayInputStream, "Not a Valid Png File: IHDR Corrupt", c());
        this.f990n = J0.c.o("BitDepth", byteArrayInputStream, "Not a Valid Png File: IHDR Corrupt");
        byte bO = J0.c.o("ColorType", byteArrayInputStream, "Not a Valid Png File: IHDR Corrupt");
        V0.c cVarA = V0.c.a(bO);
        this.f991o = cVarA;
        if (cVarA == null) {
            throw new I0.e("PNG: unknown color type: " + ((int) bO));
        }
        this.f992p = J0.c.o("CompressionMethod", byteArrayInputStream, "Not a Valid Png File: IHDR Corrupt");
        this.f993q = J0.c.o("FilterMethod", byteArrayInputStream, "Not a Valid Png File: IHDR Corrupt");
        byte bO2 = J0.c.o("InterlaceMethod", byteArrayInputStream, "Not a Valid Png File: IHDR Corrupt");
        if (bO2 >= 0 && bO2 < V0.b.values().length) {
            this.f994r = V0.b.values()[bO2];
            return;
        }
        throw new I0.e("PNG: unknown interlace method: " + ((int) bO2));
    }
}
