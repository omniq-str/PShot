package androidx.lifecycle;

import N.a;
import androidx.lifecycle.f;

/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final a.b f3282a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final a.b f3283b = new c();

    /* renamed from: c, reason: collision with root package name */
    public static final a.b f3284c = new a();

    public static final class a implements a.b {
        a() {
        }
    }

    public static final class b implements a.b {
        b() {
        }
    }

    public static final class c implements a.b {
        c() {
        }
    }

    static final class d extends B0.j implements A0.l {

        /* renamed from: b, reason: collision with root package name */
        public static final d f3285b = new d();

        d() {
            super(1);
        }

        @Override // A0.l
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public final w d(N.a aVar) {
            B0.i.e(aVar, "$this$initializer");
            return new w();
        }
    }

    public static final void a(O.d dVar) {
        B0.i.e(dVar, "<this>");
        f.b bVarB = dVar.S0().b();
        if (bVarB != f.b.INITIALIZED && bVarB != f.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (dVar.C().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            v vVar = new v(dVar.C(), (B) dVar);
            dVar.C().h("androidx.lifecycle.internal.SavedStateHandlesProvider", vVar);
            dVar.S0().a(new SavedStateHandleAttacher(vVar));
        }
    }

    public static final w b(B b2) {
        B0.i.e(b2, "<this>");
        N.c cVar = new N.c();
        cVar.a(B0.m.b(w.class), d.f3285b);
        return (w) new y(b2, cVar.b()).b("androidx.lifecycle.internal.SavedStateHandlesVM", w.class);
    }
}
