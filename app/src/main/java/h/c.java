package H;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    protected int f227a;

    /* renamed from: b, reason: collision with root package name */
    protected ByteBuffer f228b;

    /* renamed from: c, reason: collision with root package name */
    private int f229c;

    /* renamed from: d, reason: collision with root package name */
    private int f230d;

    /* renamed from: e, reason: collision with root package name */
    d f231e = d.a();

    protected int a(int i2) {
        return i2 + this.f228b.getInt(i2);
    }

    protected int b(int i2) {
        if (i2 < this.f230d) {
            return this.f228b.getShort(this.f229c + i2);
        }
        return 0;
    }

    protected void c(int i2, ByteBuffer byteBuffer) {
        this.f228b = byteBuffer;
        if (byteBuffer == null) {
            this.f227a = 0;
            this.f229c = 0;
            this.f230d = 0;
        } else {
            this.f227a = i2;
            int i3 = i2 - byteBuffer.getInt(i2);
            this.f229c = i3;
            this.f230d = this.f228b.getShort(i3);
        }
    }

    protected int d(int i2) {
        int i3 = i2 + this.f227a;
        return i3 + this.f228b.getInt(i3) + 4;
    }

    protected int e(int i2) {
        int i3 = i2 + this.f227a;
        return this.f228b.getInt(i3 + this.f228b.getInt(i3));
    }
}
