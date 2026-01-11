package c0;

import a0.C0103e;

/* loaded from: classes.dex */
public abstract class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final C0103e f4001a;

    j() {
        this.f4001a = null;
    }

    protected abstract void a();

    final C0103e b() {
        return this.f4001a;
    }

    public final void c(Exception exc) {
        C0103e c0103e = this.f4001a;
        if (c0103e != null) {
            c0103e.b(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e2) {
            c(e2);
        }
    }

    public j(C0103e c0103e) {
        this.f4001a = c0103e;
    }
}
