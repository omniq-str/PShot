package androidx.lifecycle;

import androidx.lifecycle.f;
import v0.InterfaceC0665a;

/* loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl extends g implements i {

    /* renamed from: a, reason: collision with root package name */
    private final f f3210a;

    @Override // androidx.lifecycle.i
    public void d(k kVar, f.a aVar) {
        B0.i.e(kVar, "source");
        B0.i.e(aVar, "event");
        if (i().b().compareTo(f.b.DESTROYED) <= 0) {
            i().c(this);
            h();
            H0.c.b(null, null, 1, null);
        }
    }

    public InterfaceC0665a h() {
        return null;
    }

    public f i() {
        return this.f3210a;
    }
}
