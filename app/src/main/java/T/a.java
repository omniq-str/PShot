package T;

import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
class a extends FilterInputStream {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f702a;

    /* renamed from: b, reason: collision with root package name */
    private final ByteBuffer f703b;

    /* renamed from: c, reason: collision with root package name */
    private int f704c;

    /* renamed from: d, reason: collision with root package name */
    private int f705d;

    protected a(InputStream inputStream) {
        super(inputStream);
        byte[] bArr = new byte[8];
        this.f702a = bArr;
        this.f703b = ByteBuffer.wrap(bArr);
        this.f704c = 0;
        this.f705d = 0;
    }

    public ByteOrder a() {
        return this.f703b.order();
    }

    public int b() {
        return this.f705d;
    }

    public int c() {
        return this.f704c;
    }

    public byte d() throws EOFException {
        g(this.f702a, 0, 1);
        this.f703b.rewind();
        return this.f703b.get();
    }

    public int e() throws EOFException {
        g(this.f702a, 0, 4);
        this.f703b.rewind();
        return this.f703b.getInt();
    }

    public void f(byte[] bArr) throws EOFException {
        g(bArr, 0, bArr.length);
    }

    public void g(byte[] bArr, int i2, int i3) throws EOFException {
        if (read(bArr, i2, i3) != i3) {
            throw new EOFException();
        }
    }

    public short h() throws EOFException {
        g(this.f702a, 0, 2);
        this.f703b.rewind();
        return this.f703b.getShort();
    }

    public String i(int i2, Charset charset) throws EOFException {
        byte[] bArr = new byte[i2];
        f(bArr);
        return new String(bArr, charset);
    }

    public int j() throws EOFException {
        g(this.f702a, 0, 1);
        this.f703b.rewind();
        return this.f703b.get() & 255;
    }

    public long k() {
        return e() & 4294967295L;
    }

    public int l() {
        return h() & 65535;
    }

    public void m(ByteOrder byteOrder) {
        this.f703b.order(byteOrder);
    }

    public void n(int i2) {
        this.f705d = i2;
    }

    public void o(long j2) throws EOFException {
        if (skip(j2) != j2) {
            throw new EOFException();
        }
    }

    public void p(long j2) throws EOFException {
        o(j2 - this.f704c);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int i2 = ((FilterInputStream) this).in.read(bArr);
        this.f704c += i2 >= 0 ? i2 : 0;
        return i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j2) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(j2);
        this.f704c = (int) (this.f704c + jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i2 = ((FilterInputStream) this).in.read();
        this.f704c += i2 >= 0 ? 1 : 0;
        return i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = ((FilterInputStream) this).in.read(bArr, i2, i3);
        this.f704c += i4 >= 0 ? i4 : 0;
        return i4;
    }
}
