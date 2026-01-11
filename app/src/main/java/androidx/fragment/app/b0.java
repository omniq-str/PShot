package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import t0.C0648i;

/* loaded from: classes.dex */
public abstract class b0 {

    /* renamed from: g, reason: collision with root package name */
    public static final a f3050g = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final ViewGroup f3051a;

    /* renamed from: b, reason: collision with root package name */
    private final List f3052b;

    /* renamed from: c, reason: collision with root package name */
    private final List f3053c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3054d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f3055e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f3056f;

    public static final class a {
        public /* synthetic */ a(B0.e eVar) {
            this();
        }

        public final b0 a(ViewGroup viewGroup, J j2) {
            B0.i.e(viewGroup, "container");
            B0.i.e(j2, "fragmentManager");
            c0 c0VarF0 = j2.F0();
            B0.i.d(c0VarF0, "fragmentManager.specialEffectsControllerFactory");
            return b(viewGroup, c0VarF0);
        }

        public final b0 b(ViewGroup viewGroup, c0 c0Var) {
            B0.i.e(viewGroup, "container");
            B0.i.e(c0Var, "factory");
            int i2 = K.b.f427b;
            Object tag = viewGroup.getTag(i2);
            if (tag instanceof b0) {
                return (b0) tag;
            }
            b0 b0VarA = c0Var.a(viewGroup);
            B0.i.d(b0VarA, "factory.createController(container)");
            viewGroup.setTag(i2, b0VarA);
            return b0VarA;
        }

        private a() {
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final boolean f3057a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f3058b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f3059c;

        public final void a(ViewGroup viewGroup) {
            B0.i.e(viewGroup, "container");
            if (!this.f3059c) {
                c(viewGroup);
            }
            this.f3059c = true;
        }

        public boolean b() {
            return this.f3057a;
        }

        public abstract void c(ViewGroup viewGroup);

        public abstract void d(ViewGroup viewGroup);

        public void e(androidx.activity.b bVar, ViewGroup viewGroup) {
            B0.i.e(bVar, "backEvent");
            B0.i.e(viewGroup, "container");
        }

        public void f(ViewGroup viewGroup) {
            B0.i.e(viewGroup, "container");
        }

        public final void g(ViewGroup viewGroup) {
            B0.i.e(viewGroup, "container");
            if (!this.f3058b) {
                f(viewGroup);
            }
            this.f3058b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends d {

        /* renamed from: l, reason: collision with root package name */
        private final P f3060l;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(d.b bVar, d.a aVar, P p2) {
            B0.i.e(bVar, "finalState");
            B0.i.e(aVar, "lifecycleImpact");
            B0.i.e(p2, "fragmentStateManager");
            Fragment fragmentK = p2.k();
            B0.i.d(fragmentK, "fragmentStateManager.fragment");
            super(bVar, aVar, fragmentK);
            this.f3060l = p2;
        }

        @Override // androidx.fragment.app.b0.d
        public void d() {
            super.d();
            h().f2806n = false;
            this.f3060l.m();
        }

        @Override // androidx.fragment.app.b0.d
        public void p() {
            if (n()) {
                return;
            }
            super.p();
            if (i() != d.a.ADDING) {
                if (i() == d.a.REMOVING) {
                    Fragment fragmentK = this.f3060l.k();
                    B0.i.d(fragmentK, "fragmentStateManager.fragment");
                    View viewQ1 = fragmentK.Q1();
                    B0.i.d(viewQ1, "fragment.requireView()");
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewQ1.findFocus() + " on view " + viewQ1 + " for Fragment " + fragmentK);
                    }
                    viewQ1.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragmentK2 = this.f3060l.k();
            B0.i.d(fragmentK2, "fragmentStateManager.fragment");
            View viewFindFocus = fragmentK2.f2773K.findFocus();
            if (viewFindFocus != null) {
                fragmentK2.W1(viewFindFocus);
                if (J.N0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragmentK2);
                }
            }
            View viewQ12 = h().Q1();
            B0.i.d(viewQ12, "this.fragment.requireView()");
            if (viewQ12.getParent() == null) {
                if (J.N0(2)) {
                    Log.v("FragmentManager", "Adding fragment " + fragmentK2 + " view " + viewQ12 + " to container in onStart");
                }
                this.f3060l.b();
                viewQ12.setAlpha(0.0f);
            }
            if (viewQ12.getAlpha() == 0.0f && viewQ12.getVisibility() == 0) {
                if (J.N0(2)) {
                    Log.v("FragmentManager", "Making view " + viewQ12 + " INVISIBLE in onStart");
                }
                viewQ12.setVisibility(4);
            }
            viewQ12.setAlpha(fragmentK2.i0());
            if (J.N0(2)) {
                Log.v("FragmentManager", "Setting view alpha to " + fragmentK2.i0() + " in onStart");
            }
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private b f3061a;

        /* renamed from: b, reason: collision with root package name */
        private a f3062b;

        /* renamed from: c, reason: collision with root package name */
        private final Fragment f3063c;

        /* renamed from: d, reason: collision with root package name */
        private final List f3064d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f3065e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f3066f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f3067g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f3068h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f3069i;

        /* renamed from: j, reason: collision with root package name */
        private final List f3070j;

        /* renamed from: k, reason: collision with root package name */
        private final List f3071k;

        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* renamed from: a, reason: collision with root package name */
            public static final a f3076a = new a(null);

            public static final class a {
                public /* synthetic */ a(B0.e eVar) {
                    this();
                }

                public final b a(View view) {
                    B0.i.e(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? b.INVISIBLE : b(view.getVisibility());
                }

                public final b b(int i2) {
                    if (i2 == 0) {
                        return b.VISIBLE;
                    }
                    if (i2 == 4) {
                        return b.INVISIBLE;
                    }
                    if (i2 == 8) {
                        return b.GONE;
                    }
                    throw new IllegalArgumentException("Unknown visibility " + i2);
                }

                private a() {
                }
            }

            /* renamed from: androidx.fragment.app.b0$d$b$b, reason: collision with other inner class name */
            public /* synthetic */ class C0033b {

                /* renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f3082a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f3082a = iArr;
                }
            }

            public static final b e(int i2) {
                return f3076a.b(i2);
            }

            public final void d(View view, ViewGroup viewGroup) {
                B0.i.e(view, "view");
                B0.i.e(viewGroup, "container");
                if (J.N0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Calling apply state");
                }
                int i2 = C0033b.f3082a[ordinal()];
                if (i2 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup2 != null) {
                        if (J.N0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup2);
                        }
                        viewGroup2.removeView(view);
                        return;
                    }
                    return;
                }
                if (i2 == 2) {
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    ViewParent parent2 = view.getParent();
                    if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                        if (J.N0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + viewGroup);
                        }
                        viewGroup.addView(view);
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i2 == 3) {
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i2 != 4) {
                    return;
                }
                if (J.N0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        public /* synthetic */ class c {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f3083a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f3083a = iArr;
            }
        }

        public d(b bVar, a aVar, Fragment fragment) {
            B0.i.e(bVar, "finalState");
            B0.i.e(aVar, "lifecycleImpact");
            B0.i.e(fragment, "fragment");
            this.f3061a = bVar;
            this.f3062b = aVar;
            this.f3063c = fragment;
            this.f3064d = new ArrayList();
            this.f3069i = true;
            ArrayList arrayList = new ArrayList();
            this.f3070j = arrayList;
            this.f3071k = arrayList;
        }

        public final void a(Runnable runnable) {
            B0.i.e(runnable, "listener");
            this.f3064d.add(runnable);
        }

        public final void b(b bVar) {
            B0.i.e(bVar, "effect");
            this.f3070j.add(bVar);
        }

        public final void c(ViewGroup viewGroup) {
            B0.i.e(viewGroup, "container");
            this.f3068h = false;
            if (this.f3065e) {
                return;
            }
            this.f3065e = true;
            if (this.f3070j.isEmpty()) {
                d();
                return;
            }
            Iterator it = u0.k.q(this.f3071k).iterator();
            while (it.hasNext()) {
                ((b) it.next()).a(viewGroup);
            }
        }

        public void d() {
            this.f3068h = false;
            if (this.f3066f) {
                return;
            }
            if (J.N0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f3066f = true;
            Iterator it = this.f3064d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void e(b bVar) {
            B0.i.e(bVar, "effect");
            if (this.f3070j.remove(bVar) && this.f3070j.isEmpty()) {
                d();
            }
        }

        public final List f() {
            return this.f3071k;
        }

        public final b g() {
            return this.f3061a;
        }

        public final Fragment h() {
            return this.f3063c;
        }

        public final a i() {
            return this.f3062b;
        }

        public final boolean j() {
            return this.f3069i;
        }

        public final boolean k() {
            return this.f3065e;
        }

        public final boolean l() {
            return this.f3066f;
        }

        public final boolean m() {
            return this.f3067g;
        }

        public final boolean n() {
            return this.f3068h;
        }

        public final void o(b bVar, a aVar) {
            B0.i.e(bVar, "finalState");
            B0.i.e(aVar, "lifecycleImpact");
            int i2 = c.f3083a[aVar.ordinal()];
            if (i2 == 1) {
                if (this.f3061a == b.REMOVED) {
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f3063c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f3062b + " to ADDING.");
                    }
                    this.f3061a = b.VISIBLE;
                    this.f3062b = a.ADDING;
                    this.f3069i = true;
                    return;
                }
                return;
            }
            if (i2 == 2) {
                if (J.N0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f3063c + " mFinalState = " + this.f3061a + " -> REMOVED. mLifecycleImpact  = " + this.f3062b + " to REMOVING.");
                }
                this.f3061a = b.REMOVED;
                this.f3062b = a.REMOVING;
                this.f3069i = true;
                return;
            }
            if (i2 == 3 && this.f3061a != b.REMOVED) {
                if (J.N0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f3063c + " mFinalState = " + this.f3061a + " -> " + bVar + '.');
                }
                this.f3061a = bVar;
            }
        }

        public void p() {
            this.f3068h = true;
        }

        public final void q(boolean z2) {
            this.f3069i = z2;
        }

        public final void r(boolean z2) {
            this.f3067g = z2;
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.f3061a + " lifecycleImpact = " + this.f3062b + " fragment = " + this.f3063c + '}';
        }
    }

    public /* synthetic */ class e {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3084a;

        static {
            int[] iArr = new int[d.a.values().length];
            try {
                iArr[d.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f3084a = iArr;
        }
    }

    public b0(ViewGroup viewGroup) {
        B0.i.e(viewGroup, "container");
        this.f3051a = viewGroup;
        this.f3052b = new ArrayList();
        this.f3053c = new ArrayList();
    }

    private final void B(List list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((d) list.get(i2)).p();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u0.k.i(arrayList, ((d) it.next()).f());
        }
        List listQ = u0.k.q(u0.k.t(arrayList));
        int size2 = listQ.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((b) listQ.get(i3)).g(this.f3051a);
        }
    }

    private final void C() {
        for (d dVar : this.f3052b) {
            if (dVar.i() == d.a.ADDING) {
                View viewQ1 = dVar.h().Q1();
                B0.i.d(viewQ1, "fragment.requireView()");
                dVar.o(d.b.f3076a.b(viewQ1.getVisibility()), d.a.NONE);
            }
        }
    }

    private final void g(d.b bVar, d.a aVar, P p2) {
        synchronized (this.f3052b) {
            try {
                Fragment fragmentK = p2.k();
                B0.i.d(fragmentK, "fragmentStateManager.fragment");
                d dVarO = o(fragmentK);
                if (dVarO == null) {
                    if (p2.k().f2806n || p2.k().f2805m) {
                        Fragment fragmentK2 = p2.k();
                        B0.i.d(fragmentK2, "fragmentStateManager.fragment");
                        dVarO = p(fragmentK2);
                    } else {
                        dVarO = null;
                    }
                }
                if (dVarO != null) {
                    dVarO.o(bVar, aVar);
                    return;
                }
                final c cVar = new c(bVar, aVar, p2);
                this.f3052b.add(cVar);
                cVar.a(new Runnable() { // from class: androidx.fragment.app.Z
                    @Override // java.lang.Runnable
                    public final void run() {
                        b0.h(this.f3028a, cVar);
                    }
                });
                cVar.a(new Runnable() { // from class: androidx.fragment.app.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        b0.i(this.f3034a, cVar);
                    }
                });
                C0648i c0648i = C0648i.f7441a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(b0 b0Var, c cVar) {
        B0.i.e(b0Var, "this$0");
        B0.i.e(cVar, "$operation");
        if (b0Var.f3052b.contains(cVar)) {
            d.b bVarG = cVar.g();
            View view = cVar.h().f2773K;
            B0.i.d(view, "operation.fragment.mView");
            bVarG.d(view, b0Var.f3051a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(b0 b0Var, c cVar) {
        B0.i.e(b0Var, "this$0");
        B0.i.e(cVar, "$operation");
        b0Var.f3052b.remove(cVar);
        b0Var.f3053c.remove(cVar);
    }

    private final d o(Fragment fragment) {
        Object next;
        Iterator it = this.f3052b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            d dVar = (d) next;
            if (B0.i.a(dVar.h(), fragment) && !dVar.k()) {
                break;
            }
        }
        return (d) next;
    }

    private final d p(Fragment fragment) {
        Object next;
        Iterator it = this.f3053c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            d dVar = (d) next;
            if (B0.i.a(dVar.h(), fragment) && !dVar.k()) {
                break;
            }
        }
        return (d) next;
    }

    public static final b0 u(ViewGroup viewGroup, J j2) {
        return f3050g.a(viewGroup, j2);
    }

    public static final b0 v(ViewGroup viewGroup, c0 c0Var) {
        return f3050g.b(viewGroup, c0Var);
    }

    private final boolean w(List list) {
        boolean z2;
        Iterator it = list.iterator();
        loop0: while (true) {
            z2 = true;
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (!dVar.f().isEmpty()) {
                    List listF = dVar.f();
                    if (listF == null || !listF.isEmpty()) {
                        Iterator it2 = listF.iterator();
                        while (it2.hasNext()) {
                            if (!((b) it2.next()).b()) {
                                break;
                            }
                        }
                    }
                }
                z2 = false;
            }
            break loop0;
        }
        if (z2) {
            ArrayList arrayList = new ArrayList();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                u0.k.i(arrayList, ((d) it3.next()).f());
            }
            if (!arrayList.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private final boolean x(List list) {
        Iterator it = list.iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (!((d) it.next()).h().f2806n) {
                z2 = false;
            }
        }
        return z2;
    }

    public final void A(androidx.activity.b bVar) {
        B0.i.e(bVar, "backEvent");
        if (J.N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + bVar.a());
        }
        List list = this.f3053c;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u0.k.i(arrayList, ((d) it.next()).f());
        }
        List listQ = u0.k.q(u0.k.t(arrayList));
        int size = listQ.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((b) listQ.get(i2)).e(bVar, this.f3051a);
        }
    }

    public final void D(boolean z2) {
        this.f3055e = z2;
    }

    public final void c(d dVar) {
        B0.i.e(dVar, "operation");
        if (dVar.j()) {
            d.b bVarG = dVar.g();
            View viewQ1 = dVar.h().Q1();
            B0.i.d(viewQ1, "operation.fragment.requireView()");
            bVarG.d(viewQ1, this.f3051a);
            dVar.q(false);
        }
    }

    public abstract void d(List list, boolean z2);

    public void e(List list) {
        B0.i.e(list, "operations");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u0.k.i(arrayList, ((d) it.next()).f());
        }
        List listQ = u0.k.q(u0.k.t(arrayList));
        int size = listQ.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((b) listQ.get(i2)).d(this.f3051a);
        }
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            c((d) list.get(i3));
        }
        List listQ2 = u0.k.q(list);
        int size3 = listQ2.size();
        for (int i4 = 0; i4 < size3; i4++) {
            d dVar = (d) listQ2.get(i4);
            if (dVar.f().isEmpty()) {
                dVar.d();
            }
        }
    }

    public final void f() {
        if (J.N0(3)) {
            Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
        }
        B(this.f3053c);
        e(this.f3053c);
    }

    public final void j(d.b bVar, P p2) {
        B0.i.e(bVar, "finalState");
        B0.i.e(p2, "fragmentStateManager");
        if (J.N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + p2.k());
        }
        g(bVar, d.a.ADDING, p2);
    }

    public final void k(P p2) {
        B0.i.e(p2, "fragmentStateManager");
        if (J.N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + p2.k());
        }
        g(d.b.GONE, d.a.NONE, p2);
    }

    public final void l(P p2) {
        B0.i.e(p2, "fragmentStateManager");
        if (J.N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + p2.k());
        }
        g(d.b.REMOVED, d.a.REMOVING, p2);
    }

    public final void m(P p2) {
        B0.i.e(p2, "fragmentStateManager");
        if (J.N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + p2.k());
        }
        g(d.b.VISIBLE, d.a.NONE, p2);
    }

    public final void n() {
        if (this.f3056f) {
            return;
        }
        if (!this.f3051a.isAttachedToWindow()) {
            q();
            this.f3055e = false;
            return;
        }
        synchronized (this.f3052b) {
            try {
                List<d> listS = u0.k.s(this.f3053c);
                this.f3053c.clear();
                for (d dVar : listS) {
                    dVar.r(!this.f3052b.isEmpty() && dVar.h().f2806n);
                }
                for (d dVar2 : listS) {
                    if (this.f3054d) {
                        if (J.N0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + dVar2);
                        }
                        dVar2.d();
                    } else {
                        if (J.N0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + dVar2);
                        }
                        dVar2.c(this.f3051a);
                    }
                    this.f3054d = false;
                    if (!dVar2.l()) {
                        this.f3053c.add(dVar2);
                    }
                }
                if (!this.f3052b.isEmpty()) {
                    C();
                    List listS2 = u0.k.s(this.f3052b);
                    if (listS2.isEmpty()) {
                        return;
                    }
                    this.f3052b.clear();
                    this.f3053c.addAll(listS2);
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    d(listS2, this.f3055e);
                    boolean zW = w(listS2);
                    boolean zX = x(listS2);
                    this.f3054d = zX && !zW;
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + zW + " \ntransition = " + zX);
                    }
                    if (!zX) {
                        B(listS2);
                        e(listS2);
                    } else if (zW) {
                        B(listS2);
                        int size = listS2.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            c((d) listS2.get(i2));
                        }
                    }
                    this.f3055e = false;
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                C0648i c0648i = C0648i.f7441a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q() {
        if (J.N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.f3051a.isAttachedToWindow();
        synchronized (this.f3052b) {
            try {
                C();
                B(this.f3052b);
                List<d> listS = u0.k.s(this.f3053c);
                Iterator it = listS.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).r(false);
                }
                for (d dVar : listS) {
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f3051a + " is not attached to window. ") + "Cancelling running operation " + dVar);
                    }
                    dVar.c(this.f3051a);
                }
                List<d> listS2 = u0.k.s(this.f3052b);
                Iterator it2 = listS2.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).r(false);
                }
                for (d dVar2 : listS2) {
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f3051a + " is not attached to window. ") + "Cancelling pending operation " + dVar2);
                    }
                    dVar2.c(this.f3051a);
                }
                C0648i c0648i = C0648i.f7441a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r() {
        if (this.f3056f) {
            if (J.N0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f3056f = false;
            n();
        }
    }

    public final d.a s(P p2) {
        B0.i.e(p2, "fragmentStateManager");
        Fragment fragmentK = p2.k();
        B0.i.d(fragmentK, "fragmentStateManager.fragment");
        d dVarO = o(fragmentK);
        d.a aVarI = dVarO != null ? dVarO.i() : null;
        d dVarP = p(fragmentK);
        d.a aVarI2 = dVarP != null ? dVarP.i() : null;
        int i2 = aVarI == null ? -1 : e.f3084a[aVarI.ordinal()];
        return (i2 == -1 || i2 == 1) ? aVarI2 : aVarI;
    }

    public final ViewGroup t() {
        return this.f3051a;
    }

    public final boolean y() {
        return !this.f3052b.isEmpty();
    }

    public final void z() {
        Object objPrevious;
        synchronized (this.f3052b) {
            try {
                C();
                List list = this.f3052b;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    d dVar = (d) objPrevious;
                    d.b.a aVar = d.b.f3076a;
                    View view = dVar.h().f2773K;
                    B0.i.d(view, "operation.fragment.mView");
                    d.b bVarA = aVar.a(view);
                    d.b bVarG = dVar.g();
                    d.b bVar = d.b.VISIBLE;
                    if (bVarG == bVar && bVarA != bVar) {
                        break;
                    }
                }
                d dVar2 = (d) objPrevious;
                Fragment fragmentH = dVar2 != null ? dVar2.h() : null;
                this.f3056f = fragmentH != null ? fragmentH.B0() : false;
                C0648i c0648i = C0648i.f7441a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
