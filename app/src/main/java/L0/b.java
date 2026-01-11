package L0;

import I0.e;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final byte[][] f469a;

    /* renamed from: b, reason: collision with root package name */
    private int f470b;

    /* renamed from: c, reason: collision with root package name */
    private final int f471c;

    /* renamed from: d, reason: collision with root package name */
    private int f472d;

    /* renamed from: e, reason: collision with root package name */
    private final ByteOrder f473e;

    /* renamed from: f, reason: collision with root package name */
    private final int f474f;

    /* renamed from: g, reason: collision with root package name */
    private final int f475g;

    /* renamed from: h, reason: collision with root package name */
    private int f476h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f477i;

    public interface a {
        void a(int i2, int i3);
    }

    public b(int i2, ByteOrder byteOrder) {
        this(i2, byteOrder, null);
    }

    private void a(byte[] bArr) {
        int i2 = this.f472d;
        if (i2 < (1 << this.f470b)) {
            this.f469a[i2] = bArr;
            this.f472d = i2 + 1;
        }
        c();
    }

    private byte[] b(byte[] bArr, byte b2) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        bArr2[length] = b2;
        return bArr2;
    }

    private void c() {
        int i2 = 1 << this.f470b;
        if (this.f477i) {
            i2--;
        }
        if (this.f472d == i2) {
            h();
        }
    }

    private void d() {
        int i2 = this.f471c;
        this.f472d = (1 << i2) + 2;
        this.f470b = i2;
        h();
    }

    private byte f(byte[] bArr) {
        return bArr[0];
    }

    private int g(L0.a aVar) {
        return aVar.a(this.f470b);
    }

    private void h() {
        int i2 = this.f470b;
        if (i2 != 12) {
            this.f470b = i2 + 1;
        }
    }

    private void i() throws e {
        int i2 = this.f471c;
        this.f470b = i2;
        int i3 = 1 << (i2 + 2);
        if (i3 > this.f469a.length) {
            throw new e(String.format("Invalid Lzw table length [%d]; entries count is [%d]", Integer.valueOf(this.f469a.length), Integer.valueOf(i3)));
        }
        for (int i4 = 0; i4 < i3; i4++) {
            this.f469a[i4] = new byte[]{(byte) i4};
        }
    }

    private boolean j(int i2) {
        return i2 < this.f472d;
    }

    private byte[] k(int i2) throws IOException {
        if (i2 < this.f472d && i2 >= 0) {
            return this.f469a[i2];
        }
        throw new IOException("Bad Code: " + i2 + " codes: " + this.f472d + " code_size: " + this.f470b + ", table: " + this.f469a.length);
    }

    private void l(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(bArr);
        this.f476h += bArr.length;
    }

    public byte[] e(InputStream inputStream, int i2) throws IOException {
        L0.a aVar = new L0.a(inputStream, this.f473e);
        if (this.f477i) {
            aVar.b();
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i2);
        d();
        int iG = -1;
        do {
            int iG2 = g(aVar);
            if (iG2 == this.f475g) {
                break;
            }
            if (iG2 == this.f474f) {
                d();
                if (this.f476h >= i2 || (iG = g(aVar)) == this.f475g) {
                    break;
                }
                l(byteArrayOutputStream, k(iG));
            } else {
                if (j(iG2)) {
                    l(byteArrayOutputStream, k(iG2));
                    a(b(k(iG), f(k(iG2))));
                } else {
                    byte[] bArrB = b(k(iG), f(k(iG)));
                    l(byteArrayOutputStream, bArrB);
                    a(bArrB);
                }
                iG = iG2;
            }
        } while (this.f476h < i2);
        return byteArrayOutputStream.toByteArray();
    }

    public b(int i2, ByteOrder byteOrder, a aVar) throws e {
        this.f472d = -1;
        this.f473e = byteOrder;
        this.f471c = i2;
        this.f469a = new byte[4096][];
        int i3 = 1 << i2;
        this.f474f = i3;
        int i4 = i3 + 1;
        this.f475g = i4;
        if (aVar != null) {
            aVar.a(i3, i4);
        }
        i();
    }
}
