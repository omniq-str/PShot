package androidx.lifecycle;

import androidx.lifecycle.f;

/* loaded from: classes.dex */
public final class SavedStateHandleController implements i {

    /* renamed from: a, reason: collision with root package name */
    private boolean f3233a;

    @Override // androidx.lifecycle.i
    public void d(k kVar, f.a aVar) {
        B0.i.e(kVar, "source");
        B0.i.e(aVar, "event");
        if (aVar == f.a.ON_DESTROY) {
            this.f3233a = false;
            kVar.S0().c(this);
        }
    }

    public final void h(androidx.savedstate.a aVar, f fVar) {
        B0.i.e(aVar, "registry");
        B0.i.e(fVar, "lifecycle");
        if (this.f3233a) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f3233a = true;
        fVar.a(this);
        throw null;
    }

    public final boolean i() {
        return this.f3233a;
    }
}
