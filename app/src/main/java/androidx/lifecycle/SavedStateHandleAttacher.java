package androidx.lifecycle;

import androidx.lifecycle.f;

/* loaded from: classes.dex */
public final class SavedStateHandleAttacher implements i {

    /* renamed from: a, reason: collision with root package name */
    private final v f3232a;

    public SavedStateHandleAttacher(v vVar) {
        B0.i.e(vVar, "provider");
        this.f3232a = vVar;
    }

    @Override // androidx.lifecycle.i
    public void d(k kVar, f.a aVar) {
        B0.i.e(kVar, "source");
        B0.i.e(aVar, "event");
        if (aVar == f.a.ON_CREATE) {
            kVar.S0().c(this);
            this.f3232a.c();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
        }
    }
}
