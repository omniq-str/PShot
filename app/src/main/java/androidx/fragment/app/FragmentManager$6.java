package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.f;

/* loaded from: classes.dex */
class FragmentManager$6 implements androidx.lifecycle.i {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2847a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ androidx.lifecycle.f f2848b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ J f2849c;

    @Override // androidx.lifecycle.i
    public void d(androidx.lifecycle.k kVar, f.a aVar) {
        if (aVar == f.a.ON_START && ((Bundle) this.f2849c.f2887m.get(this.f2847a)) != null) {
            throw null;
        }
        if (aVar == f.a.ON_DESTROY) {
            this.f2848b.c(this);
            this.f2849c.f2888n.remove(this.f2847a);
        }
    }
}
