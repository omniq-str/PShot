package T;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
class k extends FilterOutputStream {

    /* renamed from: a, reason: collision with root package name */
    private final ByteBuffer f892a;

    public k(OutputStream outputStream) {
        super(outputStream);
        this.f892a = ByteBuffer.allocate(4);
    }

    public k a(ByteOrder byteOrder) {
        this.f892a.order(byteOrder);
        return this;
    }

    public k b(int i2) throws IOException {
        this.f892a.rewind();
        this.f892a.putInt(i2);
        ((FilterOutputStream) this).out.write(this.f892a.array());
        return this;
    }

    public k c(l lVar) throws IOException {
        b((int) lVar.b());
        b((int) lVar.a());
        return this;
    }

    public k d(short s2) throws IOException {
        this.f892a.rewind();
        this.f892a.putShort(s2);
        ((FilterOutputStream) this).out.write(this.f892a.array(), 0, 2);
        return this;
    }
}
