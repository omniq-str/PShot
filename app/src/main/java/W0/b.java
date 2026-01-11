package W0;

import java.io.ByteArrayInputStream;

/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: l, reason: collision with root package name */
    public final int f982l;

    public b(int i2, int i3, int i4, byte[] bArr) {
        super(i2, i3, i4, bArr);
        this.f982l = J0.c.l("Gamma", new ByteArrayInputStream(bArr), "Not a Valid Png File: gAMA Corrupt", c());
    }
}
