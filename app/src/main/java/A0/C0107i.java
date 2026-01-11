package a0;

import java.util.concurrent.Executor;

/* renamed from: a0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0107i implements InterfaceC0108j {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f1040a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f1041b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC0100b f1042c;

    public C0107i(Executor executor, InterfaceC0100b interfaceC0100b) {
        this.f1040a = executor;
        this.f1042c = interfaceC0100b;
    }

    @Override // a0.InterfaceC0108j
    public final void a(AbstractC0102d abstractC0102d) {
        synchronized (this.f1041b) {
            try {
                if (this.f1042c == null) {
                    return;
                }
                this.f1040a.execute(new RunnableC0106h(this, abstractC0102d));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
