package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.a;
import java.util.Iterator;
import java.util.Map;
import t0.AbstractC0641b;
import t0.InterfaceC0640a;

/* loaded from: classes.dex */
public final class v implements a.c {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.savedstate.a f3286a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3287b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f3288c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC0640a f3289d;

    static final class a extends B0.j implements A0.a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ B f3290b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(B b2) {
            super(0);
            this.f3290b = b2;
        }

        @Override // A0.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public final w a() {
            return u.b(this.f3290b);
        }
    }

    public v(androidx.savedstate.a aVar, B b2) {
        B0.i.e(aVar, "savedStateRegistry");
        B0.i.e(b2, "viewModelStoreOwner");
        this.f3286a = aVar;
        this.f3289d = AbstractC0641b.a(new a(b2));
    }

    private final w b() {
        return (w) this.f3289d.getValue();
    }

    @Override // androidx.savedstate.a.c
    public Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f3288c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        Iterator it = b().e().entrySet().iterator();
        if (!it.hasNext()) {
            this.f3287b = false;
            return bundle;
        }
        Map.Entry entry = (Map.Entry) it.next();
        android.support.v4.media.session.b.a(entry.getValue());
        throw null;
    }

    public final void c() {
        if (this.f3287b) {
            return;
        }
        Bundle bundleB = this.f3286a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f3288c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleB != null) {
            bundle.putAll(bundleB);
        }
        this.f3288c = bundle;
        this.f3287b = true;
        b();
    }
}
