package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.j;
import d.AbstractC0189a;
import e.AbstractC0200a;
import h.C0227a;

/* loaded from: classes.dex */
public class d0 implements H {

    /* renamed from: a, reason: collision with root package name */
    Toolbar f2258a;

    /* renamed from: b, reason: collision with root package name */
    private int f2259b;

    /* renamed from: c, reason: collision with root package name */
    private View f2260c;

    /* renamed from: d, reason: collision with root package name */
    private View f2261d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f2262e;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f2263f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable f2264g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f2265h;

    /* renamed from: i, reason: collision with root package name */
    CharSequence f2266i;

    /* renamed from: j, reason: collision with root package name */
    private CharSequence f2267j;

    /* renamed from: k, reason: collision with root package name */
    private CharSequence f2268k;

    /* renamed from: l, reason: collision with root package name */
    Window.Callback f2269l;

    /* renamed from: m, reason: collision with root package name */
    boolean f2270m;

    /* renamed from: n, reason: collision with root package name */
    private C0115c f2271n;

    /* renamed from: o, reason: collision with root package name */
    private int f2272o;

    /* renamed from: p, reason: collision with root package name */
    private int f2273p;

    /* renamed from: q, reason: collision with root package name */
    private Drawable f2274q;

    class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final C0227a f2275a;

        a() {
            this.f2275a = new C0227a(d0.this.f2258a.getContext(), 0, R.id.home, 0, 0, d0.this.f2266i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d0 d0Var = d0.this;
            Window.Callback callback = d0Var.f2269l;
            if (callback == null || !d0Var.f2270m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f2275a);
        }
    }

    class b extends B.X {

        /* renamed from: a, reason: collision with root package name */
        private boolean f2277a = false;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2278b;

        b(int i2) {
            this.f2278b = i2;
        }

        @Override // B.W
        public void a(View view) {
            if (this.f2277a) {
                return;
            }
            d0.this.f2258a.setVisibility(this.f2278b);
        }

        @Override // B.X, B.W
        public void b(View view) {
            d0.this.f2258a.setVisibility(0);
        }

        @Override // B.X, B.W
        public void c(View view) {
            this.f2277a = true;
        }
    }

    public d0(Toolbar toolbar, boolean z2) {
        this(toolbar, z2, d.h.f4589a, d.e.f4528n);
    }

    private void E(CharSequence charSequence) {
        this.f2266i = charSequence;
        if ((this.f2259b & 8) != 0) {
            this.f2258a.setTitle(charSequence);
            if (this.f2265h) {
                B.L.I(this.f2258a.getRootView(), charSequence);
            }
        }
    }

    private void F() {
        if ((this.f2259b & 4) != 0) {
            if (TextUtils.isEmpty(this.f2268k)) {
                this.f2258a.setNavigationContentDescription(this.f2273p);
            } else {
                this.f2258a.setNavigationContentDescription(this.f2268k);
            }
        }
    }

    private void G() {
        if ((this.f2259b & 4) == 0) {
            this.f2258a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f2258a;
        Drawable drawable = this.f2264g;
        if (drawable == null) {
            drawable = this.f2274q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void H() {
        Drawable drawable;
        int i2 = this.f2259b;
        if ((i2 & 2) == 0) {
            drawable = null;
        } else if ((i2 & 1) == 0 || (drawable = this.f2263f) == null) {
            drawable = this.f2262e;
        }
        this.f2258a.setLogo(drawable);
    }

    private int v() {
        if (this.f2258a.getNavigationIcon() == null) {
            return 11;
        }
        this.f2274q = this.f2258a.getNavigationIcon();
        return 15;
    }

    public void A(CharSequence charSequence) {
        this.f2268k = charSequence;
        F();
    }

    public void B(Drawable drawable) {
        this.f2264g = drawable;
        G();
    }

    public void C(CharSequence charSequence) {
        this.f2267j = charSequence;
        if ((this.f2259b & 8) != 0) {
            this.f2258a.setSubtitle(charSequence);
        }
    }

    public void D(CharSequence charSequence) {
        this.f2265h = true;
        E(charSequence);
    }

    @Override // androidx.appcompat.widget.H
    public void a(Menu menu, j.a aVar) {
        if (this.f2271n == null) {
            C0115c c0115c = new C0115c(this.f2258a.getContext());
            this.f2271n = c0115c;
            c0115c.p(d.f.f4552g);
        }
        this.f2271n.h(aVar);
        this.f2258a.K((androidx.appcompat.view.menu.e) menu, this.f2271n);
    }

    @Override // androidx.appcompat.widget.H
    public boolean b() {
        return this.f2258a.A();
    }

    @Override // androidx.appcompat.widget.H
    public boolean c() {
        return this.f2258a.B();
    }

    @Override // androidx.appcompat.widget.H
    public void collapseActionView() {
        this.f2258a.e();
    }

    @Override // androidx.appcompat.widget.H
    public boolean d() {
        return this.f2258a.w();
    }

    @Override // androidx.appcompat.widget.H
    public boolean e() {
        return this.f2258a.P();
    }

    @Override // androidx.appcompat.widget.H
    public void f() {
        this.f2270m = true;
    }

    @Override // androidx.appcompat.widget.H
    public boolean g() {
        return this.f2258a.d();
    }

    @Override // androidx.appcompat.widget.H
    public CharSequence getTitle() {
        return this.f2258a.getTitle();
    }

    @Override // androidx.appcompat.widget.H
    public void h() {
        this.f2258a.f();
    }

    @Override // androidx.appcompat.widget.H
    public int i() {
        return this.f2259b;
    }

    @Override // androidx.appcompat.widget.H
    public void j(int i2) {
        this.f2258a.setVisibility(i2);
    }

    @Override // androidx.appcompat.widget.H
    public void k(int i2) {
        y(i2 != 0 ? AbstractC0200a.b(n(), i2) : null);
    }

    @Override // androidx.appcompat.widget.H
    public void l(U u2) {
        View view = this.f2260c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f2258a;
            if (parent == toolbar) {
                toolbar.removeView(this.f2260c);
            }
        }
        this.f2260c = u2;
    }

    @Override // androidx.appcompat.widget.H
    public void m(boolean z2) {
    }

    @Override // androidx.appcompat.widget.H
    public Context n() {
        return this.f2258a.getContext();
    }

    @Override // androidx.appcompat.widget.H
    public int o() {
        return this.f2272o;
    }

    @Override // androidx.appcompat.widget.H
    public B.V p(int i2, long j2) {
        return B.L.c(this.f2258a).b(i2 == 0 ? 1.0f : 0.0f).f(j2).h(new b(i2));
    }

    @Override // androidx.appcompat.widget.H
    public void q() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.H
    public boolean r() {
        return this.f2258a.v();
    }

    @Override // androidx.appcompat.widget.H
    public void s() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.H
    public void setIcon(int i2) {
        setIcon(i2 != 0 ? AbstractC0200a.b(n(), i2) : null);
    }

    @Override // androidx.appcompat.widget.H
    public void setWindowCallback(Window.Callback callback) {
        this.f2269l = callback;
    }

    @Override // androidx.appcompat.widget.H
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f2265h) {
            return;
        }
        E(charSequence);
    }

    @Override // androidx.appcompat.widget.H
    public void t(boolean z2) {
        this.f2258a.setCollapsible(z2);
    }

    @Override // androidx.appcompat.widget.H
    public void u(int i2) {
        View view;
        int i3 = this.f2259b ^ i2;
        this.f2259b = i2;
        if (i3 != 0) {
            if ((i3 & 4) != 0) {
                if ((i2 & 4) != 0) {
                    F();
                }
                G();
            }
            if ((i3 & 3) != 0) {
                H();
            }
            if ((i3 & 8) != 0) {
                if ((i2 & 8) != 0) {
                    this.f2258a.setTitle(this.f2266i);
                    this.f2258a.setSubtitle(this.f2267j);
                } else {
                    this.f2258a.setTitle((CharSequence) null);
                    this.f2258a.setSubtitle((CharSequence) null);
                }
            }
            if ((i3 & 16) == 0 || (view = this.f2261d) == null) {
                return;
            }
            if ((i2 & 16) != 0) {
                this.f2258a.addView(view);
            } else {
                this.f2258a.removeView(view);
            }
        }
    }

    public void w(View view) {
        View view2 = this.f2261d;
        if (view2 != null && (this.f2259b & 16) != 0) {
            this.f2258a.removeView(view2);
        }
        this.f2261d = view;
        if (view == null || (this.f2259b & 16) == 0) {
            return;
        }
        this.f2258a.addView(view);
    }

    public void x(int i2) {
        if (i2 == this.f2273p) {
            return;
        }
        this.f2273p = i2;
        if (TextUtils.isEmpty(this.f2258a.getNavigationContentDescription())) {
            z(this.f2273p);
        }
    }

    public void y(Drawable drawable) {
        this.f2263f = drawable;
        H();
    }

    public void z(int i2) {
        A(i2 == 0 ? null : n().getString(i2));
    }

    public d0(Toolbar toolbar, boolean z2, int i2, int i3) {
        Drawable drawable;
        this.f2272o = 0;
        this.f2273p = 0;
        this.f2258a = toolbar;
        this.f2266i = toolbar.getTitle();
        this.f2267j = toolbar.getSubtitle();
        this.f2265h = this.f2266i != null;
        this.f2264g = toolbar.getNavigationIcon();
        Z zU = Z.u(toolbar.getContext(), null, d.j.f4655a, AbstractC0189a.f4458c, 0);
        this.f2274q = zU.f(d.j.f4685l);
        if (z2) {
            CharSequence charSequenceO = zU.o(d.j.f4697r);
            if (!TextUtils.isEmpty(charSequenceO)) {
                D(charSequenceO);
            }
            CharSequence charSequenceO2 = zU.o(d.j.f4693p);
            if (!TextUtils.isEmpty(charSequenceO2)) {
                C(charSequenceO2);
            }
            Drawable drawableF = zU.f(d.j.f4689n);
            if (drawableF != null) {
                y(drawableF);
            }
            Drawable drawableF2 = zU.f(d.j.f4687m);
            if (drawableF2 != null) {
                setIcon(drawableF2);
            }
            if (this.f2264g == null && (drawable = this.f2274q) != null) {
                B(drawable);
            }
            u(zU.j(d.j.f4676h, 0));
            int iM = zU.m(d.j.f4673g, 0);
            if (iM != 0) {
                w(LayoutInflater.from(this.f2258a.getContext()).inflate(iM, (ViewGroup) this.f2258a, false));
                u(this.f2259b | 16);
            }
            int iL = zU.l(d.j.f4681j, 0);
            if (iL > 0) {
                ViewGroup.LayoutParams layoutParams = this.f2258a.getLayoutParams();
                layoutParams.height = iL;
                this.f2258a.setLayoutParams(layoutParams);
            }
            int iD = zU.d(d.j.f4670f, -1);
            int iD2 = zU.d(d.j.f4667e, -1);
            if (iD >= 0 || iD2 >= 0) {
                this.f2258a.J(Math.max(iD, 0), Math.max(iD2, 0));
            }
            int iM2 = zU.m(d.j.f4699s, 0);
            if (iM2 != 0) {
                Toolbar toolbar2 = this.f2258a;
                toolbar2.M(toolbar2.getContext(), iM2);
            }
            int iM3 = zU.m(d.j.f4695q, 0);
            if (iM3 != 0) {
                Toolbar toolbar3 = this.f2258a;
                toolbar3.L(toolbar3.getContext(), iM3);
            }
            int iM4 = zU.m(d.j.f4691o, 0);
            if (iM4 != 0) {
                this.f2258a.setPopupTheme(iM4);
            }
        } else {
            this.f2259b = v();
        }
        zU.w();
        x(i2);
        this.f2268k = this.f2258a.getNavigationContentDescription();
        this.f2258a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.H
    public void setIcon(Drawable drawable) {
        this.f2262e = drawable;
        H();
    }
}
