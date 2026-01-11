package a0;

import java.util.concurrent.CancellationException;

/* renamed from: a0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0112n extends AbstractC0102d {

    /* renamed from: a, reason: collision with root package name */
    private final Object f1047a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final C0109k f1048b = new C0109k();

    /* renamed from: c, reason: collision with root package name */
    private boolean f1049c;

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f1050d;

    /* renamed from: e, reason: collision with root package name */
    private Object f1051e;

    /* renamed from: f, reason: collision with root package name */
    private Exception f1052f;

    C0112n() {
    }

    private final void k() {
        X.b.c(this.f1049c, "Task is not yet complete");
    }

    private final void l() {
        if (this.f1050d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void m() {
        if (this.f1049c) {
            throw C0099a.a(this);
        }
    }

    private final void n() {
        synchronized (this.f1047a) {
            try {
                if (this.f1049c) {
                    this.f1048b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a0.AbstractC0102d
    public final AbstractC0102d a(InterfaceC0100b interfaceC0100b) {
        this.f1048b.a(new C0107i(AbstractC0104f.f1036a, interfaceC0100b));
        n();
        return this;
    }

    @Override // a0.AbstractC0102d
    public final Exception b() {
        Exception exc;
        synchronized (this.f1047a) {
            exc = this.f1052f;
        }
        return exc;
    }

    @Override // a0.AbstractC0102d
    public final Object c() {
        Object obj;
        synchronized (this.f1047a) {
            try {
                k();
                l();
                Exception exc = this.f1052f;
                if (exc != null) {
                    throw new C0101c(exc);
                }
                obj = this.f1051e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // a0.AbstractC0102d
    public final boolean d() {
        return this.f1050d;
    }

    @Override // a0.AbstractC0102d
    public final boolean e() {
        boolean z2;
        synchronized (this.f1047a) {
            z2 = this.f1049c;
        }
        return z2;
    }

    @Override // a0.AbstractC0102d
    public final boolean f() {
        boolean z2;
        synchronized (this.f1047a) {
            try {
                z2 = false;
                if (this.f1049c && !this.f1050d && this.f1052f == null) {
                    z2 = true;
                }
            } finally {
            }
        }
        return z2;
    }

    public final void g(Exception exc) {
        X.b.b(exc, "Exception must not be null");
        synchronized (this.f1047a) {
            m();
            this.f1049c = true;
            this.f1052f = exc;
        }
        this.f1048b.b(this);
    }

    public final void h(Object obj) {
        synchronized (this.f1047a) {
            m();
            this.f1049c = true;
            this.f1051e = obj;
        }
        this.f1048b.b(this);
    }

    public final boolean i(Exception exc) {
        X.b.b(exc, "Exception must not be null");
        synchronized (this.f1047a) {
            try {
                if (this.f1049c) {
                    return false;
                }
                this.f1049c = true;
                this.f1052f = exc;
                this.f1048b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j(Object obj) {
        synchronized (this.f1047a) {
            try {
                if (this.f1049c) {
                    return false;
                }
                this.f1049c = true;
                this.f1051e = obj;
                this.f1048b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
