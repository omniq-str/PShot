package i;

import java.util.concurrent.Executor;

/* renamed from: i.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0246c extends AbstractC0248e {

    /* renamed from: c, reason: collision with root package name */
    private static volatile C0246c f5045c;

    /* renamed from: d, reason: collision with root package name */
    private static final Executor f5046d = new Executor() { // from class: i.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C0246c.g(runnable);
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private static final Executor f5047e = new Executor() { // from class: i.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C0246c.h(runnable);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private AbstractC0248e f5048a;

    /* renamed from: b, reason: collision with root package name */
    private final AbstractC0248e f5049b;

    private C0246c() {
        C0247d c0247d = new C0247d();
        this.f5049b = c0247d;
        this.f5048a = c0247d;
    }

    public static C0246c f() {
        if (f5045c != null) {
            return f5045c;
        }
        synchronized (C0246c.class) {
            try {
                if (f5045c == null) {
                    f5045c = new C0246c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f5045c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(Runnable runnable) {
        f().c(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(Runnable runnable) {
        f().a(runnable);
    }

    @Override // i.AbstractC0248e
    public void a(Runnable runnable) {
        this.f5048a.a(runnable);
    }

    @Override // i.AbstractC0248e
    public boolean b() {
        return this.f5048a.b();
    }

    @Override // i.AbstractC0248e
    public void c(Runnable runnable) {
        this.f5048a.c(runnable);
    }
}
