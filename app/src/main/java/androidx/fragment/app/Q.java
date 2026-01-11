package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class Q extends androidx.viewpager.widget.a {

    /* renamed from: c, reason: collision with root package name */
    private final J f2957c;

    /* renamed from: d, reason: collision with root package name */
    private final int f2958d;

    /* renamed from: e, reason: collision with root package name */
    private T f2959e;

    /* renamed from: f, reason: collision with root package name */
    private ArrayList f2960f;

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f2961g;

    /* renamed from: h, reason: collision with root package name */
    private Fragment f2962h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f2963i;

    public Q(J j2) {
        this(j2, 0);
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup viewGroup, int i2, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f2959e == null) {
            this.f2959e = this.f2957c.r();
        }
        while (this.f2960f.size() <= i2) {
            this.f2960f.add(null);
        }
        this.f2960f.set(i2, fragment.x0() ? this.f2957c.x1(fragment) : null);
        this.f2961g.set(i2, null);
        this.f2959e.m(fragment);
        if (fragment.equals(this.f2962h)) {
            this.f2962h = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void c(ViewGroup viewGroup) {
        T t2 = this.f2959e;
        if (t2 != null) {
            if (!this.f2963i) {
                try {
                    this.f2963i = true;
                    t2.j();
                } finally {
                    this.f2963i = false;
                }
            }
            this.f2959e = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public Object g(ViewGroup viewGroup, int i2) {
        Fragment.i iVar;
        Fragment fragment;
        if (this.f2961g.size() > i2 && (fragment = (Fragment) this.f2961g.get(i2)) != null) {
            return fragment;
        }
        if (this.f2959e == null) {
            this.f2959e = this.f2957c.r();
        }
        Fragment fragmentP = p(i2);
        if (this.f2960f.size() > i2 && (iVar = (Fragment.i) this.f2960f.get(i2)) != null) {
            fragmentP.X1(iVar);
        }
        while (this.f2961g.size() <= i2) {
            this.f2961g.add(null);
        }
        fragmentP.Y1(false);
        if (this.f2958d == 0) {
            fragmentP.e2(false);
        }
        this.f2961g.set(i2, fragmentP);
        this.f2959e.b(viewGroup.getId(), fragmentP);
        if (this.f2958d == 1) {
            this.f2959e.o(fragmentP, f.b.STARTED);
        }
        return fragmentP;
    }

    @Override // androidx.viewpager.widget.a
    public boolean h(View view, Object obj) {
        return ((Fragment) obj).s0() == view;
    }

    @Override // androidx.viewpager.widget.a
    public void i(Parcelable parcelable, ClassLoader classLoader) throws NumberFormatException {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f2960f.clear();
            this.f2961g.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f2960f.add((Fragment.i) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i2 = Integer.parseInt(str.substring(1));
                    Fragment fragmentW0 = this.f2957c.w0(bundle, str);
                    if (fragmentW0 != null) {
                        while (this.f2961g.size() <= i2) {
                            this.f2961g.add(null);
                        }
                        fragmentW0.Y1(false);
                        this.f2961g.set(i2, fragmentW0);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key " + str);
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.a
    public Parcelable j() {
        Bundle bundle;
        if (this.f2960f.size() > 0) {
            bundle = new Bundle();
            Fragment.i[] iVarArr = new Fragment.i[this.f2960f.size()];
            this.f2960f.toArray(iVarArr);
            bundle.putParcelableArray("states", iVarArr);
        } else {
            bundle = null;
        }
        for (int i2 = 0; i2 < this.f2961g.size(); i2++) {
            Fragment fragment = (Fragment) this.f2961g.get(i2);
            if (fragment != null && fragment.x0()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f2957c.p1(bundle, "f" + i2, fragment);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.a
    public void l(ViewGroup viewGroup, int i2, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f2962h;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.Y1(false);
                if (this.f2958d == 1) {
                    if (this.f2959e == null) {
                        this.f2959e = this.f2957c.r();
                    }
                    this.f2959e.o(this.f2962h, f.b.STARTED);
                } else {
                    this.f2962h.e2(false);
                }
            }
            fragment.Y1(true);
            if (this.f2958d == 1) {
                if (this.f2959e == null) {
                    this.f2959e = this.f2957c.r();
                }
                this.f2959e.o(fragment, f.b.RESUMED);
            } else {
                fragment.e2(true);
            }
            this.f2962h = fragment;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void o(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    public abstract Fragment p(int i2);

    public Q(J j2, int i2) {
        this.f2959e = null;
        this.f2960f = new ArrayList();
        this.f2961g = new ArrayList();
        this.f2962h = null;
        this.f2957c = j2;
        this.f2958d = i2;
    }
}
