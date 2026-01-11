package androidx.appcompat.app;

import B.AbstractC0089s;
import B.AbstractC0090t;
import B.D;
import B.L;
import B.V;
import B.X;
import B.Z;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.b;
import androidx.appcompat.view.f;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0123k;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.G;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.f0;
import androidx.appcompat.widget.g0;
import androidx.lifecycle.f;
import d.AbstractC0189a;
import d.AbstractC0191c;
import e.AbstractC0200a;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import r.AbstractC0588a;
import s.f;
import x.C0671b;

/* loaded from: classes.dex */
class h extends androidx.appcompat.app.f implements e.a, LayoutInflater.Factory2 {

    /* renamed from: j0, reason: collision with root package name */
    private static final k.i f1406j0 = new k.i();

    /* renamed from: k0, reason: collision with root package name */
    private static final boolean f1407k0 = false;

    /* renamed from: l0, reason: collision with root package name */
    private static final int[] f1408l0 = {R.attr.windowBackground};

    /* renamed from: m0, reason: collision with root package name */
    private static final boolean f1409m0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: A, reason: collision with root package name */
    private boolean f1410A;

    /* renamed from: B, reason: collision with root package name */
    ViewGroup f1411B;

    /* renamed from: C, reason: collision with root package name */
    private TextView f1412C;

    /* renamed from: D, reason: collision with root package name */
    private View f1413D;

    /* renamed from: E, reason: collision with root package name */
    private boolean f1414E;

    /* renamed from: F, reason: collision with root package name */
    private boolean f1415F;

    /* renamed from: G, reason: collision with root package name */
    boolean f1416G;

    /* renamed from: H, reason: collision with root package name */
    boolean f1417H;

    /* renamed from: I, reason: collision with root package name */
    boolean f1418I;

    /* renamed from: J, reason: collision with root package name */
    boolean f1419J;

    /* renamed from: K, reason: collision with root package name */
    boolean f1420K;

    /* renamed from: L, reason: collision with root package name */
    private boolean f1421L;

    /* renamed from: M, reason: collision with root package name */
    private q[] f1422M;

    /* renamed from: N, reason: collision with root package name */
    private q f1423N;

    /* renamed from: O, reason: collision with root package name */
    private boolean f1424O;

    /* renamed from: P, reason: collision with root package name */
    private boolean f1425P;

    /* renamed from: Q, reason: collision with root package name */
    private boolean f1426Q;

    /* renamed from: R, reason: collision with root package name */
    boolean f1427R;

    /* renamed from: S, reason: collision with root package name */
    private Configuration f1428S;

    /* renamed from: T, reason: collision with root package name */
    private int f1429T;

    /* renamed from: U, reason: collision with root package name */
    private int f1430U;

    /* renamed from: V, reason: collision with root package name */
    private int f1431V;

    /* renamed from: W, reason: collision with root package name */
    private boolean f1432W;

    /* renamed from: X, reason: collision with root package name */
    private n f1433X;

    /* renamed from: Y, reason: collision with root package name */
    private n f1434Y;

    /* renamed from: Z, reason: collision with root package name */
    boolean f1435Z;

    /* renamed from: a0, reason: collision with root package name */
    int f1436a0;

    /* renamed from: b0, reason: collision with root package name */
    private final Runnable f1437b0;

    /* renamed from: c0, reason: collision with root package name */
    private boolean f1438c0;

    /* renamed from: d0, reason: collision with root package name */
    private Rect f1439d0;

    /* renamed from: e0, reason: collision with root package name */
    private Rect f1440e0;

    /* renamed from: f0, reason: collision with root package name */
    private androidx.appcompat.app.q f1441f0;

    /* renamed from: g0, reason: collision with root package name */
    private s f1442g0;

    /* renamed from: h0, reason: collision with root package name */
    private OnBackInvokedDispatcher f1443h0;

    /* renamed from: i0, reason: collision with root package name */
    private OnBackInvokedCallback f1444i0;

    /* renamed from: j, reason: collision with root package name */
    final Object f1445j;

    /* renamed from: k, reason: collision with root package name */
    final Context f1446k;

    /* renamed from: l, reason: collision with root package name */
    Window f1447l;

    /* renamed from: m, reason: collision with root package name */
    private l f1448m;

    /* renamed from: n, reason: collision with root package name */
    final androidx.appcompat.app.d f1449n;

    /* renamed from: o, reason: collision with root package name */
    androidx.appcompat.app.a f1450o;

    /* renamed from: p, reason: collision with root package name */
    MenuInflater f1451p;

    /* renamed from: q, reason: collision with root package name */
    private CharSequence f1452q;

    /* renamed from: r, reason: collision with root package name */
    private G f1453r;

    /* renamed from: s, reason: collision with root package name */
    private f f1454s;

    /* renamed from: t, reason: collision with root package name */
    private r f1455t;

    /* renamed from: u, reason: collision with root package name */
    androidx.appcompat.view.b f1456u;

    /* renamed from: v, reason: collision with root package name */
    ActionBarContextView f1457v;

    /* renamed from: w, reason: collision with root package name */
    PopupWindow f1458w;

    /* renamed from: x, reason: collision with root package name */
    Runnable f1459x;

    /* renamed from: y, reason: collision with root package name */
    V f1460y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f1461z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            if ((hVar.f1436a0 & 1) != 0) {
                hVar.g0(0);
            }
            h hVar2 = h.this;
            if ((hVar2.f1436a0 & 4096) != 0) {
                hVar2.g0(108);
            }
            h hVar3 = h.this;
            hVar3.f1435Z = false;
            hVar3.f1436a0 = 0;
        }
    }

    class b implements D {
        b() {
        }

        @Override // B.D
        public Z a(View view, Z z2) {
            int iK = z2.k();
            int iD1 = h.this.d1(z2, null);
            if (iK != iD1) {
                z2 = z2.o(z2.i(), iD1, z2.j(), z2.h());
            }
            return L.y(view, z2);
        }
    }

    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            h.this.e0();
        }
    }

    class d implements Runnable {

        class a extends X {
            a() {
            }

            @Override // B.W
            public void a(View view) {
                h.this.f1457v.setAlpha(1.0f);
                h.this.f1460y.h(null);
                h.this.f1460y = null;
            }

            @Override // B.X, B.W
            public void b(View view) {
                h.this.f1457v.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            hVar.f1458w.showAtLocation(hVar.f1457v, 55, 0, 0);
            h.this.h0();
            if (!h.this.S0()) {
                h.this.f1457v.setAlpha(1.0f);
                h.this.f1457v.setVisibility(0);
            } else {
                h.this.f1457v.setAlpha(0.0f);
                h hVar2 = h.this;
                hVar2.f1460y = L.c(hVar2.f1457v).b(1.0f);
                h.this.f1460y.h(new a());
            }
        }
    }

    class e extends X {
        e() {
        }

        @Override // B.W
        public void a(View view) {
            h.this.f1457v.setAlpha(1.0f);
            h.this.f1460y.h(null);
            h.this.f1460y = null;
        }

        @Override // B.X, B.W
        public void b(View view) {
            h.this.f1457v.setVisibility(0);
            if (h.this.f1457v.getParent() instanceof View) {
                L.E((View) h.this.f1457v.getParent());
            }
        }
    }

    private final class f implements j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z2) {
            h.this.X(eVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackT0 = h.this.t0();
            if (callbackT0 == null) {
                return true;
            }
            callbackT0.onMenuOpened(108, eVar);
            return true;
        }
    }

    class g implements b.a {

        /* renamed from: a, reason: collision with root package name */
        private b.a f1469a;

        class a extends X {
            a() {
            }

            @Override // B.W
            public void a(View view) {
                h.this.f1457v.setVisibility(8);
                h hVar = h.this;
                PopupWindow popupWindow = hVar.f1458w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (hVar.f1457v.getParent() instanceof View) {
                    L.E((View) h.this.f1457v.getParent());
                }
                h.this.f1457v.k();
                h.this.f1460y.h(null);
                h hVar2 = h.this;
                hVar2.f1460y = null;
                L.E(hVar2.f1411B);
            }
        }

        public g(b.a aVar) {
            this.f1469a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(androidx.appcompat.view.b bVar, Menu menu) {
            L.E(h.this.f1411B);
            return this.f1469a.a(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f1469a.b(bVar, menuItem);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f1469a.c(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public void d(androidx.appcompat.view.b bVar) {
            this.f1469a.d(bVar);
            h hVar = h.this;
            if (hVar.f1458w != null) {
                hVar.f1447l.getDecorView().removeCallbacks(h.this.f1459x);
            }
            h hVar2 = h.this;
            if (hVar2.f1457v != null) {
                hVar2.h0();
                h hVar3 = h.this;
                hVar3.f1460y = L.c(hVar3.f1457v).b(0.0f);
                h.this.f1460y.h(new a());
            }
            h hVar4 = h.this;
            androidx.appcompat.app.d dVar = hVar4.f1449n;
            if (dVar != null) {
                dVar.P0(hVar4.f1456u);
            }
            h hVar5 = h.this;
            hVar5.f1456u = null;
            L.E(hVar5.f1411B);
            h.this.b1();
        }
    }

    /* renamed from: androidx.appcompat.app.h$h, reason: collision with other inner class name */
    static class C0022h {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    static class i {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static C0671b b(Configuration configuration) {
            return C0671b.b(configuration.getLocales().toLanguageTags());
        }

        public static void c(C0671b c0671b) {
            LocaleList.setDefault(LocaleList.forLanguageTags(c0671b.g()));
        }

        static void d(Configuration configuration, C0671b c0671b) {
            configuration.setLocales(LocaleList.forLanguageTags(c0671b.g()));
        }
    }

    static class j {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i2 = configuration.colorMode & 3;
            int i3 = configuration2.colorMode;
            if (i2 != (i3 & 3)) {
                configuration3.colorMode |= i3 & 3;
            }
            int i4 = configuration.colorMode & 12;
            int i5 = configuration2.colorMode;
            if (i4 != (i5 & 12)) {
                configuration3.colorMode |= i5 & 12;
            }
        }
    }

    static class k {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(Object obj, final h hVar) {
            Objects.requireNonNull(hVar);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.n
                public final void onBackInvoked() {
                    hVar.B0();
                }
            };
            androidx.appcompat.app.j.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.j.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.i.a(obj2));
        }
    }

    class l extends androidx.appcompat.view.i {

        /* renamed from: b, reason: collision with root package name */
        private boolean f1472b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f1473c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f1474d;

        l(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f1473c = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f1473c = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f1472b = true;
                callback.onContentChanged();
            } finally {
                this.f1472b = false;
            }
        }

        public void d(Window.Callback callback, int i2, Menu menu) {
            try {
                this.f1474d = true;
                callback.onPanelClosed(i2, menu);
            } finally {
                this.f1474d = false;
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.f1473c ? a().dispatchKeyEvent(keyEvent) : h.this.f0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || h.this.E0(keyEvent.getKeyCode(), keyEvent);
        }

        final ActionMode e(ActionMode.Callback callback) {
            f.a aVar = new f.a(h.this.f1446k, callback);
            androidx.appcompat.view.b bVarV0 = h.this.V0(aVar);
            if (bVarV0 != null) {
                return aVar.e(bVarV0);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f1472b) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i2, Menu menu) {
            if (i2 != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i2, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public View onCreatePanelView(int i2) {
            return super.onCreatePanelView(i2);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i2, Menu menu) {
            super.onMenuOpened(i2, menu);
            h.this.H0(i2);
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onPanelClosed(int i2, Menu menu) {
            if (this.f1474d) {
                a().onPanelClosed(i2, menu);
            } else {
                super.onPanelClosed(i2, menu);
                h.this.I0(i2);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i2, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i2 == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.b0(true);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i2, view, menu);
            if (eVar != null) {
                eVar.b0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i2) {
            androidx.appcompat.view.menu.e eVar;
            q qVarR0 = h.this.r0(0, true);
            if (qVarR0 == null || (eVar = qVarR0.f1493j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i2);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i2);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i2) {
            return (h.this.z0() && i2 == 0) ? e(callback) : super.onWindowStartingActionMode(callback, i2);
        }
    }

    private class m extends n {

        /* renamed from: c, reason: collision with root package name */
        private final PowerManager f1476c;

        m(Context context) {
            super();
            this.f1476c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.h.n
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.h.n
        public int c() {
            return C0022h.a(this.f1476c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.h.n
        public void d() {
            h.this.R();
        }
    }

    abstract class n {

        /* renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f1478a;

        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                n.this.d();
            }
        }

        n() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f1478a;
            if (broadcastReceiver != null) {
                try {
                    h.this.f1446k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f1478a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f1478a == null) {
                this.f1478a = new a();
            }
            h.this.f1446k.registerReceiver(this.f1478a, intentFilterB);
        }
    }

    private class o extends n {

        /* renamed from: c, reason: collision with root package name */
        private final v f1481c;

        o(v vVar) {
            super();
            this.f1481c = vVar;
        }

        @Override // androidx.appcompat.app.h.n
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.h.n
        public int c() {
            return this.f1481c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.h.n
        public void d() {
            h.this.R();
        }
    }

    private class p extends ContentFrameLayout {
        public p(Context context) {
            super(context);
        }

        private boolean b(int i2, int i3) {
            return i2 < -5 || i3 < -5 || i2 > getWidth() + 5 || i3 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return h.this.f0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            h.this.Z(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i2) {
            setBackgroundDrawable(AbstractC0200a.b(getContext(), i2));
        }
    }

    protected static final class q {

        /* renamed from: a, reason: collision with root package name */
        int f1484a;

        /* renamed from: b, reason: collision with root package name */
        int f1485b;

        /* renamed from: c, reason: collision with root package name */
        int f1486c;

        /* renamed from: d, reason: collision with root package name */
        int f1487d;

        /* renamed from: e, reason: collision with root package name */
        int f1488e;

        /* renamed from: f, reason: collision with root package name */
        int f1489f;

        /* renamed from: g, reason: collision with root package name */
        ViewGroup f1490g;

        /* renamed from: h, reason: collision with root package name */
        View f1491h;

        /* renamed from: i, reason: collision with root package name */
        View f1492i;

        /* renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.e f1493j;

        /* renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.c f1494k;

        /* renamed from: l, reason: collision with root package name */
        Context f1495l;

        /* renamed from: m, reason: collision with root package name */
        boolean f1496m;

        /* renamed from: n, reason: collision with root package name */
        boolean f1497n;

        /* renamed from: o, reason: collision with root package name */
        boolean f1498o;

        /* renamed from: p, reason: collision with root package name */
        public boolean f1499p;

        /* renamed from: q, reason: collision with root package name */
        boolean f1500q = false;

        /* renamed from: r, reason: collision with root package name */
        boolean f1501r;

        /* renamed from: s, reason: collision with root package name */
        Bundle f1502s;

        q(int i2) {
            this.f1484a = i2;
        }

        androidx.appcompat.view.menu.k a(j.a aVar) {
            if (this.f1493j == null) {
                return null;
            }
            if (this.f1494k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.f1495l, d.g.f4581j);
                this.f1494k = cVar;
                cVar.h(aVar);
                this.f1493j.b(this.f1494k);
            }
            return this.f1494k.f(this.f1490g);
        }

        public boolean b() {
            if (this.f1491h == null) {
                return false;
            }
            return this.f1492i != null || this.f1494k.b().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.f1493j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.P(this.f1494k);
            }
            this.f1493j = eVar;
            if (eVar == null || (cVar = this.f1494k) == null) {
                return;
            }
            eVar.b(cVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(AbstractC0189a.f4456a, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                themeNewTheme.applyStyle(i2, true);
            }
            themeNewTheme.resolveAttribute(AbstractC0189a.f4449B, typedValue, true);
            int i3 = typedValue.resourceId;
            if (i3 != 0) {
                themeNewTheme.applyStyle(i3, true);
            } else {
                themeNewTheme.applyStyle(d.i.f4600a, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f1495l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(d.j.f4712y0);
            this.f1485b = typedArrayObtainStyledAttributes.getResourceId(d.j.f4606B0, 0);
            this.f1489f = typedArrayObtainStyledAttributes.getResourceId(d.j.f4604A0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final class r implements j.a {
        r() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z2) {
            androidx.appcompat.view.menu.e eVarD = eVar.D();
            boolean z3 = eVarD != eVar;
            h hVar = h.this;
            if (z3) {
                eVar = eVarD;
            }
            q qVarK0 = hVar.k0(eVar);
            if (qVarK0 != null) {
                if (!z3) {
                    h.this.a0(qVarK0, z2);
                } else {
                    h.this.W(qVarK0.f1484a, qVarK0, eVarD);
                    h.this.a0(qVarK0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackT0;
            if (eVar != eVar.D()) {
                return true;
            }
            h hVar = h.this;
            if (!hVar.f1416G || (callbackT0 = hVar.t0()) == null || h.this.f1427R) {
                return true;
            }
            callbackT0.onMenuOpened(108, eVar);
            return true;
        }
    }

    h(Activity activity, androidx.appcompat.app.d dVar) {
        this(activity, null, dVar, activity);
    }

    private boolean D0(int i2, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        q qVarR0 = r0(i2, true);
        if (qVarR0.f1498o) {
            return false;
        }
        return N0(qVarR0, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean G0(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            androidx.appcompat.view.b r0 = r4.f1456u
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            r0 = 1
            androidx.appcompat.app.h$q r2 = r4.r0(r5, r0)
            if (r5 != 0) goto L43
            androidx.appcompat.widget.G r5 = r4.f1453r
            if (r5 == 0) goto L43
            boolean r5 = r5.g()
            if (r5 == 0) goto L43
            android.content.Context r5 = r4.f1446k
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r5)
            boolean r5 = r5.hasPermanentMenuKey()
            if (r5 != 0) goto L43
            androidx.appcompat.widget.G r5 = r4.f1453r
            boolean r5 = r5.c()
            if (r5 != 0) goto L3c
            boolean r5 = r4.f1427R
            if (r5 != 0) goto L62
            boolean r5 = r4.N0(r2, r6)
            if (r5 == 0) goto L62
            androidx.appcompat.widget.G r5 = r4.f1453r
            boolean r0 = r5.e()
            goto L68
        L3c:
            androidx.appcompat.widget.G r5 = r4.f1453r
            boolean r0 = r5.d()
            goto L68
        L43:
            boolean r5 = r2.f1498o
            if (r5 != 0) goto L64
            boolean r3 = r2.f1497n
            if (r3 == 0) goto L4c
            goto L64
        L4c:
            boolean r5 = r2.f1496m
            if (r5 == 0) goto L62
            boolean r5 = r2.f1501r
            if (r5 == 0) goto L5b
            r2.f1496m = r1
            boolean r5 = r4.N0(r2, r6)
            goto L5c
        L5b:
            r5 = r0
        L5c:
            if (r5 == 0) goto L62
            r4.K0(r2, r6)
            goto L68
        L62:
            r0 = r1
            goto L68
        L64:
            r4.a0(r2, r0)
            r0 = r5
        L68:
            if (r0 == 0) goto L85
            android.content.Context r4 = r4.f1446k
            android.content.Context r4 = r4.getApplicationContext()
            java.lang.String r5 = "audio"
            java.lang.Object r4 = r4.getSystemService(r5)
            android.media.AudioManager r4 = (android.media.AudioManager) r4
            if (r4 == 0) goto L7e
            r4.playSoundEffect(r1)
            goto L85
        L7e:
            java.lang.String r4 = "AppCompatDelegate"
            java.lang.String r5 = "Couldn't get audio manager"
            android.util.Log.w(r4, r5)
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.h.G0(int, android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void K0(androidx.appcompat.app.h.q r12, android.view.KeyEvent r13) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.h.K0(androidx.appcompat.app.h$q, android.view.KeyEvent):void");
    }

    private boolean M0(q qVar, int i2, KeyEvent keyEvent, int i3) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((qVar.f1496m || N0(qVar, keyEvent)) && (eVar = qVar.f1493j) != null) {
            zPerformShortcut = eVar.performShortcut(i2, keyEvent, i3);
        }
        if (zPerformShortcut && (i3 & 1) == 0 && this.f1453r == null) {
            a0(qVar, true);
        }
        return zPerformShortcut;
    }

    private boolean N0(q qVar, KeyEvent keyEvent) {
        G g2;
        G g3;
        G g4;
        if (this.f1427R) {
            return false;
        }
        if (qVar.f1496m) {
            return true;
        }
        q qVar2 = this.f1423N;
        if (qVar2 != null && qVar2 != qVar) {
            a0(qVar2, false);
        }
        Window.Callback callbackT0 = t0();
        if (callbackT0 != null) {
            qVar.f1492i = callbackT0.onCreatePanelView(qVar.f1484a);
        }
        int i2 = qVar.f1484a;
        boolean z2 = i2 == 0 || i2 == 108;
        if (z2 && (g4 = this.f1453r) != null) {
            g4.f();
        }
        if (qVar.f1492i == null) {
            if (z2) {
                L0();
            }
            androidx.appcompat.view.menu.e eVar = qVar.f1493j;
            if (eVar == null || qVar.f1501r) {
                if (eVar == null && (!x0(qVar) || qVar.f1493j == null)) {
                    return false;
                }
                if (z2 && this.f1453r != null) {
                    if (this.f1454s == null) {
                        this.f1454s = new f();
                    }
                    this.f1453r.a(qVar.f1493j, this.f1454s);
                }
                qVar.f1493j.e0();
                if (!callbackT0.onCreatePanelMenu(qVar.f1484a, qVar.f1493j)) {
                    qVar.c(null);
                    if (z2 && (g2 = this.f1453r) != null) {
                        g2.a(null, this.f1454s);
                    }
                    return false;
                }
                qVar.f1501r = false;
            }
            qVar.f1493j.e0();
            Bundle bundle = qVar.f1502s;
            if (bundle != null) {
                qVar.f1493j.Q(bundle);
                qVar.f1502s = null;
            }
            if (!callbackT0.onPreparePanel(0, qVar.f1492i, qVar.f1493j)) {
                if (z2 && (g3 = this.f1453r) != null) {
                    g3.a(null, this.f1454s);
                }
                qVar.f1493j.d0();
                return false;
            }
            boolean z3 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            qVar.f1499p = z3;
            qVar.f1493j.setQwertyMode(z3);
            qVar.f1493j.d0();
        }
        qVar.f1496m = true;
        qVar.f1497n = false;
        this.f1423N = qVar;
        return true;
    }

    private void O0(boolean z2) {
        G g2 = this.f1453r;
        if (g2 == null || !g2.g() || (ViewConfiguration.get(this.f1446k).hasPermanentMenuKey() && !this.f1453r.b())) {
            q qVarR0 = r0(0, true);
            qVarR0.f1500q = true;
            a0(qVarR0, false);
            K0(qVarR0, null);
            return;
        }
        Window.Callback callbackT0 = t0();
        if (this.f1453r.c() && z2) {
            this.f1453r.d();
            if (this.f1427R) {
                return;
            }
            callbackT0.onPanelClosed(108, r0(0, true).f1493j);
            return;
        }
        if (callbackT0 == null || this.f1427R) {
            return;
        }
        if (this.f1435Z && (this.f1436a0 & 1) != 0) {
            this.f1447l.getDecorView().removeCallbacks(this.f1437b0);
            this.f1437b0.run();
        }
        q qVarR02 = r0(0, true);
        androidx.appcompat.view.menu.e eVar = qVarR02.f1493j;
        if (eVar == null || qVarR02.f1501r || !callbackT0.onPreparePanel(0, qVarR02.f1492i, eVar)) {
            return;
        }
        callbackT0.onMenuOpened(108, qVarR02.f1493j);
        this.f1453r.e();
    }

    private boolean P(boolean z2) {
        return Q(z2, true);
    }

    private int P0(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i2 != 9) {
            return i2;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean Q(boolean z2, boolean z3) throws PackageManager.NameNotFoundException {
        if (this.f1427R) {
            return false;
        }
        int iV = V();
        int iA0 = A0(this.f1446k, iV);
        C0671b c0671bU = Build.VERSION.SDK_INT < 33 ? U(this.f1446k) : null;
        if (!z3 && c0671bU != null) {
            c0671bU = q0(this.f1446k.getResources().getConfiguration());
        }
        boolean zA1 = a1(iA0, c0671bU, z2);
        if (iV == 0) {
            p0(this.f1446k).e();
        } else {
            n nVar = this.f1433X;
            if (nVar != null) {
                nVar.a();
            }
        }
        if (iV == 3) {
            o0(this.f1446k).e();
        } else {
            n nVar2 = this.f1434Y;
            if (nVar2 != null) {
                nVar2.a();
            }
        }
        return zA1;
    }

    private void S() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f1411B.findViewById(R.id.content);
        View decorView = this.f1447l.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f1446k.obtainStyledAttributes(d.j.f4712y0);
        typedArrayObtainStyledAttributes.getValue(d.j.f4624K0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(d.j.f4626L0, contentFrameLayout.getMinWidthMinor());
        int i2 = d.j.f4620I0;
        if (typedArrayObtainStyledAttributes.hasValue(i2)) {
            typedArrayObtainStyledAttributes.getValue(i2, contentFrameLayout.getFixedWidthMajor());
        }
        int i3 = d.j.f4622J0;
        if (typedArrayObtainStyledAttributes.hasValue(i3)) {
            typedArrayObtainStyledAttributes.getValue(i3, contentFrameLayout.getFixedWidthMinor());
        }
        int i4 = d.j.f4616G0;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            typedArrayObtainStyledAttributes.getValue(i4, contentFrameLayout.getFixedHeightMajor());
        }
        int i5 = d.j.f4618H0;
        if (typedArrayObtainStyledAttributes.hasValue(i5)) {
            typedArrayObtainStyledAttributes.getValue(i5, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void T(Window window) {
        if (this.f1447l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof l) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        l lVar = new l(callback);
        this.f1448m = lVar;
        window.setCallback(lVar);
        androidx.appcompat.widget.Z zT = androidx.appcompat.widget.Z.t(this.f1446k, null, f1408l0);
        Drawable drawableG = zT.g(0);
        if (drawableG != null) {
            window.setBackgroundDrawable(drawableG);
        }
        zT.w();
        this.f1447l = window;
        if (Build.VERSION.SDK_INT < 33 || this.f1443h0 != null) {
            return;
        }
        K(null);
    }

    private boolean T0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f1447l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int V() {
        int i2 = this.f1429T;
        return i2 != -100 ? i2 : androidx.appcompat.app.f.m();
    }

    private void X0() {
        if (this.f1410A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void Y() {
        n nVar = this.f1433X;
        if (nVar != null) {
            nVar.a();
        }
        n nVar2 = this.f1434Y;
        if (nVar2 != null) {
            nVar2.a();
        }
    }

    private androidx.appcompat.app.c Y0() {
        for (Context baseContext = this.f1446k; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.c) {
                return (androidx.appcompat.app.c) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Z0(Configuration configuration) {
        Activity activity = (Activity) this.f1445j;
        if (activity instanceof androidx.lifecycle.k) {
            if (((androidx.lifecycle.k) activity).S0().b().d(f.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f1426Q || this.f1427R) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a1(int r10, x.C0671b r11, boolean r12) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            r9 = this;
            android.content.Context r1 = r9.f1446k
            r4 = 0
            r5 = 0
            r0 = r9
            r2 = r10
            r3 = r11
            android.content.res.Configuration r0 = r0.b0(r1, r2, r3, r4, r5)
            android.content.Context r1 = r9.f1446k
            int r1 = r9.n0(r1)
            android.content.res.Configuration r2 = r9.f1428S
            if (r2 != 0) goto L1f
            android.content.Context r2 = r9.f1446k
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
        L1f:
            int r3 = r2.uiMode
            r3 = r3 & 48
            int r4 = r0.uiMode
            r4 = r4 & 48
            x.b r2 = r9.q0(r2)
            r5 = 0
            if (r11 != 0) goto L30
            r6 = r5
            goto L34
        L30:
            x.b r6 = r9.q0(r0)
        L34:
            r7 = 0
            if (r3 == r4) goto L3a
            r3 = 512(0x200, float:7.17E-43)
            goto L3b
        L3a:
            r3 = r7
        L3b:
            if (r6 == 0) goto L45
            boolean r2 = r2.equals(r6)
            if (r2 != 0) goto L45
            r3 = r3 | 8196(0x2004, float:1.1485E-41)
        L45:
            int r2 = ~r1
            r2 = r2 & r3
            r8 = 1
            if (r2 == 0) goto L8c
            if (r12 == 0) goto L8c
            boolean r12 = r9.f1425P
            if (r12 == 0) goto L8c
            boolean r12 = androidx.appcompat.app.h.f1409m0
            if (r12 != 0) goto L58
            boolean r12 = r9.f1426Q
            if (r12 == 0) goto L8c
        L58:
            java.lang.Object r12 = r9.f1445j
            boolean r2 = r12 instanceof android.app.Activity
            if (r2 == 0) goto L8c
            android.app.Activity r12 = (android.app.Activity) r12
            boolean r12 = r12.isChild()
            if (r12 != 0) goto L8c
            int r12 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r12 < r2) goto L83
            r12 = r3 & 8192(0x2000, float:1.148E-41)
            if (r12 == 0) goto L83
            java.lang.Object r12 = r9.f1445j
            android.app.Activity r12 = (android.app.Activity) r12
            android.view.Window r12 = r12.getWindow()
            android.view.View r12 = r12.getDecorView()
            int r0 = r0.getLayoutDirection()
            r12.setLayoutDirection(r0)
        L83:
            java.lang.Object r12 = r9.f1445j
            android.app.Activity r12 = (android.app.Activity) r12
            q.AbstractC0559a.j(r12)
            r12 = r8
            goto L8d
        L8c:
            r12 = r7
        L8d:
            if (r12 != 0) goto L9a
            if (r3 == 0) goto L9a
            r12 = r3 & r1
            if (r12 != r3) goto L96
            r7 = r8
        L96:
            r9.c1(r4, r6, r7, r5)
            goto L9b
        L9a:
            r8 = r12
        L9b:
            if (r8 == 0) goto Lb7
            java.lang.Object r12 = r9.f1445j
            boolean r0 = r12 instanceof androidx.appcompat.app.c
            if (r0 == 0) goto Lb7
            r0 = r3 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto Lac
            androidx.appcompat.app.c r12 = (androidx.appcompat.app.c) r12
            r12.V1(r10)
        Lac:
            r10 = r3 & 4
            if (r10 == 0) goto Lb7
            java.lang.Object r10 = r9.f1445j
            androidx.appcompat.app.c r10 = (androidx.appcompat.app.c) r10
            r10.U1(r11)
        Lb7:
            if (r6 == 0) goto Lca
            android.content.Context r10 = r9.f1446k
            android.content.res.Resources r10 = r10.getResources()
            android.content.res.Configuration r10 = r10.getConfiguration()
            x.b r10 = r9.q0(r10)
            r9.R0(r10)
        Lca:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.h.a1(int, x.b, boolean):boolean");
    }

    private Configuration b0(Context context, int i2, C0671b c0671b, Configuration configuration, boolean z2) {
        int i3 = i2 != 1 ? i2 != 2 ? z2 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        if (c0671b != null) {
            Q0(configuration2, c0671b);
        }
        return configuration2;
    }

    private ViewGroup c0() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f1446k.obtainStyledAttributes(d.j.f4712y0);
        int i2 = d.j.f4610D0;
        if (!typedArrayObtainStyledAttributes.hasValue(i2)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(d.j.f4628M0, false)) {
            G(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i2, false)) {
            G(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(d.j.f4612E0, false)) {
            G(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(d.j.f4614F0, false)) {
            G(10);
        }
        this.f1419J = typedArrayObtainStyledAttributes.getBoolean(d.j.f4714z0, false);
        typedArrayObtainStyledAttributes.recycle();
        j0();
        this.f1447l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1446k);
        if (this.f1420K) {
            viewGroup = this.f1418I ? (ViewGroup) layoutInflaterFrom.inflate(d.g.f4586o, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(d.g.f4585n, (ViewGroup) null);
        } else if (this.f1419J) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(d.g.f4577f, (ViewGroup) null);
            this.f1417H = false;
            this.f1416G = false;
        } else if (this.f1416G) {
            TypedValue typedValue = new TypedValue();
            this.f1446k.getTheme().resolveAttribute(AbstractC0189a.f4459d, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f1446k, typedValue.resourceId) : this.f1446k).inflate(d.g.f4587p, (ViewGroup) null);
            G g2 = (G) viewGroup.findViewById(d.f.f4561p);
            this.f1453r = g2;
            g2.setWindowCallback(t0());
            if (this.f1417H) {
                this.f1453r.k(109);
            }
            if (this.f1414E) {
                this.f1453r.k(2);
            }
            if (this.f1415F) {
                this.f1453r.k(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f1416G + ", windowActionBarOverlay: " + this.f1417H + ", android:windowIsFloating: " + this.f1419J + ", windowActionModeOverlay: " + this.f1418I + ", windowNoTitle: " + this.f1420K + " }");
        }
        L.O(viewGroup, new b());
        if (this.f1453r == null) {
            this.f1412C = (TextView) viewGroup.findViewById(d.f.f4542B);
        }
        g0.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(d.f.f4547b);
        ViewGroup viewGroup2 = (ViewGroup) this.f1447l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f1447l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void c1(int i2, C0671b c0671b, boolean z2, Configuration configuration) {
        Resources resources = this.f1446k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i2 | (resources.getConfiguration().uiMode & (-49));
        if (c0671b != null) {
            Q0(configuration2, c0671b);
        }
        resources.updateConfiguration(configuration2, null);
        int i3 = this.f1430U;
        if (i3 != 0) {
            this.f1446k.setTheme(i3);
            this.f1446k.getTheme().applyStyle(this.f1430U, true);
        }
        if (z2 && (this.f1445j instanceof Activity)) {
            Z0(configuration2);
        }
    }

    private void e1(View view) {
        view.setBackgroundColor((L.t(view) & 8192) != 0 ? AbstractC0588a.b(this.f1446k, AbstractC0191c.f4484b) : AbstractC0588a.b(this.f1446k, AbstractC0191c.f4483a));
    }

    private void i0() {
        if (this.f1410A) {
            return;
        }
        this.f1411B = c0();
        CharSequence charSequenceS0 = s0();
        if (!TextUtils.isEmpty(charSequenceS0)) {
            G g2 = this.f1453r;
            if (g2 != null) {
                g2.setWindowTitle(charSequenceS0);
            } else if (L0() != null) {
                L0().t(charSequenceS0);
            } else {
                TextView textView = this.f1412C;
                if (textView != null) {
                    textView.setText(charSequenceS0);
                }
            }
        }
        S();
        J0(this.f1411B);
        this.f1410A = true;
        q qVarR0 = r0(0, false);
        if (this.f1427R) {
            return;
        }
        if (qVarR0 == null || qVarR0.f1493j == null) {
            y0(108);
        }
    }

    private void j0() {
        if (this.f1447l == null) {
            Object obj = this.f1445j;
            if (obj instanceof Activity) {
                T(((Activity) obj).getWindow());
            }
        }
        if (this.f1447l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration l0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f2 = configuration.fontScale;
            float f3 = configuration2.fontScale;
            if (f2 != f3) {
                configuration3.fontScale = f3;
            }
            int i2 = configuration.mcc;
            int i3 = configuration2.mcc;
            if (i2 != i3) {
                configuration3.mcc = i3;
            }
            int i4 = configuration.mnc;
            int i5 = configuration2.mnc;
            if (i4 != i5) {
                configuration3.mnc = i5;
            }
            i.a(configuration, configuration2, configuration3);
            int i6 = configuration.touchscreen;
            int i7 = configuration2.touchscreen;
            if (i6 != i7) {
                configuration3.touchscreen = i7;
            }
            int i8 = configuration.keyboard;
            int i9 = configuration2.keyboard;
            if (i8 != i9) {
                configuration3.keyboard = i9;
            }
            int i10 = configuration.keyboardHidden;
            int i11 = configuration2.keyboardHidden;
            if (i10 != i11) {
                configuration3.keyboardHidden = i11;
            }
            int i12 = configuration.navigation;
            int i13 = configuration2.navigation;
            if (i12 != i13) {
                configuration3.navigation = i13;
            }
            int i14 = configuration.navigationHidden;
            int i15 = configuration2.navigationHidden;
            if (i14 != i15) {
                configuration3.navigationHidden = i15;
            }
            int i16 = configuration.orientation;
            int i17 = configuration2.orientation;
            if (i16 != i17) {
                configuration3.orientation = i17;
            }
            int i18 = configuration.screenLayout & 15;
            int i19 = configuration2.screenLayout;
            if (i18 != (i19 & 15)) {
                configuration3.screenLayout |= i19 & 15;
            }
            int i20 = configuration.screenLayout & 192;
            int i21 = configuration2.screenLayout;
            if (i20 != (i21 & 192)) {
                configuration3.screenLayout |= i21 & 192;
            }
            int i22 = configuration.screenLayout & 48;
            int i23 = configuration2.screenLayout;
            if (i22 != (i23 & 48)) {
                configuration3.screenLayout |= i23 & 48;
            }
            int i24 = configuration.screenLayout & 768;
            int i25 = configuration2.screenLayout;
            if (i24 != (i25 & 768)) {
                configuration3.screenLayout |= i25 & 768;
            }
            j.a(configuration, configuration2, configuration3);
            int i26 = configuration.uiMode & 15;
            int i27 = configuration2.uiMode;
            if (i26 != (i27 & 15)) {
                configuration3.uiMode |= i27 & 15;
            }
            int i28 = configuration.uiMode & 48;
            int i29 = configuration2.uiMode;
            if (i28 != (i29 & 48)) {
                configuration3.uiMode |= i29 & 48;
            }
            int i30 = configuration.screenWidthDp;
            int i31 = configuration2.screenWidthDp;
            if (i30 != i31) {
                configuration3.screenWidthDp = i31;
            }
            int i32 = configuration.screenHeightDp;
            int i33 = configuration2.screenHeightDp;
            if (i32 != i33) {
                configuration3.screenHeightDp = i33;
            }
            int i34 = configuration.smallestScreenWidthDp;
            int i35 = configuration2.smallestScreenWidthDp;
            if (i34 != i35) {
                configuration3.smallestScreenWidthDp = i35;
            }
            int i36 = configuration.densityDpi;
            int i37 = configuration2.densityDpi;
            if (i36 != i37) {
                configuration3.densityDpi = i37;
            }
        }
        return configuration3;
    }

    private int n0(Context context) throws PackageManager.NameNotFoundException {
        if (!this.f1432W && (this.f1445j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f1445j.getClass()), 269221888);
                if (activityInfo != null) {
                    this.f1431V = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e2) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e2);
                this.f1431V = 0;
            }
        }
        this.f1432W = true;
        return this.f1431V;
    }

    private n o0(Context context) {
        if (this.f1434Y == null) {
            this.f1434Y = new m(context);
        }
        return this.f1434Y;
    }

    private n p0(Context context) {
        if (this.f1433X == null) {
            this.f1433X = new o(v.a(context));
        }
        return this.f1433X;
    }

    private void u0() {
        i0();
        if (this.f1416G && this.f1450o == null) {
            Object obj = this.f1445j;
            if (obj instanceof Activity) {
                this.f1450o = new w((Activity) this.f1445j, this.f1417H);
            } else if (obj instanceof Dialog) {
                this.f1450o = new w((Dialog) this.f1445j);
            }
            androidx.appcompat.app.a aVar = this.f1450o;
            if (aVar != null) {
                aVar.r(this.f1438c0);
            }
        }
    }

    private boolean v0(q qVar) {
        View view = qVar.f1492i;
        if (view != null) {
            qVar.f1491h = view;
            return true;
        }
        if (qVar.f1493j == null) {
            return false;
        }
        if (this.f1455t == null) {
            this.f1455t = new r();
        }
        View view2 = (View) qVar.a(this.f1455t);
        qVar.f1491h = view2;
        return view2 != null;
    }

    private boolean w0(q qVar) {
        qVar.d(m0());
        qVar.f1490g = new p(qVar.f1495l);
        qVar.f1486c = 81;
        return true;
    }

    private boolean x0(q qVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f1446k;
        int i2 = qVar.f1484a;
        if ((i2 == 0 || i2 == 108) && this.f1453r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(AbstractC0189a.f4459d, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(AbstractC0189a.f4460e, typedValue, true);
            } else {
                theme.resolveAttribute(AbstractC0189a.f4460e, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.S(this);
        qVar.c(eVar);
        return true;
    }

    private void y0(int i2) {
        this.f1436a0 = (1 << i2) | this.f1436a0;
        if (this.f1435Z) {
            return;
        }
        L.C(this.f1447l.getDecorView(), this.f1437b0);
        this.f1435Z = true;
    }

    @Override // androidx.appcompat.app.f
    public void A() {
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null) {
            aVarR.s(true);
        }
    }

    int A0(Context context, int i2) {
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return p0(context).c();
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3) {
                    return o0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i2;
    }

    @Override // androidx.appcompat.app.f
    public void B(Bundle bundle) {
    }

    boolean B0() {
        boolean z2 = this.f1424O;
        this.f1424O = false;
        q qVarR0 = r0(0, false);
        if (qVarR0 != null && qVarR0.f1498o) {
            if (!z2) {
                a0(qVarR0, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f1456u;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a aVarR = r();
        return aVarR != null && aVarR.h();
    }

    @Override // androidx.appcompat.app.f
    public void C() throws PackageManager.NameNotFoundException {
        Q(true, false);
    }

    boolean C0(int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            this.f1424O = (keyEvent.getFlags() & 128) != 0;
        } else if (i2 == 82) {
            D0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public void D() {
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null) {
            aVarR.s(false);
        }
    }

    boolean E0(int i2, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null && aVarR.o(i2, keyEvent)) {
            return true;
        }
        q qVar = this.f1423N;
        if (qVar != null && M0(qVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            q qVar2 = this.f1423N;
            if (qVar2 != null) {
                qVar2.f1497n = true;
            }
            return true;
        }
        if (this.f1423N == null) {
            q qVarR0 = r0(0, true);
            N0(qVarR0, keyEvent);
            boolean zM0 = M0(qVarR0, keyEvent.getKeyCode(), keyEvent, 1);
            qVarR0.f1496m = false;
            if (zM0) {
                return true;
            }
        }
        return false;
    }

    boolean F0(int i2, KeyEvent keyEvent) {
        if (i2 != 4) {
            if (i2 == 82) {
                G0(0, keyEvent);
                return true;
            }
        } else if (B0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public boolean G(int i2) {
        int iP0 = P0(i2);
        if (this.f1420K && iP0 == 108) {
            return false;
        }
        if (this.f1416G && iP0 == 1) {
            this.f1416G = false;
        }
        if (iP0 == 1) {
            X0();
            this.f1420K = true;
            return true;
        }
        if (iP0 == 2) {
            X0();
            this.f1414E = true;
            return true;
        }
        if (iP0 == 5) {
            X0();
            this.f1415F = true;
            return true;
        }
        if (iP0 == 10) {
            X0();
            this.f1418I = true;
            return true;
        }
        if (iP0 == 108) {
            X0();
            this.f1416G = true;
            return true;
        }
        if (iP0 != 109) {
            return this.f1447l.requestFeature(iP0);
        }
        X0();
        this.f1417H = true;
        return true;
    }

    @Override // androidx.appcompat.app.f
    public void H(int i2) {
        i0();
        ViewGroup viewGroup = (ViewGroup) this.f1411B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f1446k).inflate(i2, viewGroup);
        this.f1448m.c(this.f1447l.getCallback());
    }

    void H0(int i2) {
        androidx.appcompat.app.a aVarR;
        if (i2 != 108 || (aVarR = r()) == null) {
            return;
        }
        aVarR.i(true);
    }

    @Override // androidx.appcompat.app.f
    public void I(View view) {
        i0();
        ViewGroup viewGroup = (ViewGroup) this.f1411B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f1448m.c(this.f1447l.getCallback());
    }

    void I0(int i2) {
        if (i2 == 108) {
            androidx.appcompat.app.a aVarR = r();
            if (aVarR != null) {
                aVarR.i(false);
                return;
            }
            return;
        }
        if (i2 == 0) {
            q qVarR0 = r0(i2, true);
            if (qVarR0.f1498o) {
                a0(qVarR0, false);
            }
        }
    }

    @Override // androidx.appcompat.app.f
    public void J(View view, ViewGroup.LayoutParams layoutParams) {
        i0();
        ViewGroup viewGroup = (ViewGroup) this.f1411B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f1448m.c(this.f1447l.getCallback());
    }

    void J0(ViewGroup viewGroup) {
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // androidx.appcompat.app.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void K(android.window.OnBackInvokedDispatcher r3) {
        /*
            r2 = this;
            super.K(r3)
            android.window.OnBackInvokedDispatcher r0 = r2.f1443h0
            if (r0 == 0) goto L11
            android.window.OnBackInvokedCallback r1 = r2.f1444i0
            if (r1 == 0) goto L11
            androidx.appcompat.app.h.k.c(r0, r1)
            r0 = 0
            r2.f1444i0 = r0
        L11:
            if (r3 != 0) goto L2c
            java.lang.Object r0 = r2.f1445j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L2c
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L2c
            java.lang.Object r3 = r2.f1445j
            android.app.Activity r3 = (android.app.Activity) r3
            android.window.OnBackInvokedDispatcher r3 = androidx.appcompat.app.h.k.a(r3)
            r2.f1443h0 = r3
            goto L2e
        L2c:
            r2.f1443h0 = r3
        L2e:
            r2.b1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.h.K(android.window.OnBackInvokedDispatcher):void");
    }

    @Override // androidx.appcompat.app.f
    public void L(int i2) {
        this.f1430U = i2;
    }

    final androidx.appcompat.app.a L0() {
        return this.f1450o;
    }

    @Override // androidx.appcompat.app.f
    public final void M(CharSequence charSequence) {
        this.f1452q = charSequence;
        G g2 = this.f1453r;
        if (g2 != null) {
            g2.setWindowTitle(charSequence);
            return;
        }
        if (L0() != null) {
            L0().t(charSequence);
            return;
        }
        TextView textView = this.f1412C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    void Q0(Configuration configuration, C0671b c0671b) {
        i.d(configuration, c0671b);
    }

    public boolean R() {
        return P(true);
    }

    void R0(C0671b c0671b) {
        i.c(c0671b);
    }

    final boolean S0() {
        ViewGroup viewGroup;
        return this.f1410A && (viewGroup = this.f1411B) != null && viewGroup.isLaidOut();
    }

    C0671b U(Context context) {
        C0671b c0671bQ;
        if (Build.VERSION.SDK_INT >= 33 || (c0671bQ = androidx.appcompat.app.f.q()) == null) {
            return null;
        }
        C0671b c0671bQ0 = q0(context.getApplicationContext().getResources().getConfiguration());
        C0671b c0671bB = t.b(c0671bQ, c0671bQ0);
        return c0671bB.e() ? c0671bQ0 : c0671bB;
    }

    boolean U0() {
        if (this.f1443h0 == null) {
            return false;
        }
        q qVarR0 = r0(0, false);
        return (qVarR0 != null && qVarR0.f1498o) || this.f1456u != null;
    }

    public androidx.appcompat.view.b V0(b.a aVar) {
        androidx.appcompat.app.d dVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.f1456u;
        if (bVar != null) {
            bVar.c();
        }
        g gVar = new g(aVar);
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null) {
            androidx.appcompat.view.b bVarU = aVarR.u(gVar);
            this.f1456u = bVarU;
            if (bVarU != null && (dVar = this.f1449n) != null) {
                dVar.r0(bVarU);
            }
        }
        if (this.f1456u == null) {
            this.f1456u = W0(gVar);
        }
        b1();
        return this.f1456u;
    }

    void W(int i2, q qVar, Menu menu) {
        if (menu == null) {
            if (qVar == null && i2 >= 0) {
                q[] qVarArr = this.f1422M;
                if (i2 < qVarArr.length) {
                    qVar = qVarArr[i2];
                }
            }
            if (qVar != null) {
                menu = qVar.f1493j;
            }
        }
        if ((qVar == null || qVar.f1498o) && !this.f1427R) {
            this.f1448m.d(this.f1447l.getCallback(), i2, menu);
        }
    }

    androidx.appcompat.view.b W0(b.a aVar) {
        androidx.appcompat.view.b bVarV0;
        Context dVar;
        androidx.appcompat.app.d dVar2;
        h0();
        androidx.appcompat.view.b bVar = this.f1456u;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof g)) {
            aVar = new g(aVar);
        }
        androidx.appcompat.app.d dVar3 = this.f1449n;
        if (dVar3 == null || this.f1427R) {
            bVarV0 = null;
        } else {
            try {
                bVarV0 = dVar3.V0(aVar);
            } catch (AbstractMethodError unused) {
            }
        }
        if (bVarV0 != null) {
            this.f1456u = bVarV0;
        } else {
            if (this.f1457v == null) {
                if (this.f1419J) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f1446k.getTheme();
                    theme.resolveAttribute(AbstractC0189a.f4459d, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f1446k.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.view.d(this.f1446k, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f1446k;
                    }
                    this.f1457v = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, AbstractC0189a.f4461f);
                    this.f1458w = popupWindow;
                    androidx.core.widget.g.b(popupWindow, 2);
                    this.f1458w.setContentView(this.f1457v);
                    this.f1458w.setWidth(-1);
                    dVar.getTheme().resolveAttribute(AbstractC0189a.f4457b, typedValue, true);
                    this.f1457v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.f1458w.setHeight(-2);
                    this.f1459x = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f1411B.findViewById(d.f.f4553h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(m0()));
                        this.f1457v = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.f1457v != null) {
                h0();
                this.f1457v.k();
                androidx.appcompat.view.e eVar = new androidx.appcompat.view.e(this.f1457v.getContext(), this.f1457v, aVar, this.f1458w == null);
                if (aVar.c(eVar, eVar.e())) {
                    eVar.k();
                    this.f1457v.h(eVar);
                    this.f1456u = eVar;
                    if (S0()) {
                        this.f1457v.setAlpha(0.0f);
                        V vB = L.c(this.f1457v).b(1.0f);
                        this.f1460y = vB;
                        vB.h(new e());
                    } else {
                        this.f1457v.setAlpha(1.0f);
                        this.f1457v.setVisibility(0);
                        if (this.f1457v.getParent() instanceof View) {
                            L.E((View) this.f1457v.getParent());
                        }
                    }
                    if (this.f1458w != null) {
                        this.f1447l.getDecorView().post(this.f1459x);
                    }
                } else {
                    this.f1456u = null;
                }
            }
        }
        androidx.appcompat.view.b bVar2 = this.f1456u;
        if (bVar2 != null && (dVar2 = this.f1449n) != null) {
            dVar2.r0(bVar2);
        }
        b1();
        return this.f1456u;
    }

    void X(androidx.appcompat.view.menu.e eVar) {
        if (this.f1421L) {
            return;
        }
        this.f1421L = true;
        this.f1453r.l();
        Window.Callback callbackT0 = t0();
        if (callbackT0 != null && !this.f1427R) {
            callbackT0.onPanelClosed(108, eVar);
        }
        this.f1421L = false;
    }

    void Z(int i2) {
        a0(r0(i2, true), true);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        q qVarK0;
        Window.Callback callbackT0 = t0();
        if (callbackT0 == null || this.f1427R || (qVarK0 = k0(eVar.D())) == null) {
            return false;
        }
        return callbackT0.onMenuItemSelected(qVarK0.f1484a, menuItem);
    }

    void a0(q qVar, boolean z2) {
        ViewGroup viewGroup;
        G g2;
        if (z2 && qVar.f1484a == 0 && (g2 = this.f1453r) != null && g2.c()) {
            X(qVar.f1493j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f1446k.getSystemService("window");
        if (windowManager != null && qVar.f1498o && (viewGroup = qVar.f1490g) != null) {
            windowManager.removeView(viewGroup);
            if (z2) {
                W(qVar.f1484a, qVar, null);
            }
        }
        qVar.f1496m = false;
        qVar.f1497n = false;
        qVar.f1498o = false;
        qVar.f1491h = null;
        qVar.f1500q = true;
        if (this.f1423N == qVar) {
            this.f1423N = null;
        }
        if (qVar.f1484a == 0) {
            b1();
        }
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        O0(true);
    }

    void b1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zU0 = U0();
            if (zU0 && this.f1444i0 == null) {
                this.f1444i0 = k.b(this.f1443h0, this);
            } else {
                if (zU0 || (onBackInvokedCallback = this.f1444i0) == null) {
                    return;
                }
                k.c(this.f1443h0, onBackInvokedCallback);
                this.f1444i0 = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View d0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z2;
        if (this.f1441f0 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f1446k.obtainStyledAttributes(d.j.f4712y0);
            String string = typedArrayObtainStyledAttributes.getString(d.j.f4608C0);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f1441f0 = new androidx.appcompat.app.q();
            } else {
                try {
                    this.f1441f0 = (androidx.appcompat.app.q) this.f1446k.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f1441f0 = new androidx.appcompat.app.q();
                }
            }
        }
        boolean z3 = f1407k0;
        boolean zT0 = false;
        if (z3) {
            if (this.f1442g0 == null) {
                this.f1442g0 = new s();
            }
            if (this.f1442g0.a(attributeSet)) {
                z2 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zT0 = T0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zT0 = true;
                }
                z2 = zT0;
            }
        } else {
            z2 = zT0;
        }
        return this.f1441f0.r(view, str, context, attributeSet, z2, z3, true, f0.c());
    }

    final int d1(Z z2, Rect rect) {
        boolean z3;
        boolean z4;
        int iK = z2 != null ? z2.k() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.f1457v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z3 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1457v.getLayoutParams();
            if (this.f1457v.isShown()) {
                if (this.f1439d0 == null) {
                    this.f1439d0 = new Rect();
                    this.f1440e0 = new Rect();
                }
                Rect rect2 = this.f1439d0;
                Rect rect3 = this.f1440e0;
                if (z2 == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(z2.i(), z2.k(), z2.j(), z2.h());
                }
                g0.a(this.f1411B, rect2, rect3);
                int i2 = rect2.top;
                int i3 = rect2.left;
                int i4 = rect2.right;
                Z zQ = L.q(this.f1411B);
                int i5 = zQ == null ? 0 : zQ.i();
                int iJ = zQ == null ? 0 : zQ.j();
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z4 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z4 = true;
                }
                if (i2 <= 0 || this.f1413D != null) {
                    View view = this.f1413D;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i6 = marginLayoutParams2.height;
                        int i7 = marginLayoutParams.topMargin;
                        if (i6 != i7 || marginLayoutParams2.leftMargin != i5 || marginLayoutParams2.rightMargin != iJ) {
                            marginLayoutParams2.height = i7;
                            marginLayoutParams2.leftMargin = i5;
                            marginLayoutParams2.rightMargin = iJ;
                            this.f1413D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f1446k);
                    this.f1413D = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i5;
                    layoutParams.rightMargin = iJ;
                    this.f1411B.addView(this.f1413D, -1, layoutParams);
                }
                View view3 = this.f1413D;
                z = view3 != null;
                if (z && view3.getVisibility() != 0) {
                    e1(this.f1413D);
                }
                if (!this.f1418I && z) {
                    iK = 0;
                }
                z3 = z;
                z = z4;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z3 = false;
            } else {
                z3 = false;
                z = false;
            }
            if (z) {
                this.f1457v.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f1413D;
        if (view4 != null) {
            view4.setVisibility(z3 ? 0 : 8);
        }
        return iK;
    }

    @Override // androidx.appcompat.app.f
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        i0();
        ((ViewGroup) this.f1411B.findViewById(R.id.content)).addView(view, layoutParams);
        this.f1448m.c(this.f1447l.getCallback());
    }

    void e0() {
        androidx.appcompat.view.menu.e eVar;
        G g2 = this.f1453r;
        if (g2 != null) {
            g2.l();
        }
        if (this.f1458w != null) {
            this.f1447l.getDecorView().removeCallbacks(this.f1459x);
            if (this.f1458w.isShowing()) {
                try {
                    this.f1458w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f1458w = null;
        }
        h0();
        q qVarR0 = r0(0, false);
        if (qVarR0 == null || (eVar = qVarR0.f1493j) == null) {
            return;
        }
        eVar.close();
    }

    boolean f0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f1445j;
        if (((obj instanceof AbstractC0089s.a) || (obj instanceof androidx.appcompat.app.p)) && (decorView = this.f1447l.getDecorView()) != null && AbstractC0089s.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f1448m.b(this.f1447l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? C0(keyCode, keyEvent) : F0(keyCode, keyEvent);
    }

    @Override // androidx.appcompat.app.f
    public Context g(Context context) {
        this.f1425P = true;
        int iA0 = A0(context, V());
        if (androidx.appcompat.app.f.u(context)) {
            androidx.appcompat.app.f.O(context);
        }
        C0671b c0671bU = U(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(b0(context, iA0, c0671bU, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context).a(b0(context, iA0, c0671bU, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f1409m0) {
            return super.g(context);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationB0 = b0(context, iA0, c0671bU, !configuration2.equals(configuration3) ? l0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, d.i.f4601b);
        dVar.a(configurationB0);
        try {
            if (context.getTheme() != null) {
                f.C0064f.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.g(dVar);
    }

    void g0(int i2) {
        q qVarR0;
        q qVarR02 = r0(i2, true);
        if (qVarR02.f1493j != null) {
            Bundle bundle = new Bundle();
            qVarR02.f1493j.R(bundle);
            if (bundle.size() > 0) {
                qVarR02.f1502s = bundle;
            }
            qVarR02.f1493j.e0();
            qVarR02.f1493j.clear();
        }
        qVarR02.f1501r = true;
        qVarR02.f1500q = true;
        if ((i2 != 108 && i2 != 0) || this.f1453r == null || (qVarR0 = r0(0, false)) == null) {
            return;
        }
        qVarR0.f1496m = false;
        N0(qVarR0, null);
    }

    void h0() {
        V v2 = this.f1460y;
        if (v2 != null) {
            v2.c();
        }
    }

    @Override // androidx.appcompat.app.f
    public View j(int i2) {
        i0();
        return this.f1447l.findViewById(i2);
    }

    q k0(Menu menu) {
        q[] qVarArr = this.f1422M;
        int length = qVarArr != null ? qVarArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            q qVar = qVarArr[i2];
            if (qVar != null && qVar.f1493j == menu) {
                return qVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.f
    public Context l() {
        return this.f1446k;
    }

    final Context m0() {
        androidx.appcompat.app.a aVarR = r();
        Context contextK = aVarR != null ? aVarR.k() : null;
        return contextK == null ? this.f1446k : contextK;
    }

    @Override // androidx.appcompat.app.f
    public int n() {
        return this.f1429T;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return d0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.f
    public MenuInflater p() {
        if (this.f1451p == null) {
            u0();
            androidx.appcompat.app.a aVar = this.f1450o;
            this.f1451p = new androidx.appcompat.view.g(aVar != null ? aVar.k() : this.f1446k);
        }
        return this.f1451p;
    }

    C0671b q0(Configuration configuration) {
        return i.b(configuration);
    }

    @Override // androidx.appcompat.app.f
    public androidx.appcompat.app.a r() {
        u0();
        return this.f1450o;
    }

    protected q r0(int i2, boolean z2) {
        q[] qVarArr = this.f1422M;
        if (qVarArr == null || qVarArr.length <= i2) {
            q[] qVarArr2 = new q[i2 + 1];
            if (qVarArr != null) {
                System.arraycopy(qVarArr, 0, qVarArr2, 0, qVarArr.length);
            }
            this.f1422M = qVarArr2;
            qVarArr = qVarArr2;
        }
        q qVar = qVarArr[i2];
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(i2);
        qVarArr[i2] = qVar2;
        return qVar2;
    }

    @Override // androidx.appcompat.app.f
    public void s() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1446k);
        if (layoutInflaterFrom.getFactory() == null) {
            AbstractC0090t.a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof h) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    final CharSequence s0() {
        Object obj = this.f1445j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f1452q;
    }

    @Override // androidx.appcompat.app.f
    public void t() {
        if (L0() == null || r().l()) {
            return;
        }
        y0(0);
    }

    final Window.Callback t0() {
        return this.f1447l.getCallback();
    }

    @Override // androidx.appcompat.app.f
    public void w(Configuration configuration) throws PackageManager.NameNotFoundException {
        androidx.appcompat.app.a aVarR;
        if (this.f1416G && this.f1410A && (aVarR = r()) != null) {
            aVarR.m(configuration);
        }
        C0123k.b().g(this.f1446k);
        this.f1428S = new Configuration(this.f1446k.getResources().getConfiguration());
        Q(false, false);
    }

    @Override // androidx.appcompat.app.f
    public void x(Bundle bundle) {
        String strC;
        this.f1425P = true;
        P(false);
        j0();
        Object obj = this.f1445j;
        if (obj instanceof Activity) {
            try {
                strC = q.g.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                androidx.appcompat.app.a aVarL0 = L0();
                if (aVarL0 == null) {
                    this.f1438c0 = true;
                } else {
                    aVarL0.r(true);
                }
            }
            androidx.appcompat.app.f.d(this);
        }
        this.f1428S = new Configuration(this.f1446k.getResources().getConfiguration());
        this.f1426Q = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    @Override // androidx.appcompat.app.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f1445j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.f.E(r3)
        L9:
            boolean r0 = r3.f1435Z
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.f1447l
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f1437b0
            r0.removeCallbacks(r1)
        L18:
            r0 = 1
            r3.f1427R = r0
            int r0 = r3.f1429T
            r1 = -100
            if (r0 == r1) goto L45
            java.lang.Object r0 = r3.f1445j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L45
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L45
            k.i r0 = androidx.appcompat.app.h.f1406j0
            java.lang.Object r1 = r3.f1445j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f1429T
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L54
        L45:
            k.i r0 = androidx.appcompat.app.h.f1406j0
            java.lang.Object r1 = r3.f1445j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L54:
            androidx.appcompat.app.a r0 = r3.f1450o
            if (r0 == 0) goto L5b
            r0.n()
        L5b:
            r3.Y()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.h.y():void");
    }

    @Override // androidx.appcompat.app.f
    public void z(Bundle bundle) {
        i0();
    }

    public boolean z0() {
        return this.f1461z;
    }

    h(Dialog dialog, androidx.appcompat.app.d dVar) {
        this(dialog.getContext(), dialog.getWindow(), dVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private h(Context context, Window window, androidx.appcompat.app.d dVar, Object obj) {
        androidx.appcompat.app.c cVarY0;
        this.f1460y = null;
        this.f1461z = true;
        this.f1429T = -100;
        this.f1437b0 = new a();
        this.f1446k = context;
        this.f1449n = dVar;
        this.f1445j = obj;
        if (this.f1429T == -100 && (obj instanceof Dialog) && (cVarY0 = Y0()) != null) {
            this.f1429T = cVarY0.Q1().n();
        }
        if (this.f1429T == -100) {
            k.i iVar = f1406j0;
            Integer num = (Integer) iVar.get(obj.getClass().getName());
            if (num != null) {
                this.f1429T = num.intValue();
                iVar.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            T(window);
        }
        C0123k.h();
    }
}
