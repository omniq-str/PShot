package androidx.activity;

import B.C0092v;
import B.InterfaceC0091u;
import B.InterfaceC0094x;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.A;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.D;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import androidx.lifecycle.y;
import androidx.savedstate.a;
import b.C0167a;
import b.InterfaceC0168b;
import c.AbstractC0183a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import q.AbstractC0559a;
import q.AbstractC0560b;
import r.InterfaceC0589b;
import t0.C0648i;

/* loaded from: classes.dex */
public abstract class ComponentActivity extends q.e implements androidx.lifecycle.k, B, androidx.lifecycle.e, O.d, q, androidx.activity.result.e, InterfaceC0589b, r.c, q.i, q.j, InterfaceC0091u, n {

    /* renamed from: c, reason: collision with root package name */
    final C0167a f1157c = new C0167a();

    /* renamed from: d, reason: collision with root package name */
    private final C0092v f1158d = new C0092v(new Runnable() { // from class: androidx.activity.d
        @Override // java.lang.Runnable
        public final void run() {
            this.f1229a.w1();
        }
    });

    /* renamed from: e, reason: collision with root package name */
    private final androidx.lifecycle.l f1159e = new androidx.lifecycle.l(this);

    /* renamed from: f, reason: collision with root package name */
    final O.c f1160f;

    /* renamed from: g, reason: collision with root package name */
    private A f1161g;

    /* renamed from: h, reason: collision with root package name */
    private OnBackPressedDispatcher f1162h;

    /* renamed from: i, reason: collision with root package name */
    final f f1163i;

    /* renamed from: j, reason: collision with root package name */
    final m f1164j;

    /* renamed from: k, reason: collision with root package name */
    private int f1165k;

    /* renamed from: l, reason: collision with root package name */
    private final AtomicInteger f1166l;

    /* renamed from: m, reason: collision with root package name */
    private final androidx.activity.result.d f1167m;

    /* renamed from: n, reason: collision with root package name */
    private final CopyOnWriteArrayList f1168n;

    /* renamed from: o, reason: collision with root package name */
    private final CopyOnWriteArrayList f1169o;

    /* renamed from: p, reason: collision with root package name */
    private final CopyOnWriteArrayList f1170p;

    /* renamed from: q, reason: collision with root package name */
    private final CopyOnWriteArrayList f1171q;

    /* renamed from: r, reason: collision with root package name */
    private final CopyOnWriteArrayList f1172r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f1173s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f1174t;

    class a extends androidx.activity.result.d {

        /* renamed from: androidx.activity.ComponentActivity$a$a, reason: collision with other inner class name */
        class RunnableC0018a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f1180a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ AbstractC0183a.C0045a f1181b;

            RunnableC0018a(int i2, AbstractC0183a.C0045a c0045a) {
                this.f1180a = i2;
                this.f1181b = c0045a;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c(this.f1180a, this.f1181b.a());
            }
        }

        class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f1183a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ IntentSender.SendIntentException f1184b;

            b(int i2, IntentSender.SendIntentException sendIntentException) {
                this.f1183a = i2;
                this.f1184b = sendIntentException;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b(this.f1183a, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f1184b));
            }
        }

        a() {
        }

        @Override // androidx.activity.result.d
        public void f(int i2, AbstractC0183a abstractC0183a, Object obj, AbstractC0560b abstractC0560b) {
            Bundle bundle;
            ComponentActivity componentActivity = ComponentActivity.this;
            AbstractC0183a.C0045a c0045aB = abstractC0183a.b(componentActivity, obj);
            if (c0045aB != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0018a(i2, c0045aB));
                return;
            }
            Intent intentA = abstractC0183a.a(componentActivity, obj);
            if (intentA.getExtras() != null && intentA.getExtras().getClassLoader() == null) {
                intentA.setExtrasClassLoader(componentActivity.getClassLoader());
            }
            if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                Bundle bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                bundle = bundleExtra;
            } else {
                bundle = null;
            }
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentA.getAction())) {
                String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                AbstractC0559a.k(componentActivity, stringArrayExtra, i2);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentA.getAction())) {
                AbstractC0559a.l(componentActivity, intentA, i2, bundle);
                return;
            }
            androidx.activity.result.f fVar = (androidx.activity.result.f) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                AbstractC0559a.m(componentActivity, fVar.d(), i2, fVar.a(), fVar.b(), fVar.c(), 0, bundle);
            } catch (IntentSender.SendIntentException e2) {
                new Handler(Looper.getMainLooper()).post(new b(i2, e2));
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e2) {
                if (!TextUtils.equals(e2.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e2;
                }
            } catch (NullPointerException e3) {
                if (!TextUtils.equals(e3.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e3;
                }
            }
        }
    }

    static class c {
        static void a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    static class d {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    static final class e {

        /* renamed from: a, reason: collision with root package name */
        Object f1187a;

        /* renamed from: b, reason: collision with root package name */
        A f1188b;

        e() {
        }
    }

    private interface f extends Executor {
        void a();

        void b(View view);
    }

    class g implements f, ViewTreeObserver.OnDrawListener, Runnable {

        /* renamed from: b, reason: collision with root package name */
        Runnable f1190b;

        /* renamed from: a, reason: collision with root package name */
        final long f1189a = SystemClock.uptimeMillis() + 10000;

        /* renamed from: c, reason: collision with root package name */
        boolean f1191c = false;

        g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            Runnable runnable = this.f1190b;
            if (runnable != null) {
                runnable.run();
                this.f1190b = null;
            }
        }

        @Override // androidx.activity.ComponentActivity.f
        public void a() {
            ComponentActivity.this.getWindow().getDecorView().removeCallbacks(this);
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // androidx.activity.ComponentActivity.f
        public void b(View view) {
            if (this.f1191c) {
                return;
            }
            this.f1191c = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f1190b = runnable;
            View decorView = ComponentActivity.this.getWindow().getDecorView();
            if (!this.f1191c) {
                decorView.postOnAnimation(new Runnable() { // from class: androidx.activity.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f1233a.d();
                    }
                });
            } else if (Looper.myLooper() == Looper.getMainLooper()) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.f1190b;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.f1189a) {
                    this.f1191c = false;
                    ComponentActivity.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.f1190b = null;
            if (ComponentActivity.this.f1164j.c()) {
                this.f1191c = false;
                ComponentActivity.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    public ComponentActivity() {
        O.c cVarA = O.c.a(this);
        this.f1160f = cVarA;
        this.f1162h = null;
        f fVarT1 = t1();
        this.f1163i = fVarT1;
        this.f1164j = new m(fVarT1, new A0.a() { // from class: androidx.activity.e
            @Override // A0.a
            public final Object a() {
                return this.f1230a.x1();
            }
        });
        this.f1166l = new AtomicInteger();
        this.f1167m = new a();
        this.f1168n = new CopyOnWriteArrayList();
        this.f1169o = new CopyOnWriteArrayList();
        this.f1170p = new CopyOnWriteArrayList();
        this.f1171q = new CopyOnWriteArrayList();
        this.f1172r = new CopyOnWriteArrayList();
        this.f1173s = false;
        this.f1174t = false;
        if (S0() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        S0().a(new androidx.lifecycle.i() { // from class: androidx.activity.ComponentActivity.2
            @Override // androidx.lifecycle.i
            public void d(androidx.lifecycle.k kVar, f.a aVar) {
                if (aVar == f.a.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        c.a(viewPeekDecorView);
                    }
                }
            }
        });
        S0().a(new androidx.lifecycle.i() { // from class: androidx.activity.ComponentActivity.3
            @Override // androidx.lifecycle.i
            public void d(androidx.lifecycle.k kVar, f.a aVar) {
                if (aVar == f.a.ON_DESTROY) {
                    ComponentActivity.this.f1157c.b();
                    if (!ComponentActivity.this.isChangingConfigurations()) {
                        ComponentActivity.this.C0().a();
                    }
                    ComponentActivity.this.f1163i.a();
                }
            }
        });
        S0().a(new androidx.lifecycle.i() { // from class: androidx.activity.ComponentActivity.4
            @Override // androidx.lifecycle.i
            public void d(androidx.lifecycle.k kVar, f.a aVar) {
                ComponentActivity.this.u1();
                ComponentActivity.this.S0().c(this);
            }
        });
        cVarA.c();
        u.a(this);
        C().h("android:support:activity-result", new a.c() { // from class: androidx.activity.f
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                return this.f1231a.y1();
            }
        });
        r1(new InterfaceC0168b() { // from class: androidx.activity.g
            @Override // b.InterfaceC0168b
            public final void a(Context context) {
                this.f1232a.z1(context);
            }
        });
    }

    private f t1() {
        return new g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ C0648i x1() {
        reportFullyDrawn();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bundle y1() {
        Bundle bundle = new Bundle();
        this.f1167m.h(bundle);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z1(Context context) {
        Bundle bundleB = C().b("android:support:activity-result");
        if (bundleB != null) {
            this.f1167m.g(bundleB);
        }
    }

    public Object A1() {
        return null;
    }

    @Override // O.d
    public final androidx.savedstate.a C() {
        return this.f1160f.b();
    }

    @Override // androidx.lifecycle.B
    public A C0() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        u1();
        return this.f1161g;
    }

    @Override // B.InterfaceC0091u
    public void D0(InterfaceC0094x interfaceC0094x) {
        this.f1158d.f(interfaceC0094x);
    }

    @Override // q.i
    public final void E(A.a aVar) {
        this.f1171q.add(aVar);
    }

    @Override // q.j
    public final void J(A.a aVar) {
        this.f1172r.add(aVar);
    }

    @Override // r.InterfaceC0589b
    public final void L0(A.a aVar) {
        this.f1168n.add(aVar);
    }

    @Override // B.InterfaceC0091u
    public void R(InterfaceC0094x interfaceC0094x) {
        this.f1158d.a(interfaceC0094x);
    }

    @Override // androidx.activity.result.e
    public final androidx.activity.result.d S() {
        return this.f1167m;
    }

    @Override // androidx.lifecycle.k
    public androidx.lifecycle.f S0() {
        return this.f1159e;
    }

    @Override // r.c
    public final void Z(A.a aVar) {
        this.f1169o.add(aVar);
    }

    @Override // q.i
    public final void h0(A.a aVar) {
        this.f1171q.remove(aVar);
    }

    @Override // q.j
    public final void j0(A.a aVar) {
        this.f1172r.remove(aVar);
    }

    @Override // r.c
    public final void m0(A.a aVar) {
        this.f1169o.remove(aVar);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        if (this.f1167m.b(i2, i3, intent)) {
            return;
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        z().k();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.f1168n.iterator();
        while (it.hasNext()) {
            ((A.a) it.next()).a(configuration);
        }
    }

    @Override // q.e, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.f1160f.d(bundle);
        this.f1157c.c(this);
        super.onCreate(bundle);
        androidx.lifecycle.t.e(this);
        int i2 = this.f1165k;
        if (i2 != 0) {
            setContentView(i2);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i2, Menu menu) {
        if (i2 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i2, menu);
        this.f1158d.b(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 0) {
            return this.f1158d.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z2) {
        if (this.f1173s) {
            return;
        }
        Iterator it = this.f1171q.iterator();
        while (it.hasNext()) {
            ((A.a) it.next()).a(new q.f(z2));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.f1170p.iterator();
        while (it.hasNext()) {
            ((A.a) it.next()).a(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i2, Menu menu) {
        this.f1158d.c(menu);
        super.onPanelClosed(i2, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z2) {
        if (this.f1174t) {
            return;
        }
        Iterator it = this.f1172r.iterator();
        while (it.hasNext()) {
            ((A.a) it.next()).a(new q.k(z2));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i2, View view, Menu menu) {
        if (i2 != 0) {
            return true;
        }
        super.onPreparePanel(i2, view, menu);
        this.f1158d.e(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        if (this.f1167m.b(i2, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        e eVar;
        Object objA1 = A1();
        A a2 = this.f1161g;
        if (a2 == null && (eVar = (e) getLastNonConfigurationInstance()) != null) {
            a2 = eVar.f1188b;
        }
        if (a2 == null && objA1 == null) {
            return null;
        }
        e eVar2 = new e();
        eVar2.f1187a = objA1;
        eVar2.f1188b = a2;
        return eVar2;
    }

    @Override // q.e, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        androidx.lifecycle.f fVarS0 = S0();
        if (fVarS0 instanceof androidx.lifecycle.l) {
            ((androidx.lifecycle.l) fVarS0).m(f.b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f1160f.e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        Iterator it = this.f1169o.iterator();
        while (it.hasNext()) {
            ((A.a) it.next()).a(Integer.valueOf(i2));
        }
    }

    @Override // androidx.lifecycle.e
    public N.a p() {
        N.d dVar = new N.d();
        if (getApplication() != null) {
            dVar.b(y.a.f3299e, getApplication());
        }
        dVar.b(u.f3282a, this);
        dVar.b(u.f3283b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            dVar.b(u.f3284c, getIntent().getExtras());
        }
        return dVar;
    }

    public final void r1(InterfaceC0168b interfaceC0168b) {
        this.f1157c.a(interfaceC0168b);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (Q.a.c()) {
                Q.a.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            this.f1164j.b();
            Q.a.b();
        } catch (Throwable th) {
            Q.a.b();
            throw th;
        }
    }

    public final void s1(A.a aVar) {
        this.f1170p.add(aVar);
    }

    @Override // android.app.Activity
    public abstract void setContentView(int i2);

    @Override // android.app.Activity
    public void setContentView(View view) {
        v1();
        this.f1163i.b(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i2) {
        super.startActivityForResult(intent, i2);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5);
    }

    void u1() {
        if (this.f1161g == null) {
            e eVar = (e) getLastNonConfigurationInstance();
            if (eVar != null) {
                this.f1161g = eVar.f1188b;
            }
            if (this.f1161g == null) {
                this.f1161g = new A();
            }
        }
    }

    public void v1() {
        C.a(getWindow().getDecorView(), this);
        D.a(getWindow().getDecorView(), this);
        O.e.a(getWindow().getDecorView(), this);
        t.a(getWindow().getDecorView(), this);
        s.a(getWindow().getDecorView(), this);
    }

    public void w1() {
        invalidateOptionsMenu();
    }

    @Override // androidx.activity.q
    public final OnBackPressedDispatcher z() {
        if (this.f1162h == null) {
            this.f1162h = new OnBackPressedDispatcher(new b());
            S0().a(new androidx.lifecycle.i() { // from class: androidx.activity.ComponentActivity.6
                @Override // androidx.lifecycle.i
                public void d(androidx.lifecycle.k kVar, f.a aVar) {
                    if (aVar != f.a.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                        return;
                    }
                    ComponentActivity.this.f1162h.n(d.a((ComponentActivity) kVar));
                }
            });
        }
        return this.f1162h;
    }

    @Override // r.InterfaceC0589b
    public final void z0(A.a aVar) {
        this.f1168n.remove(aVar);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        super.startActivityForResult(intent, i2, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z2, Configuration configuration) {
        this.f1173s = true;
        try {
            super.onMultiWindowModeChanged(z2, configuration);
            this.f1173s = false;
            Iterator it = this.f1171q.iterator();
            while (it.hasNext()) {
                ((A.a) it.next()).a(new q.f(z2, configuration));
            }
        } catch (Throwable th) {
            this.f1173s = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z2, Configuration configuration) {
        this.f1174t = true;
        try {
            super.onPictureInPictureModeChanged(z2, configuration);
            this.f1174t = false;
            Iterator it = this.f1172r.iterator();
            while (it.hasNext()) {
                ((A.a) it.next()).a(new q.k(z2, configuration));
            }
        } catch (Throwable th) {
            this.f1174t = false;
            throw th;
        }
    }
}
