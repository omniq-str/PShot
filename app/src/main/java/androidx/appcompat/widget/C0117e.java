package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

/* renamed from: androidx.appcompat.widget.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0117e {

    /* renamed from: a, reason: collision with root package name */
    private final View f2280a;

    /* renamed from: d, reason: collision with root package name */
    private X f2283d;

    /* renamed from: e, reason: collision with root package name */
    private X f2284e;

    /* renamed from: f, reason: collision with root package name */
    private X f2285f;

    /* renamed from: c, reason: collision with root package name */
    private int f2282c = -1;

    /* renamed from: b, reason: collision with root package name */
    private final C0123k f2281b = C0123k.b();

    C0117e(View view) {
        this.f2280a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f2285f == null) {
            this.f2285f = new X();
        }
        X x2 = this.f2285f;
        x2.a();
        ColorStateList colorStateListK = B.L.k(this.f2280a);
        if (colorStateListK != null) {
            x2.f2205d = true;
            x2.f2202a = colorStateListK;
        }
        PorterDuff.Mode modeL = B.L.l(this.f2280a);
        if (modeL != null) {
            x2.f2204c = true;
            x2.f2203b = modeL;
        }
        if (!x2.f2205d && !x2.f2204c) {
            return false;
        }
        C0123k.i(drawable, x2, this.f2280a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f2283d != null;
    }

    void b() {
        Drawable background = this.f2280a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            X x2 = this.f2284e;
            if (x2 != null) {
                C0123k.i(background, x2, this.f2280a.getDrawableState());
                return;
            }
            X x3 = this.f2283d;
            if (x3 != null) {
                C0123k.i(background, x3, this.f2280a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        X x2 = this.f2284e;
        if (x2 != null) {
            return x2.f2202a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        X x2 = this.f2284e;
        if (x2 != null) {
            return x2.f2203b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i2) {
        Context context = this.f2280a.getContext();
        int[] iArr = d.j.e3;
        Z zU = Z.u(context, attributeSet, iArr, i2, 0);
        View view = this.f2280a;
        B.L.F(view, view.getContext(), iArr, attributeSet, zU.q(), i2, 0);
        try {
            int i3 = d.j.f3;
            if (zU.r(i3)) {
                this.f2282c = zU.m(i3, -1);
                ColorStateList colorStateListF = this.f2281b.f(this.f2280a.getContext(), this.f2282c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            int i4 = d.j.g3;
            if (zU.r(i4)) {
                B.L.J(this.f2280a, zU.c(i4));
            }
            int i5 = d.j.h3;
            if (zU.r(i5)) {
                B.L.K(this.f2280a, I.c(zU.j(i5, -1), null));
            }
            zU.w();
        } catch (Throwable th) {
            zU.w();
            throw th;
        }
    }

    void f(Drawable drawable) {
        this.f2282c = -1;
        h(null);
        b();
    }

    void g(int i2) {
        this.f2282c = i2;
        C0123k c0123k = this.f2281b;
        h(c0123k != null ? c0123k.f(this.f2280a.getContext(), i2) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f2283d == null) {
                this.f2283d = new X();
            }
            X x2 = this.f2283d;
            x2.f2202a = colorStateList;
            x2.f2205d = true;
        } else {
            this.f2283d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f2284e == null) {
            this.f2284e = new X();
        }
        X x2 = this.f2284e;
        x2.f2202a = colorStateList;
        x2.f2205d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f2284e == null) {
            this.f2284e = new X();
        }
        X x2 = this.f2284e;
        x2.f2203b = mode;
        x2.f2204c = true;
        b();
    }
}
