package T0;

import java.io.InputStream;

/* loaded from: classes.dex */
public abstract class g extends i {

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f903e;

    public g(int i2, int i3, InputStream inputStream) {
        super(i2, i3);
        this.f903e = J0.c.q("Segment Data", inputStream, i3, "Invalid Segment: insufficient data");
    }

    public byte[] g() {
        return (byte[]) this.f903e.clone();
    }

    public String h(String str) {
        return new String(this.f903e, str);
    }

    public g(int i2, byte[] bArr) {
        super(i2, bArr.length);
        this.f903e = (byte[]) bArr.clone();
    }
}
