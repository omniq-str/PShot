package androidx.fragment.app;

import B.AbstractC0090t;
import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f;
import androidx.lifecycle.y;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.k, androidx.lifecycle.B, androidx.lifecycle.e, O.d {

    /* renamed from: e0, reason: collision with root package name */
    static final Object f2762e0 = new Object();

    /* renamed from: A, reason: collision with root package name */
    int f2763A;

    /* renamed from: B, reason: collision with root package name */
    String f2764B;

    /* renamed from: C, reason: collision with root package name */
    boolean f2765C;

    /* renamed from: D, reason: collision with root package name */
    boolean f2766D;

    /* renamed from: E, reason: collision with root package name */
    boolean f2767E;

    /* renamed from: F, reason: collision with root package name */
    boolean f2768F;

    /* renamed from: G, reason: collision with root package name */
    boolean f2769G;

    /* renamed from: I, reason: collision with root package name */
    private boolean f2771I;

    /* renamed from: J, reason: collision with root package name */
    ViewGroup f2772J;

    /* renamed from: K, reason: collision with root package name */
    View f2773K;

    /* renamed from: L, reason: collision with root package name */
    boolean f2774L;

    /* renamed from: N, reason: collision with root package name */
    f f2776N;

    /* renamed from: O, reason: collision with root package name */
    Handler f2777O;

    /* renamed from: Q, reason: collision with root package name */
    boolean f2779Q;

    /* renamed from: R, reason: collision with root package name */
    LayoutInflater f2780R;

    /* renamed from: S, reason: collision with root package name */
    boolean f2781S;

    /* renamed from: T, reason: collision with root package name */
    public String f2782T;

    /* renamed from: V, reason: collision with root package name */
    androidx.lifecycle.l f2784V;

    /* renamed from: W, reason: collision with root package name */
    X f2785W;

    /* renamed from: Y, reason: collision with root package name */
    y.b f2787Y;

    /* renamed from: Z, reason: collision with root package name */
    O.c f2788Z;

    /* renamed from: a0, reason: collision with root package name */
    private int f2790a0;

    /* renamed from: b, reason: collision with root package name */
    Bundle f2791b;

    /* renamed from: c, reason: collision with root package name */
    SparseArray f2793c;

    /* renamed from: d, reason: collision with root package name */
    Bundle f2795d;

    /* renamed from: e, reason: collision with root package name */
    Boolean f2797e;

    /* renamed from: g, reason: collision with root package name */
    Bundle f2799g;

    /* renamed from: h, reason: collision with root package name */
    Fragment f2800h;

    /* renamed from: j, reason: collision with root package name */
    int f2802j;

    /* renamed from: l, reason: collision with root package name */
    boolean f2804l;

    /* renamed from: m, reason: collision with root package name */
    boolean f2805m;

    /* renamed from: n, reason: collision with root package name */
    boolean f2806n;

    /* renamed from: o, reason: collision with root package name */
    boolean f2807o;

    /* renamed from: p, reason: collision with root package name */
    boolean f2808p;

    /* renamed from: q, reason: collision with root package name */
    boolean f2809q;

    /* renamed from: r, reason: collision with root package name */
    boolean f2810r;

    /* renamed from: s, reason: collision with root package name */
    boolean f2811s;

    /* renamed from: t, reason: collision with root package name */
    boolean f2812t;

    /* renamed from: u, reason: collision with root package name */
    int f2813u;

    /* renamed from: v, reason: collision with root package name */
    J f2814v;

    /* renamed from: w, reason: collision with root package name */
    A f2815w;

    /* renamed from: y, reason: collision with root package name */
    Fragment f2817y;

    /* renamed from: z, reason: collision with root package name */
    int f2818z;

    /* renamed from: a, reason: collision with root package name */
    int f2789a = -1;

    /* renamed from: f, reason: collision with root package name */
    String f2798f = UUID.randomUUID().toString();

    /* renamed from: i, reason: collision with root package name */
    String f2801i = null;

    /* renamed from: k, reason: collision with root package name */
    private Boolean f2803k = null;

    /* renamed from: x, reason: collision with root package name */
    J f2816x = new K();

    /* renamed from: H, reason: collision with root package name */
    boolean f2770H = true;

    /* renamed from: M, reason: collision with root package name */
    boolean f2775M = true;

    /* renamed from: P, reason: collision with root package name */
    Runnable f2778P = new a();

    /* renamed from: U, reason: collision with root package name */
    f.b f2783U = f.b.RESUMED;

    /* renamed from: X, reason: collision with root package name */
    androidx.lifecycle.o f2786X = new androidx.lifecycle.o();

    /* renamed from: b0, reason: collision with root package name */
    private final AtomicInteger f2792b0 = new AtomicInteger();

    /* renamed from: c0, reason: collision with root package name */
    private final ArrayList f2794c0 = new ArrayList();

    /* renamed from: d0, reason: collision with root package name */
    private final h f2796d0 = new b();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.k2();
        }
    }

    class b extends h {
        b() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.h
        void a() {
            Fragment.this.f2788Z.c();
            androidx.lifecycle.u.a(Fragment.this);
            Bundle bundle = Fragment.this.f2791b;
            Fragment.this.f2788Z.d(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.F(false);
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ b0 f2823a;

        d(b0 b0Var) {
            this.f2823a = b0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2823a.y()) {
                this.f2823a.n();
            }
        }
    }

    class e extends AbstractC0159w {
        e() {
        }

        @Override // androidx.fragment.app.AbstractC0159w
        public View c(int i2) {
            View view = Fragment.this.f2773K;
            if (view != null) {
                return view.findViewById(i2);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // androidx.fragment.app.AbstractC0159w
        public boolean d() {
            return Fragment.this.f2773K != null;
        }
    }

    static class f {

        /* renamed from: a, reason: collision with root package name */
        View f2826a;

        /* renamed from: b, reason: collision with root package name */
        boolean f2827b;

        /* renamed from: c, reason: collision with root package name */
        int f2828c;

        /* renamed from: d, reason: collision with root package name */
        int f2829d;

        /* renamed from: e, reason: collision with root package name */
        int f2830e;

        /* renamed from: f, reason: collision with root package name */
        int f2831f;

        /* renamed from: g, reason: collision with root package name */
        int f2832g;

        /* renamed from: h, reason: collision with root package name */
        ArrayList f2833h;

        /* renamed from: i, reason: collision with root package name */
        ArrayList f2834i;

        /* renamed from: j, reason: collision with root package name */
        Object f2835j = null;

        /* renamed from: k, reason: collision with root package name */
        Object f2836k;

        /* renamed from: l, reason: collision with root package name */
        Object f2837l;

        /* renamed from: m, reason: collision with root package name */
        Object f2838m;

        /* renamed from: n, reason: collision with root package name */
        Object f2839n;

        /* renamed from: o, reason: collision with root package name */
        Object f2840o;

        /* renamed from: p, reason: collision with root package name */
        Boolean f2841p;

        /* renamed from: q, reason: collision with root package name */
        Boolean f2842q;

        /* renamed from: r, reason: collision with root package name */
        float f2843r;

        /* renamed from: s, reason: collision with root package name */
        View f2844s;

        /* renamed from: t, reason: collision with root package name */
        boolean f2845t;

        f() {
            Object obj = Fragment.f2762e0;
            this.f2836k = obj;
            this.f2837l = null;
            this.f2838m = obj;
            this.f2839n = null;
            this.f2840o = obj;
            this.f2843r = 1.0f;
            this.f2844s = null;
        }
    }

    public static class g extends RuntimeException {
        public g(String str, Exception exc) {
            super(str, exc);
        }
    }

    private static abstract class h {
        private h() {
        }

        abstract void a();

        /* synthetic */ h(a aVar) {
            this();
        }
    }

    public Fragment() {
        u0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E0() {
        this.f2785W.d(this.f2795d);
        this.f2795d = null;
    }

    private f I() {
        if (this.f2776N == null) {
            this.f2776N = new f();
        }
        return this.f2776N;
    }

    private void M1(h hVar) {
        if (this.f2789a >= 0) {
            hVar.a();
        } else {
            this.f2794c0.add(hVar);
        }
    }

    private void S1() {
        if (J.N0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.f2773K != null) {
            Bundle bundle = this.f2791b;
            T1(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.f2791b = null;
    }

    private int b0() {
        f.b bVar = this.f2783U;
        return (bVar == f.b.INITIALIZED || this.f2817y == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.f2817y.b0());
    }

    private Fragment r0(boolean z2) {
        String str;
        if (z2) {
            L.c.h(this);
        }
        Fragment fragment = this.f2800h;
        if (fragment != null) {
            return fragment;
        }
        J j2 = this.f2814v;
        if (j2 == null || (str = this.f2801i) == null) {
            return null;
        }
        return j2.j0(str);
    }

    private void u0() {
        this.f2784V = new androidx.lifecycle.l(this);
        this.f2788Z = O.c.a(this);
        this.f2787Y = null;
        if (this.f2794c0.contains(this.f2796d0)) {
            return;
        }
        M1(this.f2796d0);
    }

    public static Fragment w0(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) AbstractC0162z.d(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle != null) {
                bundle.setClassLoader(fragment.getClass().getClassLoader());
                fragment.V1(bundle);
            }
            return fragment;
        } catch (IllegalAccessException e2) {
            throw new g("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (InstantiationException e3) {
            throw new g("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e3);
        } catch (NoSuchMethodException e4) {
            throw new g("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e4);
        } catch (InvocationTargetException e5) {
            throw new g("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e5);
        }
    }

    public final boolean A0() {
        J j2;
        return this.f2770H && ((j2 = this.f2814v) == null || j2.R0(this.f2817y));
    }

    void A1(boolean z2) {
        a1(z2);
    }

    boolean B0() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return false;
        }
        return fVar.f2845t;
    }

    boolean B1(MenuItem menuItem) {
        if (this.f2765C) {
            return false;
        }
        if (this.f2769G && this.f2770H && b1(menuItem)) {
            return true;
        }
        return this.f2816x.N(menuItem);
    }

    @Override // O.d
    public final androidx.savedstate.a C() {
        return this.f2788Z.b();
    }

    @Override // androidx.lifecycle.B
    public androidx.lifecycle.A C0() {
        if (this.f2814v == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (b0() != f.b.INITIALIZED.ordinal()) {
            return this.f2814v.I0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    void C1(Menu menu) {
        if (this.f2765C) {
            return;
        }
        if (this.f2769G && this.f2770H) {
            c1(menu);
        }
        this.f2816x.O(menu);
    }

    public final boolean D0() {
        J j2 = this.f2814v;
        if (j2 == null) {
            return false;
        }
        return j2.U0();
    }

    void D1() {
        this.f2816x.Q();
        if (this.f2773K != null) {
            this.f2785W.a(f.a.ON_PAUSE);
        }
        this.f2784V.h(f.a.ON_PAUSE);
        this.f2789a = 6;
        this.f2771I = false;
        d1();
        if (this.f2771I) {
            return;
        }
        throw new d0("Fragment " + this + " did not call through to super.onPause()");
    }

    void E1(boolean z2) {
        e1(z2);
    }

    void F(boolean z2) {
        ViewGroup viewGroup;
        J j2;
        f fVar = this.f2776N;
        if (fVar != null) {
            fVar.f2845t = false;
        }
        if (this.f2773K == null || (viewGroup = this.f2772J) == null || (j2 = this.f2814v) == null) {
            return;
        }
        b0 b0VarU = b0.u(viewGroup, j2);
        b0VarU.z();
        if (z2) {
            this.f2815w.h().post(new d(b0VarU));
        } else {
            b0VarU.n();
        }
        Handler handler = this.f2777O;
        if (handler != null) {
            handler.removeCallbacks(this.f2778P);
            this.f2777O = null;
        }
    }

    void F0() {
        this.f2816x.f1();
    }

    boolean F1(Menu menu) {
        boolean z2 = false;
        if (this.f2765C) {
            return false;
        }
        if (this.f2769G && this.f2770H) {
            f1(menu);
            z2 = true;
        }
        return z2 | this.f2816x.S(menu);
    }

    AbstractC0159w G() {
        return new e();
    }

    public void G0(Bundle bundle) {
        this.f2771I = true;
    }

    void G1() {
        boolean zS0 = this.f2814v.S0(this);
        Boolean bool = this.f2803k;
        if (bool == null || bool.booleanValue() != zS0) {
            this.f2803k = Boolean.valueOf(zS0);
            g1(zS0);
            this.f2816x.T();
        }
    }

    public void H(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f2818z));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f2763A));
        printWriter.print(" mTag=");
        printWriter.println(this.f2764B);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f2789a);
        printWriter.print(" mWho=");
        printWriter.print(this.f2798f);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f2813u);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f2804l);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f2805m);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f2808p);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f2809q);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f2765C);
        printWriter.print(" mDetached=");
        printWriter.print(this.f2766D);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f2770H);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f2769G);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f2767E);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f2775M);
        if (this.f2814v != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f2814v);
        }
        if (this.f2815w != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f2815w);
        }
        if (this.f2817y != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f2817y);
        }
        if (this.f2799g != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f2799g);
        }
        if (this.f2791b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f2791b);
        }
        if (this.f2793c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f2793c);
        }
        if (this.f2795d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f2795d);
        }
        Fragment fragmentR0 = r0(false);
        if (fragmentR0 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragmentR0);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f2802j);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(f0());
        if (R() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(R());
        }
        if (U() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(U());
        }
        if (g0() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(g0());
        }
        if (h0() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(h0());
        }
        if (this.f2772J != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f2772J);
        }
        if (this.f2773K != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f2773K);
        }
        if (N() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(N());
        }
        if (Q() != null) {
            androidx.loader.app.a.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f2816x + ":");
        this.f2816x.a0(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public void H0(int i2, int i3, Intent intent) {
        if (J.N0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i2 + " resultCode: " + i3 + " data: " + intent);
        }
    }

    void H1() {
        this.f2816x.f1();
        this.f2816x.e0(true);
        this.f2789a = 7;
        this.f2771I = false;
        i1();
        if (!this.f2771I) {
            throw new d0("Fragment " + this + " did not call through to super.onResume()");
        }
        androidx.lifecycle.l lVar = this.f2784V;
        f.a aVar = f.a.ON_RESUME;
        lVar.h(aVar);
        if (this.f2773K != null) {
            this.f2785W.a(aVar);
        }
        this.f2816x.U();
    }

    public void I0(Activity activity) {
        this.f2771I = true;
    }

    void I1(Bundle bundle) {
        j1(bundle);
    }

    Fragment J(String str) {
        return str.equals(this.f2798f) ? this : this.f2816x.n0(str);
    }

    public void J0(Context context) {
        this.f2771I = true;
        A a2 = this.f2815w;
        Activity activityE = a2 == null ? null : a2.e();
        if (activityE != null) {
            this.f2771I = false;
            I0(activityE);
        }
    }

    void J1() {
        this.f2816x.f1();
        this.f2816x.e0(true);
        this.f2789a = 5;
        this.f2771I = false;
        k1();
        if (!this.f2771I) {
            throw new d0("Fragment " + this + " did not call through to super.onStart()");
        }
        androidx.lifecycle.l lVar = this.f2784V;
        f.a aVar = f.a.ON_START;
        lVar.h(aVar);
        if (this.f2773K != null) {
            this.f2785W.a(aVar);
        }
        this.f2816x.V();
    }

    public final AbstractActivityC0157u K() {
        A a2 = this.f2815w;
        if (a2 == null) {
            return null;
        }
        return (AbstractActivityC0157u) a2.e();
    }

    public void K0(Fragment fragment) {
    }

    void K1() {
        this.f2816x.X();
        if (this.f2773K != null) {
            this.f2785W.a(f.a.ON_STOP);
        }
        this.f2784V.h(f.a.ON_STOP);
        this.f2789a = 4;
        this.f2771I = false;
        l1();
        if (this.f2771I) {
            return;
        }
        throw new d0("Fragment " + this + " did not call through to super.onStop()");
    }

    public boolean L() {
        Boolean bool;
        f fVar = this.f2776N;
        if (fVar == null || (bool = fVar.f2842q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean L0(MenuItem menuItem) {
        return false;
    }

    void L1() {
        Bundle bundle = this.f2791b;
        m1(this.f2773K, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.f2816x.Y();
    }

    public boolean M() {
        Boolean bool;
        f fVar = this.f2776N;
        if (fVar == null || (bool = fVar.f2841p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void M0(Bundle bundle) {
        this.f2771I = true;
        R1();
        if (this.f2816x.T0(1)) {
            return;
        }
        this.f2816x.F();
    }

    View N() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return null;
        }
        return fVar.f2826a;
    }

    public Animation N0(int i2, boolean z2, int i3) {
        return null;
    }

    public final void N1(String[] strArr, int i2) {
        if (this.f2815w != null) {
            e0().b1(this, strArr, i2);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public final Bundle O() {
        return this.f2799g;
    }

    public Animator O0(int i2, boolean z2, int i3) {
        return null;
    }

    public final AbstractActivityC0157u O1() {
        AbstractActivityC0157u abstractActivityC0157uK = K();
        if (abstractActivityC0157uK != null) {
            return abstractActivityC0157uK;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final J P() {
        if (this.f2815w != null) {
            return this.f2816x;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public void P0(Menu menu, MenuInflater menuInflater) {
    }

    public final Context P1() {
        Context contextQ = Q();
        if (contextQ != null) {
            return contextQ;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public Context Q() {
        A a2 = this.f2815w;
        if (a2 == null) {
            return null;
        }
        return a2.f();
    }

    public View Q0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2 = this.f2790a0;
        if (i2 != 0) {
            return layoutInflater.inflate(i2, viewGroup, false);
        }
        return null;
    }

    public final View Q1() {
        View viewS0 = s0();
        if (viewS0 != null) {
            return viewS0;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    int R() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return 0;
        }
        return fVar.f2828c;
    }

    public void R0() {
        this.f2771I = true;
    }

    void R1() {
        Bundle bundle;
        Bundle bundle2 = this.f2791b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.f2816x.u1(bundle);
        this.f2816x.F();
    }

    public Object S() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return null;
        }
        return fVar.f2835j;
    }

    @Override // androidx.lifecycle.k
    public androidx.lifecycle.f S0() {
        return this.f2784V;
    }

    q.l T() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return null;
        }
        fVar.getClass();
        return null;
    }

    public void T0() {
    }

    final void T1(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f2793c;
        if (sparseArray != null) {
            this.f2773K.restoreHierarchyState(sparseArray);
            this.f2793c = null;
        }
        this.f2771I = false;
        n1(bundle);
        if (this.f2771I) {
            if (this.f2773K != null) {
                this.f2785W.a(f.a.ON_CREATE);
            }
        } else {
            throw new d0("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    int U() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return 0;
        }
        return fVar.f2829d;
    }

    public void U0() {
        this.f2771I = true;
    }

    void U1(int i2, int i3, int i4, int i5) {
        if (this.f2776N == null && i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) {
            return;
        }
        I().f2828c = i2;
        I().f2829d = i3;
        I().f2830e = i4;
        I().f2831f = i5;
    }

    public Object V() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return null;
        }
        return fVar.f2837l;
    }

    public void V0() {
        this.f2771I = true;
    }

    public void V1(Bundle bundle) {
        if (this.f2814v != null && D0()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f2799g = bundle;
    }

    q.l W() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return null;
        }
        fVar.getClass();
        return null;
    }

    public LayoutInflater W0(Bundle bundle) {
        return a0(bundle);
    }

    void W1(View view) {
        I().f2844s = view;
    }

    View X() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return null;
        }
        return fVar.f2844s;
    }

    public void X0(boolean z2) {
    }

    public void X1(i iVar) {
        Bundle bundle;
        if (this.f2814v != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (iVar == null || (bundle = iVar.f2846a) == null) {
            bundle = null;
        }
        this.f2791b = bundle;
    }

    public final J Y() {
        return this.f2814v;
    }

    public void Y0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.f2771I = true;
    }

    public void Y1(boolean z2) {
        if (this.f2770H != z2) {
            this.f2770H = z2;
            if (this.f2769G && x0() && !y0()) {
                this.f2815w.o();
            }
        }
    }

    public final Object Z() {
        A a2 = this.f2815w;
        if (a2 == null) {
            return null;
        }
        return a2.j();
    }

    public void Z0(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.f2771I = true;
        A a2 = this.f2815w;
        Activity activityE = a2 == null ? null : a2.e();
        if (activityE != null) {
            this.f2771I = false;
            Y0(activityE, attributeSet, bundle);
        }
    }

    void Z1(int i2) {
        if (this.f2776N == null && i2 == 0) {
            return;
        }
        I();
        this.f2776N.f2832g = i2;
    }

    public LayoutInflater a0(Bundle bundle) {
        A a2 = this.f2815w;
        if (a2 == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterK = a2.k();
        AbstractC0090t.a(layoutInflaterK, this.f2816x.B0());
        return layoutInflaterK;
    }

    public void a1(boolean z2) {
    }

    void a2(boolean z2) {
        if (this.f2776N == null) {
            return;
        }
        I().f2827b = z2;
    }

    public boolean b1(MenuItem menuItem) {
        return false;
    }

    void b2(float f2) {
        I().f2843r = f2;
    }

    int c0() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return 0;
        }
        return fVar.f2832g;
    }

    public void c1(Menu menu) {
    }

    public void c2(boolean z2) {
        L.c.i(this);
        this.f2767E = z2;
        J j2 = this.f2814v;
        if (j2 == null) {
            this.f2768F = true;
        } else if (z2) {
            j2.n(this);
        } else {
            j2.s1(this);
        }
    }

    public final Fragment d0() {
        return this.f2817y;
    }

    public void d1() {
        this.f2771I = true;
    }

    void d2(ArrayList arrayList, ArrayList arrayList2) {
        I();
        f fVar = this.f2776N;
        fVar.f2833h = arrayList;
        fVar.f2834i = arrayList2;
    }

    public final J e0() {
        J j2 = this.f2814v;
        if (j2 != null) {
            return j2;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public void e1(boolean z2) {
    }

    public void e2(boolean z2) {
        L.c.j(this, z2);
        if (!this.f2775M && z2 && this.f2789a < 5 && this.f2814v != null && x0() && this.f2781S) {
            J j2 = this.f2814v;
            j2.h1(j2.z(this));
        }
        this.f2775M = z2;
        this.f2774L = this.f2789a < 5 && !z2;
        if (this.f2791b != null) {
            this.f2797e = Boolean.valueOf(z2);
        }
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    boolean f0() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return false;
        }
        return fVar.f2827b;
    }

    public void f1(Menu menu) {
    }

    public void f2(Intent intent) {
        g2(intent, null);
    }

    int g0() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return 0;
        }
        return fVar.f2830e;
    }

    public void g1(boolean z2) {
    }

    public void g2(Intent intent, Bundle bundle) {
        A a2 = this.f2815w;
        if (a2 != null) {
            a2.m(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    int h0() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return 0;
        }
        return fVar.f2831f;
    }

    public void h1(int i2, String[] strArr, int[] iArr) {
    }

    public void h2(Intent intent, int i2) {
        i2(intent, i2, null);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    float i0() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return 1.0f;
        }
        return fVar.f2843r;
    }

    public void i1() {
        this.f2771I = true;
    }

    public void i2(Intent intent, int i2, Bundle bundle) {
        if (this.f2815w != null) {
            e0().c1(this, intent, i2, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public Object j0() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return null;
        }
        Object obj = fVar.f2838m;
        return obj == f2762e0 ? V() : obj;
    }

    public void j1(Bundle bundle) {
    }

    public void j2(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        if (this.f2815w == null) {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
        if (J.N0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in startIntentSenderForResult() requestCode: " + i2 + " IntentSender: " + intentSender + " fillInIntent: " + intent + " options: " + bundle);
        }
        e0().d1(this, intentSender, i2, intent, i3, i4, i5, bundle);
    }

    public final Resources k0() {
        return P1().getResources();
    }

    public void k1() {
        this.f2771I = true;
    }

    public void k2() {
        if (this.f2776N == null || !I().f2845t) {
            return;
        }
        if (this.f2815w == null) {
            I().f2845t = false;
        } else if (Looper.myLooper() != this.f2815w.h().getLooper()) {
            this.f2815w.h().postAtFrontOfQueue(new c());
        } else {
            F(true);
        }
    }

    public Object l0() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return null;
        }
        Object obj = fVar.f2836k;
        return obj == f2762e0 ? S() : obj;
    }

    public void l1() {
        this.f2771I = true;
    }

    public Object m0() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return null;
        }
        return fVar.f2839n;
    }

    public void m1(View view, Bundle bundle) {
    }

    public Object n0() {
        f fVar = this.f2776N;
        if (fVar == null) {
            return null;
        }
        Object obj = fVar.f2840o;
        return obj == f2762e0 ? m0() : obj;
    }

    public void n1(Bundle bundle) {
        this.f2771I = true;
    }

    ArrayList o0() {
        ArrayList arrayList;
        f fVar = this.f2776N;
        return (fVar == null || (arrayList = fVar.f2833h) == null) ? new ArrayList() : arrayList;
    }

    void o1(Bundle bundle) {
        this.f2816x.f1();
        this.f2789a = 3;
        this.f2771I = false;
        G0(bundle);
        if (this.f2771I) {
            S1();
            this.f2816x.B();
        } else {
            throw new d0("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f2771I = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        O1().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f2771I = true;
    }

    @Override // androidx.lifecycle.e
    public N.a p() {
        Application application;
        Context applicationContext = P1().getApplicationContext();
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
        if (application == null && J.N0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + P1().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        N.d dVar = new N.d();
        if (application != null) {
            dVar.b(y.a.f3299e, application);
        }
        dVar.b(androidx.lifecycle.u.f3282a, this);
        dVar.b(androidx.lifecycle.u.f3283b, this);
        if (O() != null) {
            dVar.b(androidx.lifecycle.u.f3284c, O());
        }
        return dVar;
    }

    ArrayList p0() {
        ArrayList arrayList;
        f fVar = this.f2776N;
        return (fVar == null || (arrayList = fVar.f2834i) == null) ? new ArrayList() : arrayList;
    }

    void p1() {
        Iterator it = this.f2794c0.iterator();
        while (it.hasNext()) {
            ((h) it.next()).a();
        }
        this.f2794c0.clear();
        this.f2816x.p(this.f2815w, G(), this);
        this.f2789a = 0;
        this.f2771I = false;
        J0(this.f2815w.f());
        if (this.f2771I) {
            this.f2814v.L(this);
            this.f2816x.C();
        } else {
            throw new d0("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    public final String q0(int i2) {
        return k0().getString(i2);
    }

    void q1(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    boolean r1(MenuItem menuItem) {
        if (this.f2765C) {
            return false;
        }
        if (L0(menuItem)) {
            return true;
        }
        return this.f2816x.E(menuItem);
    }

    public View s0() {
        return this.f2773K;
    }

    void s1(Bundle bundle) {
        this.f2816x.f1();
        this.f2789a = 1;
        this.f2771I = false;
        this.f2784V.a(new androidx.lifecycle.i() { // from class: androidx.fragment.app.Fragment.6
            @Override // androidx.lifecycle.i
            public void d(androidx.lifecycle.k kVar, f.a aVar) {
                View view;
                if (aVar != f.a.ON_STOP || (view = Fragment.this.f2773K) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        M0(bundle);
        this.f2781S = true;
        if (this.f2771I) {
            this.f2784V.h(f.a.ON_CREATE);
            return;
        }
        throw new d0("Fragment " + this + " did not call through to super.onCreate()");
    }

    public LiveData t0() {
        return this.f2786X;
    }

    boolean t1(Menu menu, MenuInflater menuInflater) {
        boolean z2 = false;
        if (this.f2765C) {
            return false;
        }
        if (this.f2769G && this.f2770H) {
            P0(menu, menuInflater);
            z2 = true;
        }
        return z2 | this.f2816x.G(menu, menuInflater);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f2798f);
        if (this.f2818z != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f2818z));
        }
        if (this.f2764B != null) {
            sb.append(" tag=");
            sb.append(this.f2764B);
        }
        sb.append(")");
        return sb.toString();
    }

    void u1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f2816x.f1();
        this.f2812t = true;
        this.f2785W = new X(this, C0(), new Runnable() { // from class: androidx.fragment.app.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f3177a.E0();
            }
        });
        View viewQ0 = Q0(layoutInflater, viewGroup, bundle);
        this.f2773K = viewQ0;
        if (viewQ0 == null) {
            if (this.f2785W.c()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f2785W = null;
            return;
        }
        this.f2785W.b();
        if (J.N0(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.f2773K + " for Fragment " + this);
        }
        androidx.lifecycle.C.a(this.f2773K, this.f2785W);
        androidx.lifecycle.D.a(this.f2773K, this.f2785W);
        O.e.a(this.f2773K, this.f2785W);
        this.f2786X.i(this.f2785W);
    }

    void v0() {
        u0();
        this.f2782T = this.f2798f;
        this.f2798f = UUID.randomUUID().toString();
        this.f2804l = false;
        this.f2805m = false;
        this.f2808p = false;
        this.f2809q = false;
        this.f2811s = false;
        this.f2813u = 0;
        this.f2814v = null;
        this.f2816x = new K();
        this.f2815w = null;
        this.f2818z = 0;
        this.f2763A = 0;
        this.f2764B = null;
        this.f2765C = false;
        this.f2766D = false;
    }

    void v1() {
        this.f2816x.H();
        this.f2784V.h(f.a.ON_DESTROY);
        this.f2789a = 0;
        this.f2771I = false;
        this.f2781S = false;
        R0();
        if (this.f2771I) {
            return;
        }
        throw new d0("Fragment " + this + " did not call through to super.onDestroy()");
    }

    void w1() {
        this.f2816x.I();
        if (this.f2773K != null && this.f2785W.S0().b().d(f.b.CREATED)) {
            this.f2785W.a(f.a.ON_DESTROY);
        }
        this.f2789a = 1;
        this.f2771I = false;
        U0();
        if (this.f2771I) {
            androidx.loader.app.a.b(this).c();
            this.f2812t = false;
        } else {
            throw new d0("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    public final boolean x0() {
        return this.f2815w != null && this.f2804l;
    }

    void x1() {
        this.f2789a = -1;
        this.f2771I = false;
        V0();
        this.f2780R = null;
        if (this.f2771I) {
            if (this.f2816x.M0()) {
                return;
            }
            this.f2816x.H();
            this.f2816x = new K();
            return;
        }
        throw new d0("Fragment " + this + " did not call through to super.onDetach()");
    }

    public final boolean y0() {
        J j2;
        return this.f2765C || ((j2 = this.f2814v) != null && j2.Q0(this.f2817y));
    }

    LayoutInflater y1(Bundle bundle) {
        LayoutInflater layoutInflaterW0 = W0(bundle);
        this.f2780R = layoutInflaterW0;
        return layoutInflaterW0;
    }

    final boolean z0() {
        return this.f2813u > 0;
    }

    void z1() {
        onLowMemory();
    }

    public static class i implements Parcelable {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        final Bundle f2846a;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i2) {
                return new i[i2];
            }
        }

        i(Bundle bundle) {
            this.f2846a = bundle;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeBundle(this.f2846a);
        }

        i(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.f2846a = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }
    }
}
