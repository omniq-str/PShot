package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
final class M extends androidx.lifecycle.x {

    /* renamed from: k, reason: collision with root package name */
    private static final y.b f2926k = new a();

    /* renamed from: g, reason: collision with root package name */
    private final boolean f2930g;

    /* renamed from: d, reason: collision with root package name */
    private final HashMap f2927d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f2928e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    private final HashMap f2929f = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    private boolean f2931h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f2932i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f2933j = false;

    class a implements y.b {
        a() {
        }

        @Override // androidx.lifecycle.y.b
        public androidx.lifecycle.x a(Class cls) {
            return new M(true);
        }
    }

    M(boolean z2) {
        this.f2930g = z2;
    }

    private void h(String str, boolean z2) {
        M m2 = (M) this.f2928e.get(str);
        if (m2 != null) {
            if (z2) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(m2.f2928e.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m2.g((String) it.next(), true);
                }
            }
            m2.d();
            this.f2928e.remove(str);
        }
        androidx.lifecycle.A a2 = (androidx.lifecycle.A) this.f2929f.get(str);
        if (a2 != null) {
            a2.a();
            this.f2929f.remove(str);
        }
    }

    static M k(androidx.lifecycle.A a2) {
        return (M) new androidx.lifecycle.y(a2, f2926k).a(M.class);
    }

    @Override // androidx.lifecycle.x
    protected void d() {
        if (J.N0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f2931h = true;
    }

    void e(Fragment fragment) {
        if (this.f2933j) {
            if (J.N0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f2927d.containsKey(fragment.f2798f)) {
                return;
            }
            this.f2927d.put(fragment.f2798f, fragment);
            if (J.N0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || M.class != obj.getClass()) {
            return false;
        }
        M m2 = (M) obj;
        return this.f2927d.equals(m2.f2927d) && this.f2928e.equals(m2.f2928e) && this.f2929f.equals(m2.f2929f);
    }

    void f(Fragment fragment, boolean z2) {
        if (J.N0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        h(fragment.f2798f, z2);
    }

    void g(String str, boolean z2) {
        if (J.N0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        h(str, z2);
    }

    public int hashCode() {
        return (((this.f2927d.hashCode() * 31) + this.f2928e.hashCode()) * 31) + this.f2929f.hashCode();
    }

    Fragment i(String str) {
        return (Fragment) this.f2927d.get(str);
    }

    M j(Fragment fragment) {
        M m2 = (M) this.f2928e.get(fragment.f2798f);
        if (m2 != null) {
            return m2;
        }
        M m3 = new M(this.f2930g);
        this.f2928e.put(fragment.f2798f, m3);
        return m3;
    }

    Collection l() {
        return new ArrayList(this.f2927d.values());
    }

    androidx.lifecycle.A m(Fragment fragment) {
        androidx.lifecycle.A a2 = (androidx.lifecycle.A) this.f2929f.get(fragment.f2798f);
        if (a2 != null) {
            return a2;
        }
        androidx.lifecycle.A a3 = new androidx.lifecycle.A();
        this.f2929f.put(fragment.f2798f, a3);
        return a3;
    }

    boolean n() {
        return this.f2931h;
    }

    void o(Fragment fragment) {
        if (this.f2933j) {
            if (J.N0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f2927d.remove(fragment.f2798f) == null || !J.N0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    void p(boolean z2) {
        this.f2933j = z2;
    }

    boolean q(Fragment fragment) {
        if (this.f2927d.containsKey(fragment.f2798f)) {
            return this.f2930g ? this.f2931h : !this.f2932i;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f2927d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f2928e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f2929f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
