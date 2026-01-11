package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.b0;
import androidx.lifecycle.f;

/* loaded from: classes.dex */
class P {

    /* renamed from: a, reason: collision with root package name */
    private final C f2949a;

    /* renamed from: b, reason: collision with root package name */
    private final S f2950b;

    /* renamed from: c, reason: collision with root package name */
    private final Fragment f2951c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f2952d = false;

    /* renamed from: e, reason: collision with root package name */
    private int f2953e = -1;

    class a implements View.OnAttachStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f2954a;

        a(View view) {
            this.f2954a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f2954a.removeOnAttachStateChangeListener(this);
            B.L.E(this.f2954a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2956a;

        static {
            int[] iArr = new int[f.b.values().length];
            f2956a = iArr;
            try {
                iArr[f.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2956a[f.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2956a[f.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2956a[f.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    P(C c2, S s2, Fragment fragment) {
        this.f2949a = c2;
        this.f2950b = s2;
        this.f2951c = fragment;
    }

    private boolean l(View view) {
        if (view == this.f2951c.f2773K) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f2951c.f2773K) {
                return true;
            }
        }
        return false;
    }

    void a() {
        if (J.N0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f2951c);
        }
        Bundle bundle = this.f2951c.f2791b;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f2951c.o1(bundle2);
        this.f2949a.a(this.f2951c, bundle2, false);
    }

    void b() {
        Fragment fragmentP0 = J.p0(this.f2951c.f2772J);
        Fragment fragmentD0 = this.f2951c.d0();
        if (fragmentP0 != null && !fragmentP0.equals(fragmentD0)) {
            Fragment fragment = this.f2951c;
            L.c.l(fragment, fragmentP0, fragment.f2763A);
        }
        int iJ = this.f2950b.j(this.f2951c);
        Fragment fragment2 = this.f2951c;
        fragment2.f2772J.addView(fragment2.f2773K, iJ);
    }

    void c() {
        if (J.N0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f2951c);
        }
        Fragment fragment = this.f2951c;
        Fragment fragment2 = fragment.f2800h;
        P pN = null;
        if (fragment2 != null) {
            P pN2 = this.f2950b.n(fragment2.f2798f);
            if (pN2 == null) {
                throw new IllegalStateException("Fragment " + this.f2951c + " declared target fragment " + this.f2951c.f2800h + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f2951c;
            fragment3.f2801i = fragment3.f2800h.f2798f;
            fragment3.f2800h = null;
            pN = pN2;
        } else {
            String str = fragment.f2801i;
            if (str != null && (pN = this.f2950b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f2951c + " declared target fragment " + this.f2951c.f2801i + " that does not belong to this FragmentManager!");
            }
        }
        if (pN != null) {
            pN.m();
        }
        Fragment fragment4 = this.f2951c;
        fragment4.f2815w = fragment4.f2814v.A0();
        Fragment fragment5 = this.f2951c;
        fragment5.f2817y = fragment5.f2814v.D0();
        this.f2949a.g(this.f2951c, false);
        this.f2951c.p1();
        this.f2949a.b(this.f2951c, false);
    }

    int d() {
        Fragment fragment = this.f2951c;
        if (fragment.f2814v == null) {
            return fragment.f2789a;
        }
        int iMin = this.f2953e;
        int i2 = b.f2956a[fragment.f2783U.ordinal()];
        if (i2 != 1) {
            iMin = i2 != 2 ? i2 != 3 ? i2 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0) : Math.min(iMin, 1) : Math.min(iMin, 5);
        }
        Fragment fragment2 = this.f2951c;
        if (fragment2.f2808p) {
            if (fragment2.f2809q) {
                iMin = Math.max(this.f2953e, 2);
                View view = this.f2951c.f2773K;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f2953e < 4 ? Math.min(iMin, fragment2.f2789a) : Math.min(iMin, 1);
            }
        }
        Fragment fragment3 = this.f2951c;
        if (fragment3.f2810r && fragment3.f2772J == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!this.f2951c.f2804l) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment4 = this.f2951c;
        ViewGroup viewGroup = fragment4.f2772J;
        b0.d.a aVarS = viewGroup != null ? b0.u(viewGroup, fragment4.e0()).s(this) : null;
        if (aVarS == b0.d.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVarS == b0.d.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment5 = this.f2951c;
            if (fragment5.f2805m) {
                iMin = fragment5.z0() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment6 = this.f2951c;
        if (fragment6.f2774L && fragment6.f2789a < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (this.f2951c.f2806n) {
            iMin = Math.max(iMin, 3);
        }
        if (J.N0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f2951c);
        }
        return iMin;
    }

    void e() {
        if (J.N0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f2951c);
        }
        Bundle bundle = this.f2951c.f2791b;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.f2951c;
        if (fragment.f2781S) {
            fragment.f2789a = 1;
            fragment.R1();
        } else {
            this.f2949a.h(fragment, bundle2, false);
            this.f2951c.s1(bundle2);
            this.f2949a.c(this.f2951c, bundle2, false);
        }
    }

    void f() throws Resources.NotFoundException {
        String resourceName;
        if (this.f2951c.f2808p) {
            return;
        }
        if (J.N0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f2951c);
        }
        Bundle bundle = this.f2951c.f2791b;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterY1 = this.f2951c.y1(bundle2);
        Fragment fragment = this.f2951c;
        ViewGroup viewGroup2 = fragment.f2772J;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i2 = fragment.f2763A;
            if (i2 != 0) {
                if (i2 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f2951c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.f2814v.v0().c(this.f2951c.f2763A);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f2951c;
                    if (!fragment2.f2811s && !fragment2.f2810r) {
                        try {
                            resourceName = fragment2.k0().getResourceName(this.f2951c.f2763A);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f2951c.f2763A) + " (" + resourceName + ") for fragment " + this.f2951c);
                    }
                } else if (!(viewGroup instanceof C0160x)) {
                    L.c.k(this.f2951c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.f2951c;
        fragment3.f2772J = viewGroup;
        fragment3.u1(layoutInflaterY1, viewGroup, bundle2);
        if (this.f2951c.f2773K != null) {
            if (J.N0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f2951c);
            }
            this.f2951c.f2773K.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f2951c;
            fragment4.f2773K.setTag(K.b.f426a, fragment4);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment5 = this.f2951c;
            if (fragment5.f2765C) {
                fragment5.f2773K.setVisibility(8);
            }
            if (this.f2951c.f2773K.isAttachedToWindow()) {
                B.L.E(this.f2951c.f2773K);
            } else {
                View view = this.f2951c.f2773K;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f2951c.L1();
            C c2 = this.f2949a;
            Fragment fragment6 = this.f2951c;
            c2.m(fragment6, fragment6.f2773K, bundle2, false);
            int visibility = this.f2951c.f2773K.getVisibility();
            this.f2951c.b2(this.f2951c.f2773K.getAlpha());
            Fragment fragment7 = this.f2951c;
            if (fragment7.f2772J != null && visibility == 0) {
                View viewFindFocus = fragment7.f2773K.findFocus();
                if (viewFindFocus != null) {
                    this.f2951c.W1(viewFindFocus);
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f2951c);
                    }
                }
                this.f2951c.f2773K.setAlpha(0.0f);
            }
        }
        this.f2951c.f2789a = 2;
    }

    void g() {
        Fragment fragmentF;
        if (J.N0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f2951c);
        }
        Fragment fragment = this.f2951c;
        boolean zIsChangingConfigurations = true;
        boolean z2 = fragment.f2805m && !fragment.z0();
        if (z2) {
            Fragment fragment2 = this.f2951c;
            if (!fragment2.f2807o) {
                this.f2950b.B(fragment2.f2798f, null);
            }
        }
        if (!z2 && !this.f2950b.p().q(this.f2951c)) {
            String str = this.f2951c.f2801i;
            if (str != null && (fragmentF = this.f2950b.f(str)) != null && fragmentF.f2767E) {
                this.f2951c.f2800h = fragmentF;
            }
            this.f2951c.f2789a = 0;
            return;
        }
        A a2 = this.f2951c.f2815w;
        if (a2 instanceof androidx.lifecycle.B) {
            zIsChangingConfigurations = this.f2950b.p().n();
        } else if (a2.f() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) a2.f()).isChangingConfigurations();
        }
        if ((z2 && !this.f2951c.f2807o) || zIsChangingConfigurations) {
            this.f2950b.p().f(this.f2951c, false);
        }
        this.f2951c.v1();
        this.f2949a.d(this.f2951c, false);
        for (P p2 : this.f2950b.k()) {
            if (p2 != null) {
                Fragment fragmentK = p2.k();
                if (this.f2951c.f2798f.equals(fragmentK.f2801i)) {
                    fragmentK.f2800h = this.f2951c;
                    fragmentK.f2801i = null;
                }
            }
        }
        Fragment fragment3 = this.f2951c;
        String str2 = fragment3.f2801i;
        if (str2 != null) {
            fragment3.f2800h = this.f2950b.f(str2);
        }
        this.f2950b.s(this);
    }

    void h() {
        View view;
        if (J.N0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f2951c);
        }
        Fragment fragment = this.f2951c;
        ViewGroup viewGroup = fragment.f2772J;
        if (viewGroup != null && (view = fragment.f2773K) != null) {
            viewGroup.removeView(view);
        }
        this.f2951c.w1();
        this.f2949a.n(this.f2951c, false);
        Fragment fragment2 = this.f2951c;
        fragment2.f2772J = null;
        fragment2.f2773K = null;
        fragment2.f2785W = null;
        fragment2.f2786X.i(null);
        this.f2951c.f2809q = false;
    }

    void i() {
        if (J.N0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f2951c);
        }
        this.f2951c.x1();
        this.f2949a.e(this.f2951c, false);
        Fragment fragment = this.f2951c;
        fragment.f2789a = -1;
        fragment.f2815w = null;
        fragment.f2817y = null;
        fragment.f2814v = null;
        if ((!fragment.f2805m || fragment.z0()) && !this.f2950b.p().q(this.f2951c)) {
            return;
        }
        if (J.N0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f2951c);
        }
        this.f2951c.v0();
    }

    void j() {
        Fragment fragment = this.f2951c;
        if (fragment.f2808p && fragment.f2809q && !fragment.f2812t) {
            if (J.N0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f2951c);
            }
            Bundle bundle = this.f2951c.f2791b;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.f2951c;
            fragment2.u1(fragment2.y1(bundle2), null, bundle2);
            View view = this.f2951c.f2773K;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f2951c;
                fragment3.f2773K.setTag(K.b.f426a, fragment3);
                Fragment fragment4 = this.f2951c;
                if (fragment4.f2765C) {
                    fragment4.f2773K.setVisibility(8);
                }
                this.f2951c.L1();
                C c2 = this.f2949a;
                Fragment fragment5 = this.f2951c;
                c2.m(fragment5, fragment5.f2773K, bundle2, false);
                this.f2951c.f2789a = 2;
            }
        }
    }

    Fragment k() {
        return this.f2951c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f2952d) {
            if (J.N0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f2952d = true;
            boolean z2 = false;
            while (true) {
                int iD = d();
                Fragment fragment = this.f2951c;
                int i2 = fragment.f2789a;
                if (iD == i2) {
                    if (!z2 && i2 == -1 && fragment.f2805m && !fragment.z0() && !this.f2951c.f2807o) {
                        if (J.N0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f2951c);
                        }
                        this.f2950b.p().f(this.f2951c, true);
                        this.f2950b.s(this);
                        if (J.N0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f2951c);
                        }
                        this.f2951c.v0();
                    }
                    Fragment fragment2 = this.f2951c;
                    if (fragment2.f2779Q) {
                        if (fragment2.f2773K != null && (viewGroup = fragment2.f2772J) != null) {
                            b0 b0VarU = b0.u(viewGroup, fragment2.e0());
                            if (this.f2951c.f2765C) {
                                b0VarU.k(this);
                            } else {
                                b0VarU.m(this);
                            }
                        }
                        Fragment fragment3 = this.f2951c;
                        J j2 = fragment3.f2814v;
                        if (j2 != null) {
                            j2.L0(fragment3);
                        }
                        Fragment fragment4 = this.f2951c;
                        fragment4.f2779Q = false;
                        fragment4.X0(fragment4.f2765C);
                        this.f2951c.f2816x.M();
                    }
                    this.f2952d = false;
                    return;
                }
                if (iD <= i2) {
                    switch (i2 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (fragment.f2807o && this.f2950b.q(fragment.f2798f) == null) {
                                this.f2950b.B(this.f2951c.f2798f, r());
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.f2951c.f2789a = 1;
                            break;
                        case 2:
                            fragment.f2809q = false;
                            fragment.f2789a = 2;
                            break;
                        case 3:
                            if (J.N0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f2951c);
                            }
                            Fragment fragment5 = this.f2951c;
                            if (fragment5.f2807o) {
                                this.f2950b.B(fragment5.f2798f, r());
                            } else if (fragment5.f2773K != null && fragment5.f2793c == null) {
                                s();
                            }
                            Fragment fragment6 = this.f2951c;
                            if (fragment6.f2773K != null && (viewGroup2 = fragment6.f2772J) != null) {
                                b0.u(viewGroup2, fragment6.e0()).l(this);
                            }
                            this.f2951c.f2789a = 3;
                            break;
                        case 4:
                            v();
                            break;
                        case 5:
                            fragment.f2789a = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i2 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.f2773K != null && (viewGroup3 = fragment.f2772J) != null) {
                                b0.u(viewGroup3, fragment.e0()).j(b0.d.b.e(this.f2951c.f2773K.getVisibility()), this);
                            }
                            this.f2951c.f2789a = 4;
                            break;
                        case 5:
                            u();
                            break;
                        case 6:
                            fragment.f2789a = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
                z2 = true;
            }
        } catch (Throwable th) {
            this.f2952d = false;
            throw th;
        }
    }

    void n() {
        if (J.N0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f2951c);
        }
        this.f2951c.D1();
        this.f2949a.f(this.f2951c, false);
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.f2951c.f2791b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f2951c.f2791b.getBundle("savedInstanceState") == null) {
            this.f2951c.f2791b.putBundle("savedInstanceState", new Bundle());
        }
        try {
            Fragment fragment = this.f2951c;
            fragment.f2793c = fragment.f2791b.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.f2951c;
            fragment2.f2795d = fragment2.f2791b.getBundle("viewRegistryState");
            O o2 = (O) this.f2951c.f2791b.getParcelable("state");
            if (o2 != null) {
                Fragment fragment3 = this.f2951c;
                fragment3.f2801i = o2.f2946m;
                fragment3.f2802j = o2.f2947n;
                Boolean bool = fragment3.f2797e;
                if (bool != null) {
                    fragment3.f2775M = bool.booleanValue();
                    this.f2951c.f2797e = null;
                } else {
                    fragment3.f2775M = o2.f2948o;
                }
            }
            Fragment fragment4 = this.f2951c;
            if (fragment4.f2775M) {
                return;
            }
            fragment4.f2774L = true;
        } catch (BadParcelableException e2) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + k(), e2);
        }
    }

    void p() {
        if (J.N0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f2951c);
        }
        View viewX = this.f2951c.X();
        if (viewX != null && l(viewX)) {
            boolean zRequestFocus = viewX.requestFocus();
            if (J.N0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(viewX);
                sb.append(" ");
                sb.append(zRequestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.f2951c);
                sb.append(" resulting in focused view ");
                sb.append(this.f2951c.f2773K.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f2951c.W1(null);
        this.f2951c.H1();
        this.f2949a.i(this.f2951c, false);
        this.f2950b.B(this.f2951c.f2798f, null);
        Fragment fragment = this.f2951c;
        fragment.f2791b = null;
        fragment.f2793c = null;
        fragment.f2795d = null;
    }

    Fragment.i q() {
        if (this.f2951c.f2789a > -1) {
            return new Fragment.i(r());
        }
        return null;
    }

    Bundle r() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f2951c;
        if (fragment.f2789a == -1 && (bundle = fragment.f2791b) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new O(this.f2951c));
        if (this.f2951c.f2789a > 0) {
            Bundle bundle3 = new Bundle();
            this.f2951c.I1(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f2949a.j(this.f2951c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f2951c.f2788Z.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleV0 = this.f2951c.f2816x.V0();
            if (!bundleV0.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleV0);
            }
            if (this.f2951c.f2773K != null) {
                s();
            }
            SparseArray<? extends Parcelable> sparseArray = this.f2951c.f2793c;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f2951c.f2795d;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f2951c.f2799g;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    void s() {
        if (this.f2951c.f2773K == null) {
            return;
        }
        if (J.N0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f2951c + " with view " + this.f2951c.f2773K);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f2951c.f2773K.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f2951c.f2793c = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f2951c.f2785W.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f2951c.f2795d = bundle;
    }

    void t(int i2) {
        this.f2953e = i2;
    }

    void u() {
        if (J.N0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f2951c);
        }
        this.f2951c.J1();
        this.f2949a.k(this.f2951c, false);
    }

    void v() {
        if (J.N0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f2951c);
        }
        this.f2951c.K1();
        this.f2949a.l(this.f2951c, false);
    }

    P(C c2, S s2, ClassLoader classLoader, AbstractC0162z abstractC0162z, Bundle bundle) {
        this.f2949a = c2;
        this.f2950b = s2;
        Fragment fragmentA = ((O) bundle.getParcelable("state")).a(abstractC0162z, classLoader);
        this.f2951c = fragmentA;
        fragmentA.f2791b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentA.V1(bundle2);
        if (J.N0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentA);
        }
    }

    P(C c2, S s2, Fragment fragment, Bundle bundle) {
        this.f2949a = c2;
        this.f2950b = s2;
        this.f2951c = fragment;
        fragment.f2793c = null;
        fragment.f2795d = null;
        fragment.f2813u = 0;
        fragment.f2809q = false;
        fragment.f2804l = false;
        Fragment fragment2 = fragment.f2800h;
        fragment.f2801i = fragment2 != null ? fragment2.f2798f : null;
        fragment.f2800h = null;
        fragment.f2791b = bundle;
        fragment.f2799g = bundle.getBundle("arguments");
    }
}
