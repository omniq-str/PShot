package S0;

import java.util.Objects;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final int f627a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f628b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f629c;

    public a(int i2, byte[] bArr, byte[] bArr2) {
        Objects.requireNonNull(bArr, "Block name bytes must not be null.");
        this.f629c = bArr2;
        this.f628b = bArr;
        this.f627a = i2;
    }

    public byte[] a() {
        return (byte[]) this.f629c.clone();
    }

    public boolean b() {
        return this.f627a == 1028;
    }
}
