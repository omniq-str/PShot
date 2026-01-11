package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class S {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f2964a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f2965b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap f2966c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private M f2967d;

    S() {
    }

    void A(M m2) {
        this.f2967d = m2;
    }

    Bundle B(String str, Bundle bundle) {
        return bundle != null ? (Bundle) this.f2966c.put(str, bundle) : (Bundle) this.f2966c.remove(str);
    }

    void a(Fragment fragment) {
        if (this.f2964a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f2964a) {
            this.f2964a.add(fragment);
        }
        fragment.f2804l = true;
    }

    void b() {
        this.f2965b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.f2965b.get(str) != null;
    }

    void d(int i2) {
        for (P p2 : this.f2965b.values()) {
            if (p2 != null) {
                p2.t(i2);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f2965b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (P p2 : this.f2965b.values()) {
                printWriter.print(str);
                if (p2 != null) {
                    Fragment fragmentK = p2.k();
                    printWriter.println(fragmentK);
                    fragmentK.H(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f2964a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment = (Fragment) this.f2964a.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    Fragment f(String str) {
        P p2 = (P) this.f2965b.get(str);
        if (p2 != null) {
            return p2.k();
        }
        return null;
    }

    Fragment g(int i2) {
        for (int size = this.f2964a.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) this.f2964a.get(size);
            if (fragment != null && fragment.f2818z == i2) {
                return fragment;
            }
        }
        for (P p2 : this.f2965b.values()) {
            if (p2 != null) {
                Fragment fragmentK = p2.k();
                if (fragmentK.f2818z == i2) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment h(String str) {
        if (str != null) {
            for (int size = this.f2964a.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) this.f2964a.get(size);
                if (fragment != null && str.equals(fragment.f2764B)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (P p2 : this.f2965b.values()) {
            if (p2 != null) {
                Fragment fragmentK = p2.k();
                if (str.equals(fragmentK.f2764B)) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment i(String str) {
        Fragment fragmentJ;
        for (P p2 : this.f2965b.values()) {
            if (p2 != null && (fragmentJ = p2.k().J(str)) != null) {
                return fragmentJ;
            }
        }
        return null;
    }

    int j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.f2772J;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f2964a.indexOf(fragment);
        for (int i2 = iIndexOf - 1; i2 >= 0; i2--) {
            Fragment fragment2 = (Fragment) this.f2964a.get(i2);
            if (fragment2.f2772J == viewGroup && (view2 = fragment2.f2773K) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f2964a.size()) {
                return -1;
            }
            Fragment fragment3 = (Fragment) this.f2964a.get(iIndexOf);
            if (fragment3.f2772J == viewGroup && (view = fragment3.f2773K) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    List k() {
        ArrayList arrayList = new ArrayList();
        for (P p2 : this.f2965b.values()) {
            if (p2 != null) {
                arrayList.add(p2);
            }
        }
        return arrayList;
    }

    List l() {
        ArrayList arrayList = new ArrayList();
        for (P p2 : this.f2965b.values()) {
            if (p2 != null) {
                arrayList.add(p2.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    HashMap m() {
        return this.f2966c;
    }

    P n(String str) {
        return (P) this.f2965b.get(str);
    }

    List o() {
        ArrayList arrayList;
        if (this.f2964a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f2964a) {
            arrayList = new ArrayList(this.f2964a);
        }
        return arrayList;
    }

    M p() {
        return this.f2967d;
    }

    Bundle q(String str) {
        return (Bundle) this.f2966c.get(str);
    }

    void r(P p2) {
        Fragment fragmentK = p2.k();
        if (c(fragmentK.f2798f)) {
            return;
        }
        this.f2965b.put(fragmentK.f2798f, p2);
        if (fragmentK.f2768F) {
            if (fragmentK.f2767E) {
                this.f2967d.e(fragmentK);
            } else {
                this.f2967d.o(fragmentK);
            }
            fragmentK.f2768F = false;
        }
        if (J.N0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentK);
        }
    }

    void s(P p2) {
        Fragment fragmentK = p2.k();
        if (fragmentK.f2767E) {
            this.f2967d.o(fragmentK);
        }
        if (this.f2965b.get(fragmentK.f2798f) == p2 && ((P) this.f2965b.put(fragmentK.f2798f, null)) != null && J.N0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentK);
        }
    }

    void t() {
        Iterator it = this.f2964a.iterator();
        while (it.hasNext()) {
            P p2 = (P) this.f2965b.get(((Fragment) it.next()).f2798f);
            if (p2 != null) {
                p2.m();
            }
        }
        for (P p3 : this.f2965b.values()) {
            if (p3 != null) {
                p3.m();
                Fragment fragmentK = p3.k();
                if (fragmentK.f2805m && !fragmentK.z0()) {
                    if (fragmentK.f2807o && !this.f2966c.containsKey(fragmentK.f2798f)) {
                        B(fragmentK.f2798f, p3.r());
                    }
                    s(p3);
                }
            }
        }
    }

    void u(Fragment fragment) {
        synchronized (this.f2964a) {
            this.f2964a.remove(fragment);
        }
        fragment.f2804l = false;
    }

    void v() {
        this.f2965b.clear();
    }

    void w(List list) {
        this.f2964a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Fragment fragmentF = f(str);
                if (fragmentF == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (J.N0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentF);
                }
                a(fragmentF);
            }
        }
    }

    void x(HashMap map) {
        this.f2966c.clear();
        this.f2966c.putAll(map);
    }

    ArrayList y() {
        ArrayList arrayList = new ArrayList(this.f2965b.size());
        for (P p2 : this.f2965b.values()) {
            if (p2 != null) {
                Fragment fragmentK = p2.k();
                B(fragmentK.f2798f, p2.r());
                arrayList.add(fragmentK.f2798f);
                if (J.N0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentK + ": " + fragmentK.f2791b);
                }
            }
        }
        return arrayList;
    }

    ArrayList z() {
        synchronized (this.f2964a) {
            try {
                if (this.f2964a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.f2964a.size());
                Iterator it = this.f2964a.iterator();
                while (it.hasNext()) {
                    Fragment fragment = (Fragment) it.next();
                    arrayList.add(fragment.f2798f);
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.f2798f + "): " + fragment);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
