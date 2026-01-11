package L0;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public class a extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    private final InputStream f463a;

    /* renamed from: b, reason: collision with root package name */
    private final ByteOrder f464b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f465c;

    /* renamed from: d, reason: collision with root package name */
    private long f466d;

    /* renamed from: e, reason: collision with root package name */
    private int f467e;

    /* renamed from: f, reason: collision with root package name */
    private int f468f;

    public a(InputStream inputStream, ByteOrder byteOrder) {
        this.f464b = byteOrder;
        this.f463a = inputStream;
    }

    public int a(int i2) throws IOException {
        int i3;
        while (true) {
            int i4 = this.f467e;
            if (i4 >= i2) {
                int i5 = (1 << i2) - 1;
                if (this.f464b == ByteOrder.BIG_ENDIAN) {
                    i3 = i5 & (this.f468f >> (i4 - i2));
                } else {
                    int i6 = this.f468f;
                    i3 = i5 & i6;
                    this.f468f = i6 >> i2;
                }
                int i7 = i4 - i2;
                this.f467e = i7;
                this.f468f = ((1 << i7) - 1) & this.f468f;
                return i3;
            }
            int i8 = this.f463a.read();
            if (i8 < 0) {
                return this.f465c ? 257 : -1;
            }
            int i9 = i8 & 255;
            if (this.f464b == ByteOrder.BIG_ENDIAN) {
                this.f468f = i9 | (this.f468f << 8);
            } else {
                this.f468f = (i9 << this.f467e) | this.f468f;
            }
            this.f466d++;
            this.f467e += 8;
        }
    }

    public void b() {
        this.f465c = true;
    }

    @Override // java.io.InputStream
    public int read() {
        return a(8);
    }
}
