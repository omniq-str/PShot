package c0;

/* loaded from: classes.dex */
final class n extends j {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ t f4008b;

    n(t tVar) {
        this.f4008b = tVar;
    }

    @Override // c0.j
    public final void a() {
        synchronized (this.f4008b.f4019f) {
            try {
                if (this.f4008b.f4024k.get() > 0 && this.f4008b.f4024k.decrementAndGet() > 0) {
                    this.f4008b.f4015b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                t tVar = this.f4008b;
                if (tVar.f4026m != null) {
                    tVar.f4015b.c("Unbind from service.", new Object[0]);
                    t tVar2 = this.f4008b;
                    tVar2.f4014a.unbindService(tVar2.f4025l);
                    this.f4008b.f4020g = false;
                    this.f4008b.f4026m = null;
                    this.f4008b.f4025l = null;
                }
                this.f4008b.w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
