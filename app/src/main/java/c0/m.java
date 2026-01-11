package c0;

import a0.C0103e;

/* loaded from: classes.dex */
final class m extends j {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0103e f4005b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ j f4006c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ t f4007d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(t tVar, C0103e c0103e, C0103e c0103e2, j jVar) {
        super(c0103e);
        this.f4005b = c0103e2;
        this.f4006c = jVar;
        this.f4007d = tVar;
    }

    @Override // c0.j
    public final void a() {
        synchronized (this.f4007d.f4019f) {
            try {
                t.n(this.f4007d, this.f4005b);
                if (this.f4007d.f4024k.getAndIncrement() > 0) {
                    this.f4007d.f4015b.c("Already connected to the service.", new Object[0]);
                }
                t.p(this.f4007d, this.f4006c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
