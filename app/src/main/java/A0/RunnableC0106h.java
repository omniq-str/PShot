package a0;

/* renamed from: a0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC0106h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC0102d f1038a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0107i f1039b;

    RunnableC0106h(C0107i c0107i, AbstractC0102d abstractC0102d) {
        this.f1039b = c0107i;
        this.f1038a = abstractC0102d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f1039b.f1041b) {
            try {
                C0107i c0107i = this.f1039b;
                if (c0107i.f1042c != null) {
                    c0107i.f1042c.a(this.f1038a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
