package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.f;
import java.util.Iterator;
import java.util.ListIterator;
import t0.C0648i;
import u0.C0656d;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f1198a;

    /* renamed from: b, reason: collision with root package name */
    private final A.a f1199b;

    /* renamed from: c, reason: collision with root package name */
    private final C0656d f1200c;

    /* renamed from: d, reason: collision with root package name */
    private o f1201d;

    /* renamed from: e, reason: collision with root package name */
    private OnBackInvokedCallback f1202e;

    /* renamed from: f, reason: collision with root package name */
    private OnBackInvokedDispatcher f1203f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1204g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1205h;

    private final class LifecycleOnBackPressedCancellable implements androidx.lifecycle.i, androidx.activity.c {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.lifecycle.f f1206a;

        /* renamed from: b, reason: collision with root package name */
        private final o f1207b;

        /* renamed from: c, reason: collision with root package name */
        private androidx.activity.c f1208c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f1209d;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, androidx.lifecycle.f fVar, o oVar) {
            B0.i.e(fVar, "lifecycle");
            B0.i.e(oVar, "onBackPressedCallback");
            this.f1209d = onBackPressedDispatcher;
            this.f1206a = fVar;
            this.f1207b = oVar;
            fVar.a(this);
        }

        @Override // androidx.activity.c
        public void cancel() {
            this.f1206a.c(this);
            this.f1207b.i(this);
            androidx.activity.c cVar = this.f1208c;
            if (cVar != null) {
                cVar.cancel();
            }
            this.f1208c = null;
        }

        @Override // androidx.lifecycle.i
        public void d(androidx.lifecycle.k kVar, f.a aVar) {
            B0.i.e(kVar, "source");
            B0.i.e(aVar, "event");
            if (aVar == f.a.ON_START) {
                this.f1208c = this.f1209d.i(this.f1207b);
                return;
            }
            if (aVar != f.a.ON_STOP) {
                if (aVar == f.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.c cVar = this.f1208c;
                if (cVar != null) {
                    cVar.cancel();
                }
            }
        }
    }

    static final class a extends B0.j implements A0.l {
        a() {
            super(1);
        }

        @Override // A0.l
        public /* bridge */ /* synthetic */ Object d(Object obj) {
            e((androidx.activity.b) obj);
            return C0648i.f7441a;
        }

        public final void e(androidx.activity.b bVar) {
            B0.i.e(bVar, "backEvent");
            OnBackPressedDispatcher.this.m(bVar);
        }
    }

    static final class b extends B0.j implements A0.l {
        b() {
            super(1);
        }

        @Override // A0.l
        public /* bridge */ /* synthetic */ Object d(Object obj) {
            e((androidx.activity.b) obj);
            return C0648i.f7441a;
        }

        public final void e(androidx.activity.b bVar) {
            B0.i.e(bVar, "backEvent");
            OnBackPressedDispatcher.this.l(bVar);
        }
    }

    static final class c extends B0.j implements A0.a {
        c() {
            super(0);
        }

        @Override // A0.a
        public /* bridge */ /* synthetic */ Object a() {
            e();
            return C0648i.f7441a;
        }

        public final void e() {
            OnBackPressedDispatcher.this.k();
        }
    }

    static final class d extends B0.j implements A0.a {
        d() {
            super(0);
        }

        @Override // A0.a
        public /* bridge */ /* synthetic */ Object a() {
            e();
            return C0648i.f7441a;
        }

        public final void e() {
            OnBackPressedDispatcher.this.j();
        }
    }

    static final class e extends B0.j implements A0.a {
        e() {
            super(0);
        }

        @Override // A0.a
        public /* bridge */ /* synthetic */ Object a() {
            e();
            return C0648i.f7441a;
        }

        public final void e() {
            OnBackPressedDispatcher.this.k();
        }
    }

    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        public static final f f1215a = new f();

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(A0.a aVar) {
            B0.i.e(aVar, "$onBackInvoked");
            aVar.a();
        }

        public final OnBackInvokedCallback b(final A0.a aVar) {
            B0.i.e(aVar, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.p
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.f.c(aVar);
                }
            };
        }

        public final void d(Object obj, int i2, Object obj2) {
            B0.i.e(obj, "dispatcher");
            B0.i.e(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i2, (OnBackInvokedCallback) obj2);
        }

        public final void e(Object obj, Object obj2) {
            B0.i.e(obj, "dispatcher");
            B0.i.e(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    public static final class g {

        /* renamed from: a, reason: collision with root package name */
        public static final g f1216a = new g();

        public static final class a implements OnBackAnimationCallback {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ A0.l f1217a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ A0.l f1218b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ A0.a f1219c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ A0.a f1220d;

            a(A0.l lVar, A0.l lVar2, A0.a aVar, A0.a aVar2) {
                this.f1217a = lVar;
                this.f1218b = lVar2;
                this.f1219c = aVar;
                this.f1220d = aVar2;
            }

            public void onBackCancelled() {
                this.f1220d.a();
            }

            public void onBackInvoked() {
                this.f1219c.a();
            }

            public void onBackProgressed(BackEvent backEvent) {
                B0.i.e(backEvent, "backEvent");
                this.f1218b.d(new androidx.activity.b(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                B0.i.e(backEvent, "backEvent");
                this.f1217a.d(new androidx.activity.b(backEvent));
            }
        }

        private g() {
        }

        public final OnBackInvokedCallback a(A0.l lVar, A0.l lVar2, A0.a aVar, A0.a aVar2) {
            B0.i.e(lVar, "onBackStarted");
            B0.i.e(lVar2, "onBackProgressed");
            B0.i.e(aVar, "onBackInvoked");
            B0.i.e(aVar2, "onBackCancelled");
            return new a(lVar, lVar2, aVar, aVar2);
        }
    }

    private final class h implements androidx.activity.c {

        /* renamed from: a, reason: collision with root package name */
        private final o f1221a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f1222b;

        public h(OnBackPressedDispatcher onBackPressedDispatcher, o oVar) {
            B0.i.e(oVar, "onBackPressedCallback");
            this.f1222b = onBackPressedDispatcher;
            this.f1221a = oVar;
        }

        @Override // androidx.activity.c
        public void cancel() {
            this.f1222b.f1200c.remove(this.f1221a);
            if (B0.i.a(this.f1222b.f1201d, this.f1221a)) {
                this.f1221a.c();
                this.f1222b.f1201d = null;
            }
            this.f1221a.i(this);
            A0.a aVarB = this.f1221a.b();
            if (aVarB != null) {
                aVarB.a();
            }
            this.f1221a.k(null);
        }
    }

    /* synthetic */ class i extends B0.h implements A0.a {
        i(Object obj) {
            super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // A0.a
        public /* bridge */ /* synthetic */ Object a() {
            j();
            return C0648i.f7441a;
        }

        public final void j() {
            ((OnBackPressedDispatcher) this.f106b).p();
        }
    }

    /* synthetic */ class j extends B0.h implements A0.a {
        j(Object obj) {
            super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // A0.a
        public /* bridge */ /* synthetic */ Object a() {
            j();
            return C0648i.f7441a;
        }

        public final void j() {
            ((OnBackPressedDispatcher) this.f106b).p();
        }
    }

    public OnBackPressedDispatcher(Runnable runnable, A.a aVar) {
        this.f1198a = runnable;
        this.f1199b = aVar;
        this.f1200c = new C0656d();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            this.f1202e = i2 >= 34 ? g.f1216a.a(new a(), new b(), new c(), new d()) : f.f1215a.b(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void j() {
        o oVarPrevious;
        o oVar = this.f1201d;
        if (oVar == null) {
            C0656d c0656d = this.f1200c;
            ListIterator listIterator = c0656d.listIterator(c0656d.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    oVarPrevious = 0;
                    break;
                } else {
                    oVarPrevious = listIterator.previous();
                    if (((o) oVarPrevious).g()) {
                        break;
                    }
                }
            }
            oVar = oVarPrevious;
        }
        this.f1201d = null;
        if (oVar != null) {
            oVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(androidx.activity.b bVar) {
        Object objPrevious;
        o oVar = this.f1201d;
        if (oVar == null) {
            C0656d c0656d = this.f1200c;
            ListIterator<E> listIterator = c0656d.listIterator(c0656d.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (((o) objPrevious).g()) {
                        break;
                    }
                }
            }
            oVar = (o) objPrevious;
        }
        if (oVar != null) {
            oVar.e(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(androidx.activity.b bVar) {
        Object objPrevious;
        C0656d c0656d = this.f1200c;
        ListIterator<E> listIterator = c0656d.listIterator(c0656d.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (((o) objPrevious).g()) {
                    break;
                }
            }
        }
        o oVar = (o) objPrevious;
        this.f1201d = oVar;
        if (oVar != null) {
            oVar.f(bVar);
        }
    }

    private final void o(boolean z2) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f1203f;
        OnBackInvokedCallback onBackInvokedCallback = this.f1202e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z2 && !this.f1204g) {
            f.f1215a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f1204g = true;
        } else {
            if (z2 || !this.f1204g) {
                return;
            }
            f.f1215a.e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f1204g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        boolean z2 = this.f1205h;
        C0656d c0656d = this.f1200c;
        boolean z3 = false;
        if (c0656d == null || !c0656d.isEmpty()) {
            Iterator<E> it = c0656d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((o) it.next()).g()) {
                    z3 = true;
                    break;
                }
            }
        }
        this.f1205h = z3;
        if (z3 != z2) {
            A.a aVar = this.f1199b;
            if (aVar != null) {
                aVar.a(Boolean.valueOf(z3));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                o(z3);
            }
        }
    }

    public final void h(androidx.lifecycle.k kVar, o oVar) {
        B0.i.e(kVar, "owner");
        B0.i.e(oVar, "onBackPressedCallback");
        androidx.lifecycle.f fVarS0 = kVar.S0();
        if (fVarS0.b() == f.b.DESTROYED) {
            return;
        }
        oVar.a(new LifecycleOnBackPressedCancellable(this, fVarS0, oVar));
        p();
        oVar.k(new i(this));
    }

    public final androidx.activity.c i(o oVar) {
        B0.i.e(oVar, "onBackPressedCallback");
        this.f1200c.add(oVar);
        h hVar = new h(this, oVar);
        oVar.a(hVar);
        p();
        oVar.k(new j(this));
        return hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void k() {
        o oVarPrevious;
        o oVar = this.f1201d;
        if (oVar == null) {
            C0656d c0656d = this.f1200c;
            ListIterator listIterator = c0656d.listIterator(c0656d.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    oVarPrevious = 0;
                    break;
                } else {
                    oVarPrevious = listIterator.previous();
                    if (((o) oVarPrevious).g()) {
                        break;
                    }
                }
            }
            oVar = oVarPrevious;
        }
        this.f1201d = null;
        if (oVar != null) {
            oVar.d();
            return;
        }
        Runnable runnable = this.f1198a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        B0.i.e(onBackInvokedDispatcher, "invoker");
        this.f1203f = onBackInvokedDispatcher;
        o(this.f1205h);
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, null);
    }
}
