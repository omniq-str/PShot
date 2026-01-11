package androidx.appcompat.app;

import B.L;
import B.V;
import B.W;
import B.X;
import B.Y;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.H;
import androidx.appcompat.widget.Toolbar;
import d.AbstractC0189a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class w extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {

    /* renamed from: D, reason: collision with root package name */
    private static final Interpolator f1531D = new AccelerateInterpolator();

    /* renamed from: E, reason: collision with root package name */
    private static final Interpolator f1532E = new DecelerateInterpolator();

    /* renamed from: a, reason: collision with root package name */
    Context f1536a;

    /* renamed from: b, reason: collision with root package name */
    private Context f1537b;

    /* renamed from: c, reason: collision with root package name */
    private Activity f1538c;

    /* renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f1539d;

    /* renamed from: e, reason: collision with root package name */
    ActionBarContainer f1540e;

    /* renamed from: f, reason: collision with root package name */
    H f1541f;

    /* renamed from: g, reason: collision with root package name */
    ActionBarContextView f1542g;

    /* renamed from: h, reason: collision with root package name */
    View f1543h;

    /* renamed from: k, reason: collision with root package name */
    private boolean f1546k;

    /* renamed from: l, reason: collision with root package name */
    d f1547l;

    /* renamed from: m, reason: collision with root package name */
    androidx.appcompat.view.b f1548m;

    /* renamed from: n, reason: collision with root package name */
    b.a f1549n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f1550o;

    /* renamed from: q, reason: collision with root package name */
    private boolean f1552q;

    /* renamed from: t, reason: collision with root package name */
    boolean f1555t;

    /* renamed from: u, reason: collision with root package name */
    boolean f1556u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1557v;

    /* renamed from: x, reason: collision with root package name */
    androidx.appcompat.view.h f1559x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f1560y;

    /* renamed from: z, reason: collision with root package name */
    boolean f1561z;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f1544i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private int f1545j = -1;

    /* renamed from: p, reason: collision with root package name */
    private ArrayList f1551p = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    private int f1553r = 0;

    /* renamed from: s, reason: collision with root package name */
    boolean f1554s = true;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1558w = true;

    /* renamed from: A, reason: collision with root package name */
    final W f1533A = new a();

    /* renamed from: B, reason: collision with root package name */
    final W f1534B = new b();

    /* renamed from: C, reason: collision with root package name */
    final Y f1535C = new c();

    class a extends X {
        a() {
        }

        @Override // B.W
        public void a(View view) {
            View view2;
            w wVar = w.this;
            if (wVar.f1554s && (view2 = wVar.f1543h) != null) {
                view2.setTranslationY(0.0f);
                w.this.f1540e.setTranslationY(0.0f);
            }
            w.this.f1540e.setVisibility(8);
            w.this.f1540e.setTransitioning(false);
            w wVar2 = w.this;
            wVar2.f1559x = null;
            wVar2.x();
            ActionBarOverlayLayout actionBarOverlayLayout = w.this.f1539d;
            if (actionBarOverlayLayout != null) {
                L.E(actionBarOverlayLayout);
            }
        }
    }

    class b extends X {
        b() {
        }

        @Override // B.W
        public void a(View view) {
            w wVar = w.this;
            wVar.f1559x = null;
            wVar.f1540e.requestLayout();
        }
    }

    class c implements Y {
        c() {
        }

        @Override // B.Y
        public void a(View view) {
            ((View) w.this.f1540e.getParent()).invalidate();
        }
    }

    public class d extends androidx.appcompat.view.b implements e.a {

        /* renamed from: c, reason: collision with root package name */
        private final Context f1565c;

        /* renamed from: d, reason: collision with root package name */
        private final androidx.appcompat.view.menu.e f1566d;

        /* renamed from: e, reason: collision with root package name */
        private b.a f1567e;

        /* renamed from: f, reason: collision with root package name */
        private WeakReference f1568f;

        public d(Context context, b.a aVar) {
            this.f1565c = context;
            this.f1567e = aVar;
            androidx.appcompat.view.menu.e eVarT = new androidx.appcompat.view.menu.e(context).T(1);
            this.f1566d = eVarT;
            eVarT.S(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            b.a aVar = this.f1567e;
            if (aVar != null) {
                return aVar.b(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (this.f1567e == null) {
                return;
            }
            k();
            w.this.f1542g.l();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            w wVar = w.this;
            if (wVar.f1547l != this) {
                return;
            }
            if (w.w(wVar.f1555t, wVar.f1556u, false)) {
                this.f1567e.d(this);
            } else {
                w wVar2 = w.this;
                wVar2.f1548m = this;
                wVar2.f1549n = this.f1567e;
            }
            this.f1567e = null;
            w.this.v(false);
            w.this.f1542g.g();
            w wVar3 = w.this;
            wVar3.f1539d.setHideOnContentScrollEnabled(wVar3.f1561z);
            w.this.f1547l = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference weakReference = this.f1568f;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f1566d;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f1565c);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return w.this.f1542g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return w.this.f1542g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (w.this.f1547l != this) {
                return;
            }
            this.f1566d.e0();
            try {
                this.f1567e.a(this, this.f1566d);
            } finally {
                this.f1566d.d0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return w.this.f1542g.j();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            w.this.f1542g.setCustomView(view);
            this.f1568f = new WeakReference(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i2) {
            o(w.this.f1536a.getResources().getString(i2));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            w.this.f1542g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i2) {
            r(w.this.f1536a.getResources().getString(i2));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            w.this.f1542g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z2) {
            super.s(z2);
            w.this.f1542g.setTitleOptional(z2);
        }

        public boolean t() {
            this.f1566d.e0();
            try {
                return this.f1567e.c(this, this.f1566d);
            } finally {
                this.f1566d.d0();
            }
        }
    }

    public w(Activity activity, boolean z2) {
        this.f1538c = activity;
        View decorView = activity.getWindow().getDecorView();
        D(decorView);
        if (z2) {
            return;
        }
        this.f1543h = decorView.findViewById(R.id.content);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private H A(View view) {
        if (view instanceof H) {
            return (H) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    private void C() {
        if (this.f1557v) {
            this.f1557v = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f1539d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            M(false);
        }
    }

    private void D(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(d.f.f4561p);
        this.f1539d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f1541f = A(view.findViewById(d.f.f4546a));
        this.f1542g = (ActionBarContextView) view.findViewById(d.f.f4551f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(d.f.f4548c);
        this.f1540e = actionBarContainer;
        H h2 = this.f1541f;
        if (h2 == null || this.f1542g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f1536a = h2.n();
        boolean z2 = (this.f1541f.i() & 4) != 0;
        if (z2) {
            this.f1546k = true;
        }
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(this.f1536a);
        J(aVarB.a() || z2);
        H(aVarB.e());
        TypedArray typedArrayObtainStyledAttributes = this.f1536a.obtainStyledAttributes(null, d.j.f4655a, AbstractC0189a.f4458c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(d.j.f4683k, false)) {
            I(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.j.f4679i, 0);
        if (dimensionPixelSize != 0) {
            G(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void H(boolean z2) {
        this.f1552q = z2;
        if (z2) {
            this.f1540e.setTabContainer(null);
            this.f1541f.l(null);
        } else {
            this.f1541f.l(null);
            this.f1540e.setTabContainer(null);
        }
        boolean z3 = false;
        boolean z4 = B() == 2;
        this.f1541f.t(!this.f1552q && z4);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1539d;
        if (!this.f1552q && z4) {
            z3 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z3);
    }

    private boolean K() {
        return this.f1540e.isLaidOut();
    }

    private void L() {
        if (this.f1557v) {
            return;
        }
        this.f1557v = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1539d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        M(false);
    }

    private void M(boolean z2) {
        if (w(this.f1555t, this.f1556u, this.f1557v)) {
            if (this.f1558w) {
                return;
            }
            this.f1558w = true;
            z(z2);
            return;
        }
        if (this.f1558w) {
            this.f1558w = false;
            y(z2);
        }
    }

    static boolean w(boolean z2, boolean z3, boolean z4) {
        if (z4) {
            return true;
        }
        return (z2 || z3) ? false : true;
    }

    public int B() {
        return this.f1541f.o();
    }

    public void E(boolean z2) {
        F(z2 ? 4 : 0, 4);
    }

    public void F(int i2, int i3) {
        int i4 = this.f1541f.i();
        if ((i3 & 4) != 0) {
            this.f1546k = true;
        }
        this.f1541f.u((i2 & i3) | ((~i3) & i4));
    }

    public void G(float f2) {
        L.L(this.f1540e, f2);
    }

    public void I(boolean z2) {
        if (z2 && !this.f1539d.x()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f1561z = z2;
        this.f1539d.setHideOnContentScrollEnabled(z2);
    }

    public void J(boolean z2) {
        this.f1541f.m(z2);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a(boolean z2) {
        this.f1554s = z2;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
        if (this.f1556u) {
            this.f1556u = false;
            M(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c() {
        androidx.appcompat.view.h hVar = this.f1559x;
        if (hVar != null) {
            hVar.a();
            this.f1559x = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d(int i2) {
        this.f1553r = i2;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        if (this.f1556u) {
            return;
        }
        this.f1556u = true;
        M(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void f() {
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        H h2 = this.f1541f;
        if (h2 == null || !h2.r()) {
            return false;
        }
        this.f1541f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z2) {
        if (z2 == this.f1550o) {
            return;
        }
        this.f1550o = z2;
        if (this.f1551p.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f1551p.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f1541f.i();
    }

    @Override // androidx.appcompat.app.a
    public Context k() {
        if (this.f1537b == null) {
            TypedValue typedValue = new TypedValue();
            this.f1536a.getTheme().resolveAttribute(AbstractC0189a.f4460e, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                this.f1537b = new ContextThemeWrapper(this.f1536a, i2);
            } else {
                this.f1537b = this.f1536a;
            }
        }
        return this.f1537b;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        H(androidx.appcompat.view.a.b(this.f1536a).e());
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i2, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f1547l;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i2, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z2) {
        if (this.f1546k) {
            return;
        }
        E(z2);
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z2) {
        androidx.appcompat.view.h hVar;
        this.f1560y = z2;
        if (z2 || (hVar = this.f1559x) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.a
    public void t(CharSequence charSequence) {
        this.f1541f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.view.b u(b.a aVar) {
        d dVar = this.f1547l;
        if (dVar != null) {
            dVar.c();
        }
        this.f1539d.setHideOnContentScrollEnabled(false);
        this.f1542g.k();
        d dVar2 = new d(this.f1542g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f1547l = dVar2;
        dVar2.k();
        this.f1542g.h(dVar2);
        v(true);
        return dVar2;
    }

    public void v(boolean z2) {
        V vF;
        V vF2;
        if (z2) {
            L();
        } else {
            C();
        }
        if (!K()) {
            if (z2) {
                this.f1541f.j(4);
                this.f1542g.setVisibility(0);
                return;
            } else {
                this.f1541f.j(0);
                this.f1542g.setVisibility(8);
                return;
            }
        }
        if (z2) {
            vF = this.f1541f.p(4, 100L);
            vF2 = this.f1542g.f(0, 200L);
        } else {
            V vP = this.f1541f.p(0, 200L);
            vF = this.f1542g.f(8, 100L);
            vF2 = vP;
        }
        androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
        hVar.d(vF, vF2);
        hVar.h();
    }

    void x() {
        b.a aVar = this.f1549n;
        if (aVar != null) {
            aVar.d(this.f1548m);
            this.f1548m = null;
            this.f1549n = null;
        }
    }

    public void y(boolean z2) {
        View view;
        androidx.appcompat.view.h hVar = this.f1559x;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f1553r != 0 || (!this.f1560y && !z2)) {
            this.f1533A.a(null);
            return;
        }
        this.f1540e.setAlpha(1.0f);
        this.f1540e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f2 = -this.f1540e.getHeight();
        if (z2) {
            this.f1540e.getLocationInWindow(new int[]{0, 0});
            f2 -= r5[1];
        }
        V vM = L.c(this.f1540e).m(f2);
        vM.k(this.f1535C);
        hVar2.c(vM);
        if (this.f1554s && (view = this.f1543h) != null) {
            hVar2.c(L.c(view).m(f2));
        }
        hVar2.f(f1531D);
        hVar2.e(250L);
        hVar2.g(this.f1533A);
        this.f1559x = hVar2;
        hVar2.h();
    }

    public void z(boolean z2) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.f1559x;
        if (hVar != null) {
            hVar.a();
        }
        this.f1540e.setVisibility(0);
        if (this.f1553r == 0 && (this.f1560y || z2)) {
            this.f1540e.setTranslationY(0.0f);
            float f2 = -this.f1540e.getHeight();
            if (z2) {
                this.f1540e.getLocationInWindow(new int[]{0, 0});
                f2 -= r5[1];
            }
            this.f1540e.setTranslationY(f2);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            V vM = L.c(this.f1540e).m(0.0f);
            vM.k(this.f1535C);
            hVar2.c(vM);
            if (this.f1554s && (view2 = this.f1543h) != null) {
                view2.setTranslationY(f2);
                hVar2.c(L.c(this.f1543h).m(0.0f));
            }
            hVar2.f(f1532E);
            hVar2.e(250L);
            hVar2.g(this.f1534B);
            this.f1559x = hVar2;
            hVar2.h();
        } else {
            this.f1540e.setAlpha(1.0f);
            this.f1540e.setTranslationY(0.0f);
            if (this.f1554s && (view = this.f1543h) != null) {
                view.setTranslationY(0.0f);
            }
            this.f1534B.a(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1539d;
        if (actionBarOverlayLayout != null) {
            L.E(actionBarOverlayLayout);
        }
    }

    public w(Dialog dialog) {
        D(dialog.getWindow().getDecorView());
    }
}
