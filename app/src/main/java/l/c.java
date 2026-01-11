package L;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.J;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import u0.AbstractC0651A;
import u0.G;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f441a = new c();

    /* renamed from: b, reason: collision with root package name */
    private static C0011c f442b = C0011c.f454d;

    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    public interface b {
    }

    /* renamed from: L.c$c, reason: collision with other inner class name */
    public static final class C0011c {

        /* renamed from: c, reason: collision with root package name */
        public static final a f453c = new a(null);

        /* renamed from: d, reason: collision with root package name */
        public static final C0011c f454d = new C0011c(G.b(), null, AbstractC0651A.d());

        /* renamed from: a, reason: collision with root package name */
        private final Set f455a;

        /* renamed from: b, reason: collision with root package name */
        private final Map f456b;

        /* renamed from: L.c$c$a */
        public static final class a {
            public /* synthetic */ a(B0.e eVar) {
                this();
            }

            private a() {
            }
        }

        public C0011c(Set set, b bVar, Map map) {
            B0.i.e(set, "flags");
            B0.i.e(map, "allowedViolations");
            this.f455a = set;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.f456b = linkedHashMap;
        }

        public final Set a() {
            return this.f455a;
        }

        public final b b() {
            return null;
        }

        public final Map c() {
            return this.f456b;
        }
    }

    private c() {
    }

    private final C0011c b(Fragment fragment) {
        while (fragment != null) {
            if (fragment.x0()) {
                J jE0 = fragment.e0();
                B0.i.d(jE0, "declaringFragment.parentFragmentManager");
                if (jE0.G0() != null) {
                    C0011c c0011cG0 = jE0.G0();
                    B0.i.b(c0011cG0);
                    return c0011cG0;
                }
            }
            fragment = fragment.d0();
        }
        return f442b;
    }

    private final void c(C0011c c0011c, final j jVar) {
        Fragment fragmentA = jVar.a();
        final String name = fragmentA.getClass().getName();
        if (c0011c.a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, jVar);
        }
        c0011c.b();
        if (c0011c.a().contains(a.PENALTY_DEATH)) {
            m(fragmentA, new Runnable() { // from class: L.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.d(name, jVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(String str, j jVar) {
        B0.i.e(jVar, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, jVar);
        throw jVar;
    }

    private final void e(j jVar) {
        if (J.N0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + jVar.a().getClass().getName(), jVar);
        }
    }

    public static final void f(Fragment fragment, String str) {
        B0.i.e(fragment, "fragment");
        B0.i.e(str, "previousFragmentId");
        L.a aVar = new L.a(fragment, str);
        c cVar = f441a;
        cVar.e(aVar);
        C0011c c0011cB = cVar.b(fragment);
        if (c0011cB.a().contains(a.DETECT_FRAGMENT_REUSE) && cVar.n(c0011cB, fragment.getClass(), aVar.getClass())) {
            cVar.c(c0011cB, aVar);
        }
    }

    public static final void g(Fragment fragment, ViewGroup viewGroup) {
        B0.i.e(fragment, "fragment");
        d dVar = new d(fragment, viewGroup);
        c cVar = f441a;
        cVar.e(dVar);
        C0011c c0011cB = cVar.b(fragment);
        if (c0011cB.a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && cVar.n(c0011cB, fragment.getClass(), dVar.getClass())) {
            cVar.c(c0011cB, dVar);
        }
    }

    public static final void h(Fragment fragment) {
        B0.i.e(fragment, "fragment");
        e eVar = new e(fragment);
        c cVar = f441a;
        cVar.e(eVar);
        C0011c c0011cB = cVar.b(fragment);
        if (c0011cB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && cVar.n(c0011cB, fragment.getClass(), eVar.getClass())) {
            cVar.c(c0011cB, eVar);
        }
    }

    public static final void i(Fragment fragment) {
        B0.i.e(fragment, "fragment");
        g gVar = new g(fragment);
        c cVar = f441a;
        cVar.e(gVar);
        C0011c c0011cB = cVar.b(fragment);
        if (c0011cB.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && cVar.n(c0011cB, fragment.getClass(), gVar.getClass())) {
            cVar.c(c0011cB, gVar);
        }
    }

    public static final void j(Fragment fragment, boolean z2) {
        B0.i.e(fragment, "fragment");
        h hVar = new h(fragment, z2);
        c cVar = f441a;
        cVar.e(hVar);
        C0011c c0011cB = cVar.b(fragment);
        if (c0011cB.a().contains(a.DETECT_SET_USER_VISIBLE_HINT) && cVar.n(c0011cB, fragment.getClass(), hVar.getClass())) {
            cVar.c(c0011cB, hVar);
        }
    }

    public static final void k(Fragment fragment, ViewGroup viewGroup) {
        B0.i.e(fragment, "fragment");
        B0.i.e(viewGroup, "container");
        k kVar = new k(fragment, viewGroup);
        c cVar = f441a;
        cVar.e(kVar);
        C0011c c0011cB = cVar.b(fragment);
        if (c0011cB.a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && cVar.n(c0011cB, fragment.getClass(), kVar.getClass())) {
            cVar.c(c0011cB, kVar);
        }
    }

    public static final void l(Fragment fragment, Fragment fragment2, int i2) {
        B0.i.e(fragment, "fragment");
        B0.i.e(fragment2, "expectedParentFragment");
        l lVar = new l(fragment, fragment2, i2);
        c cVar = f441a;
        cVar.e(lVar);
        C0011c c0011cB = cVar.b(fragment);
        if (c0011cB.a().contains(a.DETECT_WRONG_NESTED_HIERARCHY) && cVar.n(c0011cB, fragment.getClass(), lVar.getClass())) {
            cVar.c(c0011cB, lVar);
        }
    }

    private final void m(Fragment fragment, Runnable runnable) {
        if (!fragment.x0()) {
            runnable.run();
            return;
        }
        Handler handlerH = fragment.e0().A0().h();
        if (B0.i.a(handlerH.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerH.post(runnable);
        }
    }

    private final boolean n(C0011c c0011c, Class cls, Class cls2) {
        Set set = (Set) c0011c.c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (B0.i.a(cls2.getSuperclass(), j.class) || !u0.k.l(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
