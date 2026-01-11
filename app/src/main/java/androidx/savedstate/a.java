package androidx.savedstate;

import B0.e;
import B0.i;
import O.d;
import android.os.Bundle;
import androidx.lifecycle.f;
import androidx.lifecycle.k;
import androidx.savedstate.Recreator;
import j.C0251b;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: g, reason: collision with root package name */
    private static final b f3387g = new b(null);

    /* renamed from: b, reason: collision with root package name */
    private boolean f3389b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f3390c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3391d;

    /* renamed from: e, reason: collision with root package name */
    private Recreator.b f3392e;

    /* renamed from: a, reason: collision with root package name */
    private final C0251b f3388a = new C0251b();

    /* renamed from: f, reason: collision with root package name */
    private boolean f3393f = true;

    /* renamed from: androidx.savedstate.a$a, reason: collision with other inner class name */
    public interface InterfaceC0044a {
        void a(d dVar);
    }

    private static final class b {
        public /* synthetic */ b(e eVar) {
            this();
        }

        private b() {
        }
    }

    public interface c {
        Bundle a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(a aVar, k kVar, f.a aVar2) {
        i.e(aVar, "this$0");
        i.e(kVar, "<anonymous parameter 0>");
        i.e(aVar2, "event");
        if (aVar2 == f.a.ON_START) {
            aVar.f3393f = true;
        } else if (aVar2 == f.a.ON_STOP) {
            aVar.f3393f = false;
        }
    }

    public final Bundle b(String str) {
        i.e(str, "key");
        if (!this.f3391d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f3390c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f3390c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f3390c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f3390c = null;
        }
        return bundle2;
    }

    public final c c(String str) {
        i.e(str, "key");
        Iterator it = this.f3388a.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            i.d(entry, "components");
            String str2 = (String) entry.getKey();
            c cVar = (c) entry.getValue();
            if (i.a(str2, str)) {
                return cVar;
            }
        }
        return null;
    }

    public final void e(f fVar) {
        i.e(fVar, "lifecycle");
        if (this.f3389b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        fVar.a(new androidx.lifecycle.i() { // from class: O.b
            @Override // androidx.lifecycle.i
            public final void d(k kVar, f.a aVar) {
                androidx.savedstate.a.d(this.f493a, kVar, aVar);
            }
        });
        this.f3389b = true;
    }

    public final void f(Bundle bundle) {
        if (!this.f3389b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (this.f3391d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        this.f3390c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        this.f3391d = true;
    }

    public final void g(Bundle bundle) {
        i.e(bundle, "outBundle");
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f3390c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C0251b.d dVarD = this.f3388a.d();
        i.d(dVarD, "this.components.iteratorWithAdditions()");
        while (dVarD.hasNext()) {
            Map.Entry entry = (Map.Entry) dVarD.next();
            bundle2.putBundle((String) entry.getKey(), ((c) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void h(String str, c cVar) {
        i.e(str, "key");
        i.e(cVar, "provider");
        if (((c) this.f3388a.g(str, cVar)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void i(Class cls) throws NoSuchMethodException, SecurityException {
        i.e(cls, "clazz");
        if (!this.f3393f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        Recreator.b bVar = this.f3392e;
        if (bVar == null) {
            bVar = new Recreator.b(this);
        }
        this.f3392e = bVar;
        try {
            cls.getDeclaredConstructor(null);
            Recreator.b bVar2 = this.f3392e;
            if (bVar2 != null) {
                String name = cls.getName();
                i.d(name, "clazz.name");
                bVar2.b(name);
            }
        } catch (NoSuchMethodException e2) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
        }
    }
}
