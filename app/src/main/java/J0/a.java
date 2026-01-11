package J0;

import java.util.Arrays;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f409a;

    public a(byte[] bArr) {
        this.f409a = (byte[]) bArr.clone();
    }

    public boolean a(byte[] bArr) {
        return Arrays.equals(this.f409a, bArr);
    }

    public byte b(int i2) {
        return this.f409a[i2];
    }

    public int c() {
        return this.f409a.length;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof a)) {
            return a(((a) obj).f409a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f409a);
    }
}
