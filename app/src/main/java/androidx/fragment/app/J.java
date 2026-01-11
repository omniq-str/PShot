package androidx.fragment.app;

import B.InterfaceC0091u;
import B.InterfaceC0094x;
import L.c;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.f;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.T;
import androidx.lifecycle.f;
import androidx.savedstate.a;
import c.AbstractC0183a;
import c.C0184b;
import c.C0185c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import r.InterfaceC0589b;

/* loaded from: classes.dex */
public abstract class J {

    /* renamed from: U, reason: collision with root package name */
    private static boolean f2853U = false;

    /* renamed from: V, reason: collision with root package name */
    static boolean f2854V = true;

    /* renamed from: A, reason: collision with root package name */
    Fragment f2855A;

    /* renamed from: F, reason: collision with root package name */
    private androidx.activity.result.c f2860F;

    /* renamed from: G, reason: collision with root package name */
    private androidx.activity.result.c f2861G;

    /* renamed from: H, reason: collision with root package name */
    private androidx.activity.result.c f2862H;

    /* renamed from: J, reason: collision with root package name */
    private boolean f2864J;

    /* renamed from: K, reason: collision with root package name */
    private boolean f2865K;

    /* renamed from: L, reason: collision with root package name */
    private boolean f2866L;

    /* renamed from: M, reason: collision with root package name */
    private boolean f2867M;

    /* renamed from: N, reason: collision with root package name */
    private boolean f2868N;

    /* renamed from: O, reason: collision with root package name */
    private ArrayList f2869O;

    /* renamed from: P, reason: collision with root package name */
    private ArrayList f2870P;

    /* renamed from: Q, reason: collision with root package name */
    private ArrayList f2871Q;

    /* renamed from: R, reason: collision with root package name */
    private M f2872R;

    /* renamed from: S, reason: collision with root package name */
    private c.C0011c f2873S;

    /* renamed from: b, reason: collision with root package name */
    private boolean f2876b;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f2879e;

    /* renamed from: g, reason: collision with root package name */
    private OnBackPressedDispatcher f2881g;

    /* renamed from: x, reason: collision with root package name */
    private A f2898x;

    /* renamed from: y, reason: collision with root package name */
    private AbstractC0159w f2899y;

    /* renamed from: z, reason: collision with root package name */
    private Fragment f2900z;

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f2875a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final S f2877c = new S();

    /* renamed from: d, reason: collision with root package name */
    ArrayList f2878d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private final B f2880f = new B(this);

    /* renamed from: h, reason: collision with root package name */
    C0138a f2882h = null;

    /* renamed from: i, reason: collision with root package name */
    boolean f2883i = false;

    /* renamed from: j, reason: collision with root package name */
    private final androidx.activity.o f2884j = new b(false);

    /* renamed from: k, reason: collision with root package name */
    private final AtomicInteger f2885k = new AtomicInteger();

    /* renamed from: l, reason: collision with root package name */
    private final Map f2886l = Collections.synchronizedMap(new HashMap());

    /* renamed from: m, reason: collision with root package name */
    private final Map f2887m = Collections.synchronizedMap(new HashMap());

    /* renamed from: n, reason: collision with root package name */
    private final Map f2888n = Collections.synchronizedMap(new HashMap());

    /* renamed from: o, reason: collision with root package name */
    ArrayList f2889o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    private final C f2890p = new C(this);

    /* renamed from: q, reason: collision with root package name */
    private final CopyOnWriteArrayList f2891q = new CopyOnWriteArrayList();

    /* renamed from: r, reason: collision with root package name */
    private final A.a f2892r = new A.a() { // from class: androidx.fragment.app.D
        @Override // A.a
        public final void a(Object obj) {
            this.f2759a.X0((Configuration) obj);
        }
    };

    /* renamed from: s, reason: collision with root package name */
    private final A.a f2893s = new A.a() { // from class: androidx.fragment.app.E
        @Override // A.a
        public final void a(Object obj) {
            this.f2760a.Y0((Integer) obj);
        }
    };

    /* renamed from: t, reason: collision with root package name */
    private final A.a f2894t = new A.a() { // from class: androidx.fragment.app.F
        @Override // A.a
        public final void a(Object obj) {
            this.f2761a.Z0((q.f) obj);
        }
    };

    /* renamed from: u, reason: collision with root package name */
    private final A.a f2895u = new A.a() { // from class: androidx.fragment.app.G
        @Override // A.a
        public final void a(Object obj) {
            this.f2850a.a1((q.k) obj);
        }
    };

    /* renamed from: v, reason: collision with root package name */
    private final InterfaceC0094x f2896v = new c();

    /* renamed from: w, reason: collision with root package name */
    int f2897w = -1;

    /* renamed from: B, reason: collision with root package name */
    private AbstractC0162z f2856B = null;

    /* renamed from: C, reason: collision with root package name */
    private AbstractC0162z f2857C = new d();

    /* renamed from: D, reason: collision with root package name */
    private c0 f2858D = null;

    /* renamed from: E, reason: collision with root package name */
    private c0 f2859E = new e();

    /* renamed from: I, reason: collision with root package name */
    ArrayDeque f2863I = new ArrayDeque();

    /* renamed from: T, reason: collision with root package name */
    private Runnable f2874T = new f();

    class a implements androidx.activity.result.b {
        a() {
        }

        @Override // androidx.activity.result.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = ((Boolean) arrayList.get(i2)).booleanValue() ? 0 : -1;
            }
            k kVar = (k) J.this.f2863I.pollFirst();
            if (kVar == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = kVar.f2911a;
            int i3 = kVar.f2912b;
            Fragment fragmentI = J.this.f2877c.i(str);
            if (fragmentI != null) {
                fragmentI.h1(i3, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    class b extends androidx.activity.o {
        b(boolean z2) {
            super(z2);
        }

        @Override // androidx.activity.o
        public void c() {
            if (J.N0(3)) {
                Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = " + J.f2854V + " fragment manager " + J.this);
            }
            if (J.f2854V) {
                J.this.s();
            }
        }

        @Override // androidx.activity.o
        public void d() {
            if (J.N0(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = " + J.f2854V + " fragment manager " + J.this);
            }
            J.this.J0();
        }

        @Override // androidx.activity.o
        public void e(androidx.activity.b bVar) {
            if (J.N0(2)) {
                Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = " + J.f2854V + " fragment manager " + J.this);
            }
            J j2 = J.this;
            if (j2.f2882h != null) {
                Iterator it = j2.y(new ArrayList(Collections.singletonList(J.this.f2882h)), 0, 1).iterator();
                while (it.hasNext()) {
                    ((b0) it.next()).A(bVar);
                }
                Iterator it2 = J.this.f2889o.iterator();
                if (it2.hasNext()) {
                    android.support.v4.media.session.b.a(it2.next());
                    throw null;
                }
            }
        }

        @Override // androidx.activity.o
        public void f(androidx.activity.b bVar) {
            if (J.N0(3)) {
                Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = " + J.f2854V + " fragment manager " + J.this);
            }
            if (J.f2854V) {
                J.this.b0();
                J.this.o1();
            }
        }
    }

    class c implements InterfaceC0094x {
        c() {
        }

        @Override // B.InterfaceC0094x
        public void a(Menu menu, MenuInflater menuInflater) {
            J.this.G(menu, menuInflater);
        }

        @Override // B.InterfaceC0094x
        public void b(Menu menu) {
            J.this.S(menu);
        }

        @Override // B.InterfaceC0094x
        public boolean c(MenuItem menuItem) {
            return J.this.N(menuItem);
        }

        @Override // B.InterfaceC0094x
        public void d(Menu menu) {
            J.this.O(menu);
        }
    }

    class d extends AbstractC0162z {
        d() {
        }

        @Override // androidx.fragment.app.AbstractC0162z
        public Fragment a(ClassLoader classLoader, String str) {
            return J.this.A0().b(J.this.A0().f(), str, null);
        }
    }

    class e implements c0 {
        e() {
        }

        @Override // androidx.fragment.app.c0
        public b0 a(ViewGroup viewGroup) {
            return new C0143f(viewGroup);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            J.this.e0(true);
        }
    }

    class g implements N {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f2907a;

        g(Fragment fragment) {
            this.f2907a = fragment;
        }

        @Override // androidx.fragment.app.N
        public void a(J j2, Fragment fragment) {
            this.f2907a.K0(fragment);
        }
    }

    class h implements androidx.activity.result.b {
        h() {
        }

        @Override // androidx.activity.result.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(androidx.activity.result.a aVar) {
            k kVar = (k) J.this.f2863I.pollLast();
            if (kVar == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = kVar.f2911a;
            int i2 = kVar.f2912b;
            Fragment fragmentI = J.this.f2877c.i(str);
            if (fragmentI != null) {
                fragmentI.H0(i2, aVar.b(), aVar.a());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    class i implements androidx.activity.result.b {
        i() {
        }

        @Override // androidx.activity.result.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(androidx.activity.result.a aVar) {
            k kVar = (k) J.this.f2863I.pollFirst();
            if (kVar == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = kVar.f2911a;
            int i2 = kVar.f2912b;
            Fragment fragmentI = J.this.f2877c.i(str);
            if (fragmentI != null) {
                fragmentI.H0(i2, aVar.b(), aVar.a());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    static class j extends AbstractC0183a {
        j() {
        }

        @Override // c.AbstractC0183a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, androidx.activity.result.f fVar) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentA = fVar.a();
            if (intentA != null && (bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentA.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    fVar = new f.a(fVar.d()).b(null).c(fVar.c(), fVar.b()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", fVar);
            if (J.N0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // c.AbstractC0183a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public androidx.activity.result.a c(int i2, Intent intent) {
            return new androidx.activity.result.a(i2, intent);
        }
    }

    interface l {
        boolean a(ArrayList arrayList, ArrayList arrayList2);
    }

    private class m implements l {

        /* renamed from: a, reason: collision with root package name */
        final String f2913a;

        /* renamed from: b, reason: collision with root package name */
        final int f2914b;

        /* renamed from: c, reason: collision with root package name */
        final int f2915c;

        m(String str, int i2, int i3) {
            this.f2913a = str;
            this.f2914b = i2;
            this.f2915c = i3;
        }

        @Override // androidx.fragment.app.J.l
        public boolean a(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = J.this.f2855A;
            if (fragment == null || this.f2914b >= 0 || this.f2913a != null || !fragment.P().j1()) {
                return J.this.m1(arrayList, arrayList2, this.f2913a, this.f2914b, this.f2915c);
            }
            return false;
        }
    }

    class n implements l {
        n() {
        }

        @Override // androidx.fragment.app.J.l
        public boolean a(ArrayList arrayList, ArrayList arrayList2) {
            boolean zN1 = J.this.n1(arrayList, arrayList2);
            if (!J.this.f2889o.isEmpty() && arrayList.size() > 0) {
                ((Boolean) arrayList2.get(arrayList.size() - 1)).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    linkedHashSet.addAll(J.this.r0((C0138a) it.next()));
                }
                Iterator it2 = J.this.f2889o.iterator();
                while (it2.hasNext()) {
                    android.support.v4.media.session.b.a(it2.next());
                    Iterator it3 = linkedHashSet.iterator();
                    if (it3.hasNext()) {
                        throw null;
                    }
                }
            }
            return zN1;
        }
    }

    private void C1(Fragment fragment) {
        ViewGroup viewGroupX0 = x0(fragment);
        if (viewGroupX0 == null || fragment.R() + fragment.U() + fragment.g0() + fragment.h0() <= 0) {
            return;
        }
        int i2 = K.b.f428c;
        if (viewGroupX0.getTag(i2) == null) {
            viewGroupX0.setTag(i2, fragment);
        }
        ((Fragment) viewGroupX0.getTag(i2)).a2(fragment.f0());
    }

    private void E1() {
        Iterator it = this.f2877c.k().iterator();
        while (it.hasNext()) {
            h1((P) it.next());
        }
    }

    private void F1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new Y("FragmentManager"));
        A a2 = this.f2898x;
        if (a2 != null) {
            try {
                a2.i("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
                throw runtimeException;
            }
        }
        try {
            a0("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e3) {
            Log.e("FragmentManager", "Failed dumping state", e3);
            throw runtimeException;
        }
    }

    private void G1() {
        synchronized (this.f2875a) {
            try {
                if (!this.f2875a.isEmpty()) {
                    this.f2884j.j(true);
                    if (N0(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z2 = t0() > 0 && S0(this.f2900z);
                if (N0(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z2);
                }
                this.f2884j.j(z2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Fragment H0(View view) {
        Object tag = view.getTag(K.b.f426a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean N0(int i2) {
        return f2853U || Log.isLoggable("FragmentManager", i2);
    }

    private boolean O0(Fragment fragment) {
        return (fragment.f2769G && fragment.f2770H) || fragment.f2816x.t();
    }

    private void P(Fragment fragment) {
        if (fragment == null || !fragment.equals(j0(fragment.f2798f))) {
            return;
        }
        fragment.G1();
    }

    private boolean P0() {
        Fragment fragment = this.f2900z;
        if (fragment == null) {
            return true;
        }
        return fragment.x0() && this.f2900z.e0().P0();
    }

    private void W(int i2) {
        try {
            this.f2876b = true;
            this.f2877c.d(i2);
            e1(i2, false);
            Iterator it = x().iterator();
            while (it.hasNext()) {
                ((b0) it.next()).q();
            }
            this.f2876b = false;
            e0(true);
        } catch (Throwable th) {
            this.f2876b = false;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W0() {
        Iterator it = this.f2889o.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X0(Configuration configuration) {
        if (P0()) {
            D(configuration, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y0(Integer num) {
        if (P0() && num.intValue() == 80) {
            J(false);
        }
    }

    private void Z() {
        if (this.f2868N) {
            this.f2868N = false;
            E1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z0(q.f fVar) {
        if (P0()) {
            K(fVar.a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a1(q.k kVar) {
        if (P0()) {
            R(kVar.a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        Iterator it = x().iterator();
        while (it.hasNext()) {
            ((b0) it.next()).q();
        }
    }

    private void d0(boolean z2) {
        if (this.f2876b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f2898x == null) {
            if (!this.f2867M) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f2898x.h().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z2) {
            u();
        }
        if (this.f2869O == null) {
            this.f2869O = new ArrayList();
            this.f2870P = new ArrayList();
        }
    }

    private static void g0(ArrayList arrayList, ArrayList arrayList2, int i2, int i3) {
        while (i2 < i3) {
            C0138a c0138a = (C0138a) arrayList.get(i2);
            if (((Boolean) arrayList2.get(i2)).booleanValue()) {
                c0138a.q(-1);
                c0138a.w();
            } else {
                c0138a.q(1);
                c0138a.v();
            }
            i2++;
        }
    }

    private void h0(ArrayList arrayList, ArrayList arrayList2, int i2, int i3) {
        boolean z2 = ((C0138a) arrayList.get(i2)).f2985r;
        ArrayList arrayList3 = this.f2871Q;
        if (arrayList3 == null) {
            this.f2871Q = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.f2871Q.addAll(this.f2877c.o());
        Fragment fragmentE0 = E0();
        boolean z3 = false;
        for (int i4 = i2; i4 < i3; i4++) {
            C0138a c0138a = (C0138a) arrayList.get(i4);
            fragmentE0 = !((Boolean) arrayList2.get(i4)).booleanValue() ? c0138a.x(this.f2871Q, fragmentE0) : c0138a.A(this.f2871Q, fragmentE0);
            z3 = z3 || c0138a.f2976i;
        }
        this.f2871Q.clear();
        if (!z2 && this.f2897w >= 1) {
            for (int i5 = i2; i5 < i3; i5++) {
                Iterator it = ((C0138a) arrayList.get(i5)).f2970c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = ((T.a) it.next()).f2988b;
                    if (fragment != null && fragment.f2814v != null) {
                        this.f2877c.r(z(fragment));
                    }
                }
            }
        }
        g0(arrayList, arrayList2, i2, i3);
        boolean zBooleanValue = ((Boolean) arrayList2.get(i3 - 1)).booleanValue();
        if (z3 && !this.f2889o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(r0((C0138a) it2.next()));
            }
            if (this.f2882h == null) {
                Iterator it3 = this.f2889o.iterator();
                while (it3.hasNext()) {
                    android.support.v4.media.session.b.a(it3.next());
                    Iterator it4 = linkedHashSet.iterator();
                    if (it4.hasNext()) {
                        throw null;
                    }
                }
                Iterator it5 = this.f2889o.iterator();
                while (it5.hasNext()) {
                    android.support.v4.media.session.b.a(it5.next());
                    Iterator it6 = linkedHashSet.iterator();
                    if (it6.hasNext()) {
                        throw null;
                    }
                }
            }
        }
        for (int i6 = i2; i6 < i3; i6++) {
            C0138a c0138a2 = (C0138a) arrayList.get(i6);
            if (zBooleanValue) {
                for (int size = c0138a2.f2970c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = ((T.a) c0138a2.f2970c.get(size)).f2988b;
                    if (fragment2 != null) {
                        z(fragment2).m();
                    }
                }
            } else {
                Iterator it7 = c0138a2.f2970c.iterator();
                while (it7.hasNext()) {
                    Fragment fragment3 = ((T.a) it7.next()).f2988b;
                    if (fragment3 != null) {
                        z(fragment3).m();
                    }
                }
            }
        }
        e1(this.f2897w, true);
        for (b0 b0Var : y(arrayList, i2, i3)) {
            b0Var.D(zBooleanValue);
            b0Var.z();
            b0Var.n();
        }
        while (i2 < i3) {
            C0138a c0138a3 = (C0138a) arrayList.get(i2);
            if (((Boolean) arrayList2.get(i2)).booleanValue() && c0138a3.f3032v >= 0) {
                c0138a3.f3032v = -1;
            }
            c0138a3.z();
            i2++;
        }
        if (z3) {
            t1();
        }
    }

    private int k0(String str, int i2, boolean z2) {
        if (this.f2878d.isEmpty()) {
            return -1;
        }
        if (str == null && i2 < 0) {
            if (z2) {
                return 0;
            }
            return this.f2878d.size() - 1;
        }
        int size = this.f2878d.size() - 1;
        while (size >= 0) {
            C0138a c0138a = (C0138a) this.f2878d.get(size);
            if ((str != null && str.equals(c0138a.y())) || (i2 >= 0 && i2 == c0138a.f3032v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z2) {
            if (size == this.f2878d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C0138a c0138a2 = (C0138a) this.f2878d.get(size - 1);
            if ((str == null || !str.equals(c0138a2.y())) && (i2 < 0 || i2 != c0138a2.f3032v)) {
                return size;
            }
            size--;
        }
        return size;
    }

    private boolean l1(String str, int i2, int i3) {
        e0(false);
        d0(true);
        Fragment fragment = this.f2855A;
        if (fragment != null && i2 < 0 && str == null && fragment.P().j1()) {
            return true;
        }
        boolean zM1 = m1(this.f2869O, this.f2870P, str, i2, i3);
        if (zM1) {
            this.f2876b = true;
            try {
                r1(this.f2869O, this.f2870P);
            } finally {
                v();
            }
        }
        G1();
        Z();
        this.f2877c.b();
        return zM1;
    }

    public static J o0(View view) {
        AbstractActivityC0157u abstractActivityC0157u;
        Fragment fragmentP0 = p0(view);
        if (fragmentP0 != null) {
            if (fragmentP0.x0()) {
                return fragmentP0.P();
            }
            throw new IllegalStateException("The Fragment " + fragmentP0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                abstractActivityC0157u = null;
                break;
            }
            if (context instanceof AbstractActivityC0157u) {
                abstractActivityC0157u = (AbstractActivityC0157u) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (abstractActivityC0157u != null) {
            return abstractActivityC0157u.G1();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    static Fragment p0(View view) {
        while (view != null) {
            Fragment fragmentH0 = H0(view);
            if (fragmentH0 != null) {
                return fragmentH0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void q0() {
        Iterator it = x().iterator();
        while (it.hasNext()) {
            ((b0) it.next()).r();
        }
    }

    private void r1(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            if (!((C0138a) arrayList.get(i2)).f2985r) {
                if (i3 != i2) {
                    h0(arrayList, arrayList2, i3, i2);
                }
                i3 = i2 + 1;
                if (((Boolean) arrayList2.get(i2)).booleanValue()) {
                    while (i3 < size && ((Boolean) arrayList2.get(i3)).booleanValue() && !((C0138a) arrayList.get(i3)).f2985r) {
                        i3++;
                    }
                }
                h0(arrayList, arrayList2, i2, i3);
                i2 = i3 - 1;
            }
            i2++;
        }
        if (i3 != size) {
            h0(arrayList, arrayList2, i3, size);
        }
    }

    private boolean s0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f2875a) {
            if (this.f2875a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f2875a.size();
                boolean zA = false;
                for (int i2 = 0; i2 < size; i2++) {
                    zA |= ((l) this.f2875a.get(i2)).a(arrayList, arrayList2);
                }
                return zA;
            } finally {
                this.f2875a.clear();
                this.f2898x.h().removeCallbacks(this.f2874T);
            }
        }
    }

    private void t1() {
        if (this.f2889o.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f2889o.get(0));
        throw null;
    }

    private void u() {
        if (U0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private M u0(Fragment fragment) {
        return this.f2872R.j(fragment);
    }

    private void v() {
        this.f2876b = false;
        this.f2870P.clear();
        this.f2869O.clear();
    }

    static int v1(int i2) {
        int i3 = 4097;
        if (i2 == 4097) {
            return 8194;
        }
        if (i2 != 8194) {
            i3 = 8197;
            if (i2 == 8197) {
                return 4100;
            }
            if (i2 == 4099) {
                return 4099;
            }
            if (i2 != 4100) {
                return 0;
            }
        }
        return i3;
    }

    private void w() {
        A a2 = this.f2898x;
        if (a2 instanceof androidx.lifecycle.B ? this.f2877c.p().n() : a2.f() instanceof Activity ? !((Activity) this.f2898x.f()).isChangingConfigurations() : true) {
            Iterator it = this.f2886l.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C0140c) it.next()).f3085a.iterator();
                while (it2.hasNext()) {
                    this.f2877c.p().g((String) it2.next(), false);
                }
            }
        }
    }

    private Set x() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f2877c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((P) it.next()).k().f2772J;
            if (viewGroup != null) {
                hashSet.add(b0.v(viewGroup, F0()));
            }
        }
        return hashSet;
    }

    private ViewGroup x0(Fragment fragment) {
        ViewGroup viewGroup = fragment.f2772J;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.f2763A > 0 && this.f2899y.d()) {
            View viewC = this.f2899y.c(fragment.f2763A);
            if (viewC instanceof ViewGroup) {
                return (ViewGroup) viewC;
            }
        }
        return null;
    }

    void A(Fragment fragment) {
        if (N0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.f2766D) {
            return;
        }
        fragment.f2766D = true;
        if (fragment.f2804l) {
            if (N0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f2877c.u(fragment);
            if (O0(fragment)) {
                this.f2864J = true;
            }
            C1(fragment);
        }
    }

    public A A0() {
        return this.f2898x;
    }

    void A1(Fragment fragment, f.b bVar) {
        if (fragment.equals(j0(fragment.f2798f)) && (fragment.f2815w == null || fragment.f2814v == this)) {
            fragment.f2783U = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    void B() {
        this.f2865K = false;
        this.f2866L = false;
        this.f2872R.p(false);
        W(4);
    }

    LayoutInflater.Factory2 B0() {
        return this.f2880f;
    }

    void B1(Fragment fragment) {
        if (fragment == null || (fragment.equals(j0(fragment.f2798f)) && (fragment.f2815w == null || fragment.f2814v == this))) {
            Fragment fragment2 = this.f2855A;
            this.f2855A = fragment;
            P(fragment2);
            P(this.f2855A);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    void C() {
        this.f2865K = false;
        this.f2866L = false;
        this.f2872R.p(false);
        W(0);
    }

    C C0() {
        return this.f2890p;
    }

    void D(Configuration configuration, boolean z2) {
        if (z2 && (this.f2898x instanceof InterfaceC0589b)) {
            F1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f2877c.o()) {
            if (fragment != null) {
                fragment.q1(configuration);
                if (z2) {
                    fragment.f2816x.D(configuration, true);
                }
            }
        }
    }

    Fragment D0() {
        return this.f2900z;
    }

    void D1(Fragment fragment) {
        if (N0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.f2765C) {
            fragment.f2765C = false;
            fragment.f2779Q = !fragment.f2779Q;
        }
    }

    boolean E(MenuItem menuItem) {
        if (this.f2897w < 1) {
            return false;
        }
        for (Fragment fragment : this.f2877c.o()) {
            if (fragment != null && fragment.r1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public Fragment E0() {
        return this.f2855A;
    }

    void F() {
        this.f2865K = false;
        this.f2866L = false;
        this.f2872R.p(false);
        W(1);
    }

    c0 F0() {
        c0 c0Var = this.f2858D;
        if (c0Var != null) {
            return c0Var;
        }
        Fragment fragment = this.f2900z;
        return fragment != null ? fragment.f2814v.F0() : this.f2859E;
    }

    boolean G(Menu menu, MenuInflater menuInflater) {
        if (this.f2897w < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z2 = false;
        for (Fragment fragment : this.f2877c.o()) {
            if (fragment != null && R0(fragment) && fragment.t1(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z2 = true;
            }
        }
        if (this.f2879e != null) {
            for (int i2 = 0; i2 < this.f2879e.size(); i2++) {
                Fragment fragment2 = (Fragment) this.f2879e.get(i2);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.T0();
                }
            }
        }
        this.f2879e = arrayList;
        return z2;
    }

    public c.C0011c G0() {
        return this.f2873S;
    }

    void H() {
        this.f2867M = true;
        e0(true);
        b0();
        w();
        W(-1);
        Object obj = this.f2898x;
        if (obj instanceof r.c) {
            ((r.c) obj).m0(this.f2893s);
        }
        Object obj2 = this.f2898x;
        if (obj2 instanceof InterfaceC0589b) {
            ((InterfaceC0589b) obj2).z0(this.f2892r);
        }
        Object obj3 = this.f2898x;
        if (obj3 instanceof q.i) {
            ((q.i) obj3).h0(this.f2894t);
        }
        Object obj4 = this.f2898x;
        if (obj4 instanceof q.j) {
            ((q.j) obj4).j0(this.f2895u);
        }
        Object obj5 = this.f2898x;
        if ((obj5 instanceof InterfaceC0091u) && this.f2900z == null) {
            ((InterfaceC0091u) obj5).D0(this.f2896v);
        }
        this.f2898x = null;
        this.f2899y = null;
        this.f2900z = null;
        if (this.f2881g != null) {
            this.f2884j.h();
            this.f2881g = null;
        }
        androidx.activity.result.c cVar = this.f2860F;
        if (cVar != null) {
            cVar.c();
            this.f2861G.c();
            this.f2862H.c();
        }
    }

    void I() {
        W(1);
    }

    androidx.lifecycle.A I0(Fragment fragment) {
        return this.f2872R.m(fragment);
    }

    void J(boolean z2) {
        if (z2 && (this.f2898x instanceof r.c)) {
            F1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f2877c.o()) {
            if (fragment != null) {
                fragment.z1();
                if (z2) {
                    fragment.f2816x.J(true);
                }
            }
        }
    }

    void J0() {
        this.f2883i = true;
        e0(true);
        this.f2883i = false;
        if (!f2854V || this.f2882h == null) {
            if (this.f2884j.g()) {
                if (N0(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                j1();
                return;
            } else {
                if (N0(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                this.f2881g.k();
                return;
            }
        }
        if (!this.f2889o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(r0(this.f2882h));
            Iterator it = this.f2889o.iterator();
            while (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                Iterator it2 = linkedHashSet.iterator();
                if (it2.hasNext()) {
                    throw null;
                }
            }
        }
        Iterator it3 = this.f2882h.f2970c.iterator();
        while (it3.hasNext()) {
            Fragment fragment = ((T.a) it3.next()).f2988b;
            if (fragment != null) {
                fragment.f2806n = false;
            }
        }
        Iterator it4 = y(new ArrayList(Collections.singletonList(this.f2882h)), 0, 1).iterator();
        while (it4.hasNext()) {
            ((b0) it4.next()).f();
        }
        Iterator it5 = this.f2882h.f2970c.iterator();
        while (it5.hasNext()) {
            Fragment fragment2 = ((T.a) it5.next()).f2988b;
            if (fragment2 != null && fragment2.f2772J == null) {
                z(fragment2).m();
            }
        }
        this.f2882h = null;
        G1();
        if (N0(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + this.f2884j.g() + " for  FragmentManager " + this);
        }
    }

    void K(boolean z2, boolean z3) {
        if (z3 && (this.f2898x instanceof q.i)) {
            F1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f2877c.o()) {
            if (fragment != null) {
                fragment.A1(z2);
                if (z3) {
                    fragment.f2816x.K(z2, true);
                }
            }
        }
    }

    void K0(Fragment fragment) {
        if (N0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.f2765C) {
            return;
        }
        fragment.f2765C = true;
        fragment.f2779Q = true ^ fragment.f2779Q;
        C1(fragment);
    }

    void L(Fragment fragment) {
        Iterator it = this.f2891q.iterator();
        while (it.hasNext()) {
            ((N) it.next()).a(this, fragment);
        }
    }

    void L0(Fragment fragment) {
        if (fragment.f2804l && O0(fragment)) {
            this.f2864J = true;
        }
    }

    void M() {
        for (Fragment fragment : this.f2877c.l()) {
            if (fragment != null) {
                fragment.X0(fragment.y0());
                fragment.f2816x.M();
            }
        }
    }

    public boolean M0() {
        return this.f2867M;
    }

    boolean N(MenuItem menuItem) {
        if (this.f2897w < 1) {
            return false;
        }
        for (Fragment fragment : this.f2877c.o()) {
            if (fragment != null && fragment.B1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void O(Menu menu) {
        if (this.f2897w < 1) {
            return;
        }
        for (Fragment fragment : this.f2877c.o()) {
            if (fragment != null) {
                fragment.C1(menu);
            }
        }
    }

    void Q() {
        W(5);
    }

    boolean Q0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.y0();
    }

    void R(boolean z2, boolean z3) {
        if (z3 && (this.f2898x instanceof q.j)) {
            F1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f2877c.o()) {
            if (fragment != null) {
                fragment.E1(z2);
                if (z3) {
                    fragment.f2816x.R(z2, true);
                }
            }
        }
    }

    boolean R0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.A0();
    }

    boolean S(Menu menu) {
        boolean z2 = false;
        if (this.f2897w < 1) {
            return false;
        }
        for (Fragment fragment : this.f2877c.o()) {
            if (fragment != null && R0(fragment) && fragment.F1(menu)) {
                z2 = true;
            }
        }
        return z2;
    }

    boolean S0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        J j2 = fragment.f2814v;
        return fragment.equals(j2.E0()) && S0(j2.f2900z);
    }

    void T() {
        G1();
        P(this.f2855A);
    }

    boolean T0(int i2) {
        return this.f2897w >= i2;
    }

    void U() {
        this.f2865K = false;
        this.f2866L = false;
        this.f2872R.p(false);
        W(7);
    }

    public boolean U0() {
        return this.f2865K || this.f2866L;
    }

    void V() {
        this.f2865K = false;
        this.f2866L = false;
        this.f2872R.p(false);
        W(5);
    }

    void X() {
        this.f2866L = true;
        this.f2872R.p(true);
        W(4);
    }

    void Y() {
        W(2);
    }

    public void a0(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        this.f2877c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.f2879e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment = (Fragment) this.f2879e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        int size2 = this.f2878d.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size2; i3++) {
                C0138a c0138a = (C0138a) this.f2878d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(c0138a.toString());
                c0138a.t(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f2885k.get());
        synchronized (this.f2875a) {
            try {
                int size3 = this.f2875a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size3; i4++) {
                        l lVar = (l) this.f2875a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(lVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f2898x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f2899y);
        if (this.f2900z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f2900z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f2897w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f2865K);
        printWriter.print(" mStopped=");
        printWriter.print(this.f2866L);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f2867M);
        if (this.f2864J) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f2864J);
        }
    }

    void b1(Fragment fragment, String[] strArr, int i2) {
        if (this.f2862H == null) {
            this.f2898x.l(fragment, strArr, i2);
            return;
        }
        this.f2863I.addLast(new k(fragment.f2798f, i2));
        this.f2862H.a(strArr);
    }

    void c0(l lVar, boolean z2) {
        if (!z2) {
            if (this.f2898x == null) {
                if (!this.f2867M) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            u();
        }
        synchronized (this.f2875a) {
            try {
                if (this.f2898x == null) {
                    if (!z2) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f2875a.add(lVar);
                    y1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void c1(Fragment fragment, Intent intent, int i2, Bundle bundle) {
        if (this.f2860F == null) {
            this.f2898x.m(fragment, intent, i2, bundle);
            return;
        }
        this.f2863I.addLast(new k(fragment.f2798f, i2));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f2860F.a(intent);
    }

    void d1(Fragment fragment, IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        Intent intent2;
        if (this.f2861G == null) {
            this.f2898x.n(fragment, intentSender, i2, intent, i3, i4, i5, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent2 = new Intent();
                intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            } else {
                intent2 = intent;
            }
            if (N0(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent2 + " for fragment " + fragment);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        } else {
            intent2 = intent;
        }
        androidx.activity.result.f fVarA = new f.a(intentSender).b(intent2).c(i4, i3).a();
        this.f2863I.addLast(new k(fragment.f2798f, i2));
        if (N0(2)) {
            Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
        }
        this.f2861G.a(fVarA);
    }

    boolean e0(boolean z2) {
        C0138a c0138a;
        d0(z2);
        boolean z3 = false;
        if (!this.f2883i && (c0138a = this.f2882h) != null) {
            c0138a.f3031u = false;
            c0138a.r();
            if (N0(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f2882h + " as part of execPendingActions for actions " + this.f2875a);
            }
            this.f2882h.s(false, false);
            this.f2875a.add(0, this.f2882h);
            Iterator it = this.f2882h.f2970c.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((T.a) it.next()).f2988b;
                if (fragment != null) {
                    fragment.f2806n = false;
                }
            }
            this.f2882h = null;
        }
        while (s0(this.f2869O, this.f2870P)) {
            z3 = true;
            this.f2876b = true;
            try {
                r1(this.f2869O, this.f2870P);
            } finally {
                v();
            }
        }
        G1();
        Z();
        this.f2877c.b();
        return z3;
    }

    void e1(int i2, boolean z2) {
        A a2;
        if (this.f2898x == null && i2 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z2 || i2 != this.f2897w) {
            this.f2897w = i2;
            this.f2877c.t();
            E1();
            if (this.f2864J && (a2 = this.f2898x) != null && this.f2897w == 7) {
                a2.o();
                this.f2864J = false;
            }
        }
    }

    void f0(l lVar, boolean z2) {
        if (z2 && (this.f2898x == null || this.f2867M)) {
            return;
        }
        d0(z2);
        C0138a c0138a = this.f2882h;
        boolean z3 = false;
        if (c0138a != null) {
            c0138a.f3031u = false;
            c0138a.r();
            if (N0(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f2882h + " as part of execSingleAction for action " + lVar);
            }
            this.f2882h.s(false, false);
            boolean zA = this.f2882h.a(this.f2869O, this.f2870P);
            Iterator it = this.f2882h.f2970c.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((T.a) it.next()).f2988b;
                if (fragment != null) {
                    fragment.f2806n = false;
                }
            }
            this.f2882h = null;
            z3 = zA;
        }
        boolean zA2 = lVar.a(this.f2869O, this.f2870P);
        if (z3 || zA2) {
            this.f2876b = true;
            try {
                r1(this.f2869O, this.f2870P);
            } finally {
                v();
            }
        }
        G1();
        Z();
        this.f2877c.b();
    }

    void f1() {
        if (this.f2898x == null) {
            return;
        }
        this.f2865K = false;
        this.f2866L = false;
        this.f2872R.p(false);
        for (Fragment fragment : this.f2877c.o()) {
            if (fragment != null) {
                fragment.F0();
            }
        }
    }

    public final void g1(C0160x c0160x) {
        View view;
        for (P p2 : this.f2877c.k()) {
            Fragment fragmentK = p2.k();
            if (fragmentK.f2763A == c0160x.getId() && (view = fragmentK.f2773K) != null && view.getParent() == null) {
                fragmentK.f2772J = c0160x;
                p2.b();
                p2.m();
            }
        }
    }

    void h1(P p2) {
        Fragment fragmentK = p2.k();
        if (fragmentK.f2774L) {
            if (this.f2876b) {
                this.f2868N = true;
            } else {
                fragmentK.f2774L = false;
                p2.m();
            }
        }
    }

    public boolean i0() {
        boolean zE0 = e0(true);
        q0();
        return zE0;
    }

    void i1(int i2, int i3, boolean z2) {
        if (i2 >= 0) {
            c0(new m(null, i2, i3), z2);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i2);
    }

    Fragment j0(String str) {
        return this.f2877c.f(str);
    }

    public boolean j1() {
        return l1(null, -1, 0);
    }

    void k(C0138a c0138a) {
        this.f2878d.add(c0138a);
    }

    public boolean k1(int i2, int i3) {
        if (i2 >= 0) {
            return l1(null, i2, i3);
        }
        throw new IllegalArgumentException("Bad id: " + i2);
    }

    P l(Fragment fragment) {
        String str = fragment.f2782T;
        if (str != null) {
            L.c.f(fragment, str);
        }
        if (N0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        P pZ = z(fragment);
        fragment.f2814v = this;
        this.f2877c.r(pZ);
        if (!fragment.f2766D) {
            this.f2877c.a(fragment);
            fragment.f2805m = false;
            if (fragment.f2773K == null) {
                fragment.f2779Q = false;
            }
            if (O0(fragment)) {
                this.f2864J = true;
            }
        }
        return pZ;
    }

    public Fragment l0(int i2) {
        return this.f2877c.g(i2);
    }

    public void m(N n2) {
        this.f2891q.add(n2);
    }

    public Fragment m0(String str) {
        return this.f2877c.h(str);
    }

    boolean m1(ArrayList arrayList, ArrayList arrayList2, String str, int i2, int i3) {
        int iK0 = k0(str, i2, (i3 & 1) != 0);
        if (iK0 < 0) {
            return false;
        }
        for (int size = this.f2878d.size() - 1; size >= iK0; size--) {
            arrayList.add((C0138a) this.f2878d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    void n(Fragment fragment) {
        this.f2872R.e(fragment);
    }

    Fragment n0(String str) {
        return this.f2877c.i(str);
    }

    boolean n1(ArrayList arrayList, ArrayList arrayList2) {
        if (N0(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + this.f2875a);
        }
        if (this.f2878d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            return false;
        }
        ArrayList arrayList3 = this.f2878d;
        C0138a c0138a = (C0138a) arrayList3.get(arrayList3.size() - 1);
        this.f2882h = c0138a;
        Iterator it = c0138a.f2970c.iterator();
        while (it.hasNext()) {
            Fragment fragment = ((T.a) it.next()).f2988b;
            if (fragment != null) {
                fragment.f2806n = true;
            }
        }
        return m1(arrayList, arrayList2, null, -1, 0);
    }

    int o() {
        return this.f2885k.getAndIncrement();
    }

    void o1() {
        c0(new n(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void p(A a2, AbstractC0159w abstractC0159w, Fragment fragment) {
        String str;
        if (this.f2898x != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f2898x = a2;
        this.f2899y = abstractC0159w;
        this.f2900z = fragment;
        if (fragment != null) {
            m(new g(fragment));
        } else if (a2 instanceof N) {
            m((N) a2);
        }
        if (this.f2900z != null) {
            G1();
        }
        if (a2 instanceof androidx.activity.q) {
            androidx.activity.q qVar = (androidx.activity.q) a2;
            OnBackPressedDispatcher onBackPressedDispatcherZ = qVar.z();
            this.f2881g = onBackPressedDispatcherZ;
            androidx.lifecycle.k kVar = qVar;
            if (fragment != null) {
                kVar = fragment;
            }
            onBackPressedDispatcherZ.h(kVar, this.f2884j);
        }
        if (fragment != null) {
            this.f2872R = fragment.f2814v.u0(fragment);
        } else if (a2 instanceof androidx.lifecycle.B) {
            this.f2872R = M.k(((androidx.lifecycle.B) a2).C0());
        } else {
            this.f2872R = new M(false);
        }
        this.f2872R.p(U0());
        this.f2877c.A(this.f2872R);
        Object obj = this.f2898x;
        if ((obj instanceof O.d) && fragment == null) {
            androidx.savedstate.a aVarC = ((O.d) obj).C();
            aVarC.h("android:support:fragments", new a.c() { // from class: androidx.fragment.app.H
                @Override // androidx.savedstate.a.c
                public final Bundle a() {
                    return this.f2851a.V0();
                }
            });
            Bundle bundleB = aVarC.b("android:support:fragments");
            if (bundleB != null) {
                u1(bundleB);
            }
        }
        Object obj2 = this.f2898x;
        if (obj2 instanceof androidx.activity.result.e) {
            androidx.activity.result.d dVarS = ((androidx.activity.result.e) obj2).S();
            if (fragment != null) {
                str = fragment.f2798f + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f2860F = dVarS.i(str2 + "StartActivityForResult", new C0185c(), new h());
            this.f2861G = dVarS.i(str2 + "StartIntentSenderForResult", new j(), new i());
            this.f2862H = dVarS.i(str2 + "RequestPermissions", new C0184b(), new a());
        }
        Object obj3 = this.f2898x;
        if (obj3 instanceof InterfaceC0589b) {
            ((InterfaceC0589b) obj3).L0(this.f2892r);
        }
        Object obj4 = this.f2898x;
        if (obj4 instanceof r.c) {
            ((r.c) obj4).Z(this.f2893s);
        }
        Object obj5 = this.f2898x;
        if (obj5 instanceof q.i) {
            ((q.i) obj5).E(this.f2894t);
        }
        Object obj6 = this.f2898x;
        if (obj6 instanceof q.j) {
            ((q.j) obj6).J(this.f2895u);
        }
        Object obj7 = this.f2898x;
        if ((obj7 instanceof InterfaceC0091u) && fragment == null) {
            ((InterfaceC0091u) obj7).R(this.f2896v);
        }
    }

    public void p1(Bundle bundle, String str, Fragment fragment) {
        if (fragment.f2814v != this) {
            F1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.f2798f);
    }

    void q(Fragment fragment) {
        if (N0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.f2766D) {
            fragment.f2766D = false;
            if (fragment.f2804l) {
                return;
            }
            this.f2877c.a(fragment);
            if (N0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (O0(fragment)) {
                this.f2864J = true;
            }
        }
    }

    void q1(Fragment fragment) {
        if (N0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.f2813u);
        }
        boolean zZ0 = fragment.z0();
        if (fragment.f2766D && zZ0) {
            return;
        }
        this.f2877c.u(fragment);
        if (O0(fragment)) {
            this.f2864J = true;
        }
        fragment.f2805m = true;
        C1(fragment);
    }

    public T r() {
        return new C0138a(this);
    }

    Set r0(C0138a c0138a) {
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < c0138a.f2970c.size(); i2++) {
            Fragment fragment = ((T.a) c0138a.f2970c.get(i2)).f2988b;
            if (fragment != null && c0138a.f2976i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    void s() {
        if (N0(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + this.f2882h);
        }
        C0138a c0138a = this.f2882h;
        if (c0138a != null) {
            c0138a.f3031u = false;
            c0138a.r();
            this.f2882h.n(true, new Runnable() { // from class: androidx.fragment.app.I
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2852a.W0();
                }
            });
            this.f2882h.g();
            this.f2883i = true;
            i0();
            this.f2883i = false;
            this.f2882h = null;
        }
    }

    void s1(Fragment fragment) {
        this.f2872R.o(fragment);
    }

    boolean t() {
        boolean zO0 = false;
        for (Fragment fragment : this.f2877c.l()) {
            if (fragment != null) {
                zO0 = O0(fragment);
            }
            if (zO0) {
                return true;
            }
        }
        return false;
    }

    public int t0() {
        return this.f2878d.size() + (this.f2882h != null ? 1 : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f2900z;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f2900z)));
            sb.append("}");
        } else {
            A a2 = this.f2898x;
            if (a2 != null) {
                sb.append(a2.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f2898x)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    void u1(Parcelable parcelable) {
        P p2;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f2898x.f().getClassLoader());
                this.f2887m.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f2898x.f().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f2877c.x(map);
        L l2 = (L) bundle3.getParcelable("state");
        if (l2 == null) {
            return;
        }
        this.f2877c.v();
        Iterator it = l2.f2918a.iterator();
        while (it.hasNext()) {
            Bundle bundleB = this.f2877c.B((String) it.next(), null);
            if (bundleB != null) {
                Fragment fragmentI = this.f2872R.i(((O) bundleB.getParcelable("state")).f2935b);
                if (fragmentI != null) {
                    if (N0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentI);
                    }
                    p2 = new P(this.f2890p, this.f2877c, fragmentI, bundleB);
                } else {
                    p2 = new P(this.f2890p, this.f2877c, this.f2898x.f().getClassLoader(), y0(), bundleB);
                }
                Fragment fragmentK = p2.k();
                fragmentK.f2791b = bundleB;
                fragmentK.f2814v = this;
                if (N0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentK.f2798f + "): " + fragmentK);
                }
                p2.o(this.f2898x.f().getClassLoader());
                this.f2877c.r(p2);
                p2.t(this.f2897w);
            }
        }
        for (Fragment fragment : this.f2872R.l()) {
            if (!this.f2877c.c(fragment.f2798f)) {
                if (N0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + l2.f2918a);
                }
                this.f2872R.o(fragment);
                fragment.f2814v = this;
                P p3 = new P(this.f2890p, this.f2877c, fragment);
                p3.t(1);
                p3.m();
                fragment.f2805m = true;
                p3.m();
            }
        }
        this.f2877c.w(l2.f2919b);
        if (l2.f2920c != null) {
            this.f2878d = new ArrayList(l2.f2920c.length);
            int i2 = 0;
            while (true) {
                C0139b[] c0139bArr = l2.f2920c;
                if (i2 >= c0139bArr.length) {
                    break;
                }
                C0138a c0138aB = c0139bArr[i2].b(this);
                if (N0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i2 + " (index " + c0138aB.f3032v + "): " + c0138aB);
                    PrintWriter printWriter = new PrintWriter(new Y("FragmentManager"));
                    c0138aB.u("  ", printWriter, false);
                    printWriter.close();
                }
                this.f2878d.add(c0138aB);
                i2++;
            }
        } else {
            this.f2878d = new ArrayList();
        }
        this.f2885k.set(l2.f2921d);
        String str3 = l2.f2922e;
        if (str3 != null) {
            Fragment fragmentJ0 = j0(str3);
            this.f2855A = fragmentJ0;
            P(fragmentJ0);
        }
        ArrayList arrayList = l2.f2923f;
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                this.f2886l.put((String) arrayList.get(i3), (C0140c) l2.f2924g.get(i3));
            }
        }
        this.f2863I = new ArrayDeque(l2.f2925h);
    }

    AbstractC0159w v0() {
        return this.f2899y;
    }

    public Fragment w0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentJ0 = j0(string);
        if (fragmentJ0 == null) {
            F1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return fragmentJ0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w1, reason: merged with bridge method [inline-methods] */
    public Bundle V0() {
        C0139b[] c0139bArr;
        Bundle bundle = new Bundle();
        q0();
        b0();
        e0(true);
        this.f2865K = true;
        this.f2872R.p(true);
        ArrayList arrayListY = this.f2877c.y();
        HashMap mapM = this.f2877c.m();
        if (!mapM.isEmpty()) {
            ArrayList arrayListZ = this.f2877c.z();
            int size = this.f2878d.size();
            if (size > 0) {
                c0139bArr = new C0139b[size];
                for (int i2 = 0; i2 < size; i2++) {
                    c0139bArr[i2] = new C0139b((C0138a) this.f2878d.get(i2));
                    if (N0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i2 + ": " + this.f2878d.get(i2));
                    }
                }
            } else {
                c0139bArr = null;
            }
            L l2 = new L();
            l2.f2918a = arrayListY;
            l2.f2919b = arrayListZ;
            l2.f2920c = c0139bArr;
            l2.f2921d = this.f2885k.get();
            Fragment fragment = this.f2855A;
            if (fragment != null) {
                l2.f2922e = fragment.f2798f;
            }
            l2.f2923f.addAll(this.f2886l.keySet());
            l2.f2924g.addAll(this.f2886l.values());
            l2.f2925h = new ArrayList(this.f2863I);
            bundle.putParcelable("state", l2);
            for (String str : this.f2887m.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.f2887m.get(str));
            }
            for (String str2 : mapM.keySet()) {
                bundle.putBundle("fragment_" + str2, (Bundle) mapM.get(str2));
            }
        } else if (N0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
        }
        return bundle;
    }

    public Fragment.i x1(Fragment fragment) {
        P pN = this.f2877c.n(fragment.f2798f);
        if (pN == null || !pN.k().equals(fragment)) {
            F1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return pN.q();
    }

    Set y(ArrayList arrayList, int i2, int i3) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i2 < i3) {
            Iterator it = ((C0138a) arrayList.get(i2)).f2970c.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((T.a) it.next()).f2988b;
                if (fragment != null && (viewGroup = fragment.f2772J) != null) {
                    hashSet.add(b0.u(viewGroup, this));
                }
            }
            i2++;
        }
        return hashSet;
    }

    public AbstractC0162z y0() {
        AbstractC0162z abstractC0162z = this.f2856B;
        if (abstractC0162z != null) {
            return abstractC0162z;
        }
        Fragment fragment = this.f2900z;
        return fragment != null ? fragment.f2814v.y0() : this.f2857C;
    }

    void y1() {
        synchronized (this.f2875a) {
            try {
                if (this.f2875a.size() == 1) {
                    this.f2898x.h().removeCallbacks(this.f2874T);
                    this.f2898x.h().post(this.f2874T);
                    G1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    P z(Fragment fragment) {
        P pN = this.f2877c.n(fragment.f2798f);
        if (pN != null) {
            return pN;
        }
        P p2 = new P(this.f2890p, this.f2877c, fragment);
        p2.o(this.f2898x.f().getClassLoader());
        p2.t(this.f2897w);
        return p2;
    }

    public List z0() {
        return this.f2877c.o();
    }

    void z1(Fragment fragment, boolean z2) {
        ViewGroup viewGroupX0 = x0(fragment);
        if (viewGroupX0 == null || !(viewGroupX0 instanceof C0160x)) {
            return;
        }
        ((C0160x) viewGroupX0).setDrawDisappearingViewsLast(!z2);
    }

    static class k implements Parcelable {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        String f2911a;

        /* renamed from: b, reason: collision with root package name */
        int f2912b;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public k[] newArray(int i2) {
                return new k[i2];
            }
        }

        k(String str, int i2) {
            this.f2911a = str;
            this.f2912b = i2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.f2911a);
            parcel.writeInt(this.f2912b);
        }

        k(Parcel parcel) {
            this.f2911a = parcel.readString();
            this.f2912b = parcel.readInt();
        }
    }
}
