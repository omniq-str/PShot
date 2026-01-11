package T0;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public class a extends d {
    public a(int i2, byte[] bArr) {
        this(i2, bArr.length, new ByteArrayInputStream(bArr));
    }

    public boolean i() {
        return new S0.b().f(g());
    }

    public S0.h j(I0.k kVar) {
        if (i()) {
            return new S0.b().i(g(), kVar);
        }
        return null;
    }

    public a(int i2, int i3, InputStream inputStream) {
        super(i2, i3, inputStream);
    }
}
