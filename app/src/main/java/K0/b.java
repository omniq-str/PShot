package K0;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f437b;

    public b(String str, byte[] bArr) {
        super(str);
        this.f437b = bArr;
    }

    @Override // K0.a
    public byte[] a(long j2, int i2) throws IOException {
        int i3;
        int i4 = (int) j2;
        if (i4 >= 0 && i2 >= 0 && (i3 = i4 + i2) >= 0) {
            byte[] bArr = this.f437b;
            if (i3 <= bArr.length) {
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, i4, bArr2, 0, i2);
                return bArr2;
            }
        }
        throw new IOException("Could not read block (block start: " + i4 + ", block length: " + i2 + ", data length: " + this.f437b.length + ").");
    }

    @Override // K0.a
    public InputStream c() {
        return new ByteArrayInputStream(this.f437b);
    }

    @Override // K0.a
    public long d() {
        return this.f437b.length;
    }

    public b(byte[] bArr) {
        this(null, bArr);
    }
}
