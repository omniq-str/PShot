package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    private final J f2757a;

    /* renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f2758b;

    public C(J j2) {
        B0.i.e(j2, "fragmentManager");
        this.f2757a = j2;
        this.f2758b = new CopyOnWriteArrayList();
    }

    public final void a(Fragment fragment, Bundle bundle, boolean z2) {
        B0.i.e(fragment, "f");
        Fragment fragmentD0 = this.f2757a.D0();
        if (fragmentD0 != null) {
            J jE0 = fragmentD0.e0();
            B0.i.d(jE0, "parent.getParentFragmentManager()");
            jE0.C0().a(fragment, bundle, true);
        }
        Iterator it = this.f2758b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public final void b(Fragment fragment, boolean z2) {
        B0.i.e(fragment, "f");
        this.f2757a.A0().f();
        Fragment fragmentD0 = this.f2757a.D0();
        if (fragmentD0 != null) {
            J jE0 = fragmentD0.e0();
            B0.i.d(jE0, "parent.getParentFragmentManager()");
            jE0.C0().b(fragment, true);
        }
        Iterator it = this.f2758b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public final void c(Fragment fragment, Bundle bundle, boolean z2) {
        B0.i.e(fragment, "f");
        Fragment fragmentD0 = this.f2757a.D0();
        if (fragmentD0 != null) {
            J jE0 = fragmentD0.e0();
            B0.i.d(jE0, "parent.getParentFragmentManager()");
            jE0.C0().c(fragment, bundle, true);
        }
        Iterator it = this.f2758b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public final void d(Fragment fragment, boolean z2) {
        B0.i.e(fragment, "f");
        Fragment fragmentD0 = this.f2757a.D0();
        if (fragmentD0 != null) {
            J jE0 = fragmentD0.e0();
            B0.i.d(jE0, "parent.getParentFragmentManager()");
            jE0.C0().d(fragment, true);
        }
        Iterator it = this.f2758b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public final void e(Fragment fragment, boolean z2) {
        B0.i.e(fragment, "f");
        Fragment fragmentD0 = this.f2757a.D0();
        if (fragmentD0 != null) {
            J jE0 = fragmentD0.e0();
            B0.i.d(jE0, "parent.getParentFragmentManager()");
            jE0.C0().e(fragment, true);
        }
        Iterator it = this.f2758b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public final void f(Fragment fragment, boolean z2) {
        B0.i.e(fragment, "f");
        Fragment fragmentD0 = this.f2757a.D0();
        if (fragmentD0 != null) {
            J jE0 = fragmentD0.e0();
            B0.i.d(jE0, "parent.getParentFragmentManager()");
            jE0.C0().f(fragment, true);
        }
        Iterator it = this.f2758b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public final void g(Fragment fragment, boolean z2) {
        B0.i.e(fragment, "f");
        this.f2757a.A0().f();
        Fragment fragmentD0 = this.f2757a.D0();
        if (fragmentD0 != null) {
            J jE0 = fragmentD0.e0();
            B0.i.d(jE0, "parent.getParentFragmentManager()");
            jE0.C0().g(fragment, true);
        }
        Iterator it = this.f2758b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public final void h(Fragment fragment, Bundle bundle, boolean z2) {
        B0.i.e(fragment, "f");
        Fragment fragmentD0 = this.f2757a.D0();
        if (fragmentD0 != null) {
            J jE0 = fragmentD0.e0();
            B0.i.d(jE0, "parent.getParentFragmentManager()");
            jE0.C0().h(fragment, bundle, true);
        }
        Iterator it = this.f2758b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public final void i(Fragment fragment, boolean z2) {
        B0.i.e(fragment, "f");
        Fragment fragmentD0 = this.f2757a.D0();
        if (fragmentD0 != null) {
            J jE0 = fragmentD0.e0();
            B0.i.d(jE0, "parent.getParentFragmentManager()");
            jE0.C0().i(fragment, true);
        }
        Iterator it = this.f2758b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public final void j(Fragment fragment, Bundle bundle, boolean z2) {
        B0.i.e(fragment, "f");
        B0.i.e(bundle, "outState");
        Fragment fragmentD0 = this.f2757a.D0();
        if (fragmentD0 != null) {
            J jE0 = fragmentD0.e0();
            B0.i.d(jE0, "parent.getParentFragmentManager()");
            jE0.C0().j(fragment, bundle, true);
        }
        Iterator it = this.f2758b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public final void k(Fragment fragment, boolean z2) {
        B0.i.e(fragment, "f");
        Fragment fragmentD0 = this.f2757a.D0();
        if (fragmentD0 != null) {
            J jE0 = fragmentD0.e0();
            B0.i.d(jE0, "parent.getParentFragmentManager()");
            jE0.C0().k(fragment, true);
        }
        Iterator it = this.f2758b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public final void l(Fragment fragment, boolean z2) {
        B0.i.e(fragment, "f");
        Fragment fragmentD0 = this.f2757a.D0();
        if (fragmentD0 != null) {
            J jE0 = fragmentD0.e0();
            B0.i.d(jE0, "parent.getParentFragmentManager()");
            jE0.C0().l(fragment, true);
        }
        Iterator it = this.f2758b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public final void m(Fragment fragment, View view, Bundle bundle, boolean z2) {
        B0.i.e(fragment, "f");
        B0.i.e(view, "v");
        Fragment fragmentD0 = this.f2757a.D0();
        if (fragmentD0 != null) {
            J jE0 = fragmentD0.e0();
            B0.i.d(jE0, "parent.getParentFragmentManager()");
            jE0.C0().m(fragment, view, bundle, true);
        }
        Iterator it = this.f2758b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public final void n(Fragment fragment, boolean z2) {
        B0.i.e(fragment, "f");
        Fragment fragmentD0 = this.f2757a.D0();
        if (fragmentD0 != null) {
            J jE0 = fragmentD0.e0();
            B0.i.d(jE0, "parent.getParentFragmentManager()");
            jE0.C0().n(fragment, true);
        }
        Iterator it = this.f2758b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }
}
