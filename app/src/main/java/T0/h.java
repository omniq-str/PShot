package T0;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class h extends i {

    /* renamed from: e, reason: collision with root package name */
    public final int f904e;

    /* renamed from: f, reason: collision with root package name */
    public final int f905f;

    /* renamed from: g, reason: collision with root package name */
    public final int f906g;

    /* renamed from: h, reason: collision with root package name */
    public final int f907h;

    /* renamed from: i, reason: collision with root package name */
    public final int f908i;

    /* renamed from: j, reason: collision with root package name */
    public final int f909j;

    /* renamed from: k, reason: collision with root package name */
    public final int f910k;

    /* renamed from: l, reason: collision with root package name */
    public final int f911l;

    public h(int i2, byte[] bArr) {
        this(i2, bArr.length, new ByteArrayInputStream(bArr));
    }

    @Override // T0.i
    public String e() {
        return "JFIF (" + f() + ")";
    }

    public h(int i2, int i3, InputStream inputStream) throws IOException, I0.e {
        super(i2, i3);
        J0.a aVar = R0.a.f605a;
        byte[] bArrP = J0.c.p(inputStream, aVar.c());
        if (!aVar.a(bArrP) && !R0.a.f606b.a(bArrP)) {
            throw new I0.e("Not a Valid JPEG File: missing JFIF string");
        }
        this.f904e = J0.c.o("JFIF_major_version", inputStream, "Not a Valid JPEG File");
        this.f905f = J0.c.o("JFIF_minor_version", inputStream, "Not a Valid JPEG File");
        this.f906g = J0.c.o("density_units", inputStream, "Not a Valid JPEG File");
        this.f907h = J0.c.k("x_density", inputStream, "Not a Valid JPEG File", c());
        this.f908i = J0.c.k("y_density", inputStream, "Not a Valid JPEG File", c());
        byte bO = J0.c.o("x_thumbnail", inputStream, "Not a Valid JPEG File");
        this.f909j = bO;
        byte bO2 = J0.c.o("y_thumbnail", inputStream, "Not a Valid JPEG File");
        this.f910k = bO2;
        int i4 = bO * bO2;
        this.f911l = i4;
        if (i4 > 0) {
            J0.c.u(inputStream, i4, "Not a Valid JPEG File: missing thumbnail");
        }
    }
}
