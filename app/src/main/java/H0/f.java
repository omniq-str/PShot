package h0;

import e0.AbstractC0206f;
import e0.C0205e;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class f extends m0.c {

    /* renamed from: p, reason: collision with root package name */
    private static final Writer f4924p = new a();

    /* renamed from: q, reason: collision with root package name */
    private static final e0.k f4925q = new e0.k("closed");

    /* renamed from: m, reason: collision with root package name */
    private final List f4926m;

    /* renamed from: n, reason: collision with root package name */
    private String f4927n;

    /* renamed from: o, reason: collision with root package name */
    private AbstractC0206f f4928o;

    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i2, int i3) {
            throw new AssertionError();
        }
    }

    public f() {
        super(f4924p);
        this.f4926m = new ArrayList();
        this.f4928o = e0.h.f4776a;
    }

    private AbstractC0206f F() {
        return (AbstractC0206f) this.f4926m.get(r1.size() - 1);
    }

    private void G(AbstractC0206f abstractC0206f) {
        if (this.f4927n != null) {
            if (!abstractC0206f.e() || h()) {
                ((e0.i) F()).h(this.f4927n, abstractC0206f);
            }
            this.f4927n = null;
            return;
        }
        if (this.f4926m.isEmpty()) {
            this.f4928o = abstractC0206f;
            return;
        }
        AbstractC0206f abstractC0206fF = F();
        if (!(abstractC0206fF instanceof C0205e)) {
            throw new IllegalStateException();
        }
        ((C0205e) abstractC0206fF).h(abstractC0206f);
    }

    @Override // m0.c
    public m0.c A(Number number) {
        if (number == null) {
            return n();
        }
        if (!j()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        G(new e0.k(number));
        return this;
    }

    @Override // m0.c
    public m0.c B(String str) {
        if (str == null) {
            return n();
        }
        G(new e0.k(str));
        return this;
    }

    @Override // m0.c
    public m0.c C(boolean z2) {
        G(new e0.k(Boolean.valueOf(z2)));
        return this;
    }

    public AbstractC0206f E() {
        if (this.f4926m.isEmpty()) {
            return this.f4928o;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f4926m);
    }

    @Override // m0.c
    public m0.c c() {
        C0205e c0205e = new C0205e();
        G(c0205e);
        this.f4926m.add(c0205e);
        return this;
    }

    @Override // m0.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f4926m.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f4926m.add(f4925q);
    }

    @Override // m0.c
    public m0.c d() {
        e0.i iVar = new e0.i();
        G(iVar);
        this.f4926m.add(iVar);
        return this;
    }

    @Override // m0.c
    public m0.c f() {
        if (this.f4926m.isEmpty() || this.f4927n != null) {
            throw new IllegalStateException();
        }
        if (!(F() instanceof C0205e)) {
            throw new IllegalStateException();
        }
        this.f4926m.remove(r0.size() - 1);
        return this;
    }

    @Override // m0.c, java.io.Flushable
    public void flush() {
    }

    @Override // m0.c
    public m0.c g() {
        if (this.f4926m.isEmpty() || this.f4927n != null) {
            throw new IllegalStateException();
        }
        if (!(F() instanceof e0.i)) {
            throw new IllegalStateException();
        }
        this.f4926m.remove(r0.size() - 1);
        return this;
    }

    @Override // m0.c
    public m0.c l(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f4926m.isEmpty() || this.f4927n != null) {
            throw new IllegalStateException();
        }
        if (!(F() instanceof e0.i)) {
            throw new IllegalStateException();
        }
        this.f4927n = str;
        return this;
    }

    @Override // m0.c
    public m0.c n() {
        G(e0.h.f4776a);
        return this;
    }

    @Override // m0.c
    public m0.c x(double d2) {
        if (j() || !(Double.isNaN(d2) || Double.isInfinite(d2))) {
            G(new e0.k(Double.valueOf(d2)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d2);
    }

    @Override // m0.c
    public m0.c y(long j2) {
        G(new e0.k(Long.valueOf(j2)));
        return this;
    }

    @Override // m0.c
    public m0.c z(Boolean bool) {
        if (bool == null) {
            return n();
        }
        G(new e0.k(bool));
        return this;
    }
}
