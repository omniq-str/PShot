package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    private boolean f1247a;

    /* renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f1248b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private A0.a f1249c;

    public o(boolean z2) {
        this.f1247a = z2;
    }

    public final void a(c cVar) {
        B0.i.e(cVar, "cancellable");
        this.f1248b.add(cVar);
    }

    public final A0.a b() {
        return this.f1249c;
    }

    public void c() {
    }

    public abstract void d();

    public void e(b bVar) {
        B0.i.e(bVar, "backEvent");
    }

    public void f(b bVar) {
        B0.i.e(bVar, "backEvent");
    }

    public final boolean g() {
        return this.f1247a;
    }

    public final void h() {
        Iterator it = this.f1248b.iterator();
        while (it.hasNext()) {
            ((c) it.next()).cancel();
        }
    }

    public final void i(c cVar) {
        B0.i.e(cVar, "cancellable");
        this.f1248b.remove(cVar);
    }

    public final void j(boolean z2) {
        this.f1247a = z2;
        A0.a aVar = this.f1249c;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void k(A0.a aVar) {
        this.f1249c = aVar;
    }
}
