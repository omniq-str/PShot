package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.f;
import androidx.lifecycle.y;

/* loaded from: classes.dex */
class X implements androidx.lifecycle.e, O.d, androidx.lifecycle.B {

    /* renamed from: a, reason: collision with root package name */
    private final Fragment f3021a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.lifecycle.A f3022b;

    /* renamed from: c, reason: collision with root package name */
    private final Runnable f3023c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.lifecycle.l f3024d = null;

    /* renamed from: e, reason: collision with root package name */
    private O.c f3025e = null;

    X(Fragment fragment, androidx.lifecycle.A a2, Runnable runnable) {
        this.f3021a = fragment;
        this.f3022b = a2;
        this.f3023c = runnable;
    }

    @Override // O.d
    public androidx.savedstate.a C() {
        b();
        return this.f3025e.b();
    }

    @Override // androidx.lifecycle.B
    public androidx.lifecycle.A C0() {
        b();
        return this.f3022b;
    }

    @Override // androidx.lifecycle.k
    public androidx.lifecycle.f S0() {
        b();
        return this.f3024d;
    }

    void a(f.a aVar) {
        this.f3024d.h(aVar);
    }

    void b() {
        if (this.f3024d == null) {
            this.f3024d = new androidx.lifecycle.l(this);
            O.c cVarA = O.c.a(this);
            this.f3025e = cVarA;
            cVarA.c();
            this.f3023c.run();
        }
    }

    boolean c() {
        return this.f3024d != null;
    }

    void d(Bundle bundle) {
        this.f3025e.d(bundle);
    }

    void e(Bundle bundle) {
        this.f3025e.e(bundle);
    }

    void f(f.b bVar) {
        this.f3024d.m(bVar);
    }

    @Override // androidx.lifecycle.e
    public N.a p() {
        Application application;
        Context applicationContext = this.f3021a.P1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        N.d dVar = new N.d();
        if (application != null) {
            dVar.b(y.a.f3299e, application);
        }
        dVar.b(androidx.lifecycle.u.f3282a, this.f3021a);
        dVar.b(androidx.lifecycle.u.f3283b, this);
        if (this.f3021a.O() != null) {
            dVar.b(androidx.lifecycle.u.f3284c, this.f3021a.O());
        }
        return dVar;
    }
}
