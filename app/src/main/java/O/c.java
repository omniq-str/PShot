package O;

import B0.i;
import android.os.Bundle;
import androidx.lifecycle.f;
import androidx.savedstate.Recreator;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final a f494d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final d f495a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.savedstate.a f496b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f497c;

    public static final class a {
        public /* synthetic */ a(B0.e eVar) {
            this();
        }

        public final c a(d dVar) {
            i.e(dVar, "owner");
            return new c(dVar, null);
        }

        private a() {
        }
    }

    public /* synthetic */ c(d dVar, B0.e eVar) {
        this(dVar);
    }

    public static final c a(d dVar) {
        return f494d.a(dVar);
    }

    public final androidx.savedstate.a b() {
        return this.f496b;
    }

    public final void c() {
        f fVarS0 = this.f495a.S0();
        if (fVarS0.b() != f.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        fVarS0.a(new Recreator(this.f495a));
        this.f496b.e(fVarS0);
        this.f497c = true;
    }

    public final void d(Bundle bundle) {
        if (!this.f497c) {
            c();
        }
        f fVarS0 = this.f495a.S0();
        if (!fVarS0.b().d(f.b.STARTED)) {
            this.f496b.f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + fVarS0.b()).toString());
    }

    public final void e(Bundle bundle) {
        i.e(bundle, "outBundle");
        this.f496b.g(bundle);
    }

    private c(d dVar) {
        this.f495a = dVar;
        this.f496b = new androidx.savedstate.a();
    }
}
