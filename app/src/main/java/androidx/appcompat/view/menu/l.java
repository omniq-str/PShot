package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.P;
import d.AbstractC0192d;

/* loaded from: classes.dex */
final class l extends h implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, j, View.OnKeyListener {

    /* renamed from: v, reason: collision with root package name */
    private static final int f1816v = d.g.f4584m;

    /* renamed from: b, reason: collision with root package name */
    private final Context f1817b;

    /* renamed from: c, reason: collision with root package name */
    private final e f1818c;

    /* renamed from: d, reason: collision with root package name */
    private final d f1819d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f1820e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1821f;

    /* renamed from: g, reason: collision with root package name */
    private final int f1822g;

    /* renamed from: h, reason: collision with root package name */
    private final int f1823h;

    /* renamed from: i, reason: collision with root package name */
    final P f1824i;

    /* renamed from: l, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1827l;

    /* renamed from: m, reason: collision with root package name */
    private View f1828m;

    /* renamed from: n, reason: collision with root package name */
    View f1829n;

    /* renamed from: o, reason: collision with root package name */
    private j.a f1830o;

    /* renamed from: p, reason: collision with root package name */
    ViewTreeObserver f1831p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f1832q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f1833r;

    /* renamed from: s, reason: collision with root package name */
    private int f1834s;

    /* renamed from: u, reason: collision with root package name */
    private boolean f1836u;

    /* renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1825j = new a();

    /* renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1826k = new b();

    /* renamed from: t, reason: collision with root package name */
    private int f1835t = 0;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!l.this.b() || l.this.f1824i.x()) {
                return;
            }
            View view = l.this.f1829n;
            if (view == null || !view.isShown()) {
                l.this.dismiss();
            } else {
                l.this.f1824i.f();
            }
        }
    }

    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = l.this.f1831p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    l.this.f1831p = view.getViewTreeObserver();
                }
                l lVar = l.this;
                lVar.f1831p.removeGlobalOnLayoutListener(lVar.f1825j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public l(Context context, e eVar, View view, int i2, int i3, boolean z2) {
        this.f1817b = context;
        this.f1818c = eVar;
        this.f1820e = z2;
        this.f1819d = new d(eVar, LayoutInflater.from(context), z2, f1816v);
        this.f1822g = i2;
        this.f1823h = i3;
        Resources resources = context.getResources();
        this.f1821f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(AbstractC0192d.f4492b));
        this.f1828m = view;
        this.f1824i = new P(context, null, i2, i3);
        eVar.c(this, context);
    }

    private boolean z() {
        View view;
        if (b()) {
            return true;
        }
        if (this.f1832q || (view = this.f1828m) == null) {
            return false;
        }
        this.f1829n = view;
        this.f1824i.G(this);
        this.f1824i.H(this);
        this.f1824i.F(true);
        View view2 = this.f1829n;
        boolean z2 = this.f1831p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f1831p = viewTreeObserver;
        if (z2) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f1825j);
        }
        view2.addOnAttachStateChangeListener(this.f1826k);
        this.f1824i.z(view2);
        this.f1824i.C(this.f1835t);
        if (!this.f1833r) {
            this.f1834s = h.o(this.f1819d, null, this.f1817b, this.f1821f);
            this.f1833r = true;
        }
        this.f1824i.B(this.f1834s);
        this.f1824i.E(2);
        this.f1824i.D(n());
        this.f1824i.f();
        ListView listViewK = this.f1824i.k();
        listViewK.setOnKeyListener(this);
        if (this.f1836u && this.f1818c.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f1817b).inflate(d.g.f4583l, (ViewGroup) listViewK, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f1818c.x());
            }
            frameLayout.setEnabled(false);
            listViewK.addHeaderView(frameLayout, null, false);
        }
        this.f1824i.o(this.f1819d);
        this.f1824i.f();
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z2) {
        if (eVar != this.f1818c) {
            return;
        }
        dismiss();
        j.a aVar = this.f1830o;
        if (aVar != null) {
            aVar.a(eVar, z2);
        }
    }

    @Override // h.InterfaceC0231e
    public boolean b() {
        return !this.f1832q && this.f1824i.b();
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        return false;
    }

    @Override // h.InterfaceC0231e
    public void dismiss() {
        if (b()) {
            this.f1824i.dismiss();
        }
    }

    @Override // h.InterfaceC0231e
    public void f() {
        if (!z()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void h(j.a aVar) {
        this.f1830o = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        if (mVar.hasVisibleItems()) {
            i iVar = new i(this.f1817b, mVar, this.f1829n, this.f1820e, this.f1822g, this.f1823h);
            iVar.j(this.f1830o);
            iVar.g(h.x(mVar));
            iVar.i(this.f1827l);
            this.f1827l = null;
            this.f1818c.e(false);
            int iD = this.f1824i.d();
            int iG = this.f1824i.g();
            if ((Gravity.getAbsoluteGravity(this.f1835t, this.f1828m.getLayoutDirection()) & 7) == 5) {
                iD += this.f1828m.getWidth();
            }
            if (iVar.n(iD, iG)) {
                j.a aVar = this.f1830o;
                if (aVar == null) {
                    return true;
                }
                aVar.b(mVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(boolean z2) {
        this.f1833r = false;
        d dVar = this.f1819d;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    @Override // h.InterfaceC0231e
    public ListView k() {
        return this.f1824i.k();
    }

    @Override // androidx.appcompat.view.menu.h
    public void l(e eVar) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f1832q = true;
        this.f1818c.close();
        ViewTreeObserver viewTreeObserver = this.f1831p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f1831p = this.f1829n.getViewTreeObserver();
            }
            this.f1831p.removeGlobalOnLayoutListener(this.f1825j);
            this.f1831p = null;
        }
        this.f1829n.removeOnAttachStateChangeListener(this.f1826k);
        PopupWindow.OnDismissListener onDismissListener = this.f1827l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i2 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void p(View view) {
        this.f1828m = view;
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(boolean z2) {
        this.f1819d.d(z2);
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(int i2) {
        this.f1835t = i2;
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(int i2) {
        this.f1824i.c(i2);
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.f1827l = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(boolean z2) {
        this.f1836u = z2;
    }

    @Override // androidx.appcompat.view.menu.h
    public void w(int i2) {
        this.f1824i.n(i2);
    }
}
