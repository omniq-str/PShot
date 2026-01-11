package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import e.AbstractC0200a;

/* renamed from: androidx.appcompat.widget.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0129q {

    /* renamed from: a, reason: collision with root package name */
    private final ImageView f2335a;

    /* renamed from: b, reason: collision with root package name */
    private X f2336b;

    /* renamed from: c, reason: collision with root package name */
    private X f2337c;

    /* renamed from: d, reason: collision with root package name */
    private X f2338d;

    /* renamed from: e, reason: collision with root package name */
    private int f2339e = 0;

    public C0129q(ImageView imageView) {
        this.f2335a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f2338d == null) {
            this.f2338d = new X();
        }
        X x2 = this.f2338d;
        x2.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.f2335a);
        if (colorStateListA != null) {
            x2.f2205d = true;
            x2.f2202a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.f2335a);
        if (modeB != null) {
            x2.f2204c = true;
            x2.f2203b = modeB;
        }
        if (!x2.f2205d && !x2.f2204c) {
            return false;
        }
        C0123k.i(drawable, x2, this.f2335a.getDrawableState());
        return true;
    }

    private boolean l() {
        return this.f2336b != null;
    }

    void b() {
        if (this.f2335a.getDrawable() != null) {
            this.f2335a.getDrawable().setLevel(this.f2339e);
        }
    }

    void c() {
        Drawable drawable = this.f2335a.getDrawable();
        if (drawable != null) {
            I.a(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            X x2 = this.f2337c;
            if (x2 != null) {
                C0123k.i(drawable, x2, this.f2335a.getDrawableState());
                return;
            }
            X x3 = this.f2336b;
            if (x3 != null) {
                C0123k.i(drawable, x3, this.f2335a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        X x2 = this.f2337c;
        if (x2 != null) {
            return x2.f2202a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        X x2 = this.f2337c;
        if (x2 != null) {
            return x2.f2203b;
        }
        return null;
    }

    boolean f() {
        return !(this.f2335a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i2) {
        int iM;
        Context context = this.f2335a.getContext();
        int[] iArr = d.j.f4633P;
        Z zU = Z.u(context, attributeSet, iArr, i2, 0);
        ImageView imageView = this.f2335a;
        B.L.F(imageView, imageView.getContext(), iArr, attributeSet, zU.q(), i2, 0);
        try {
            Drawable drawable = this.f2335a.getDrawable();
            if (drawable == null && (iM = zU.m(d.j.f4635Q, -1)) != -1 && (drawable = AbstractC0200a.b(this.f2335a.getContext(), iM)) != null) {
                this.f2335a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                I.a(drawable);
            }
            int i3 = d.j.f4637R;
            if (zU.r(i3)) {
                androidx.core.widget.e.c(this.f2335a, zU.c(i3));
            }
            int i4 = d.j.f4639S;
            if (zU.r(i4)) {
                androidx.core.widget.e.d(this.f2335a, I.c(zU.j(i4, -1), null));
            }
            zU.w();
        } catch (Throwable th) {
            zU.w();
            throw th;
        }
    }

    void h(Drawable drawable) {
        this.f2339e = drawable.getLevel();
    }

    public void i(int i2) {
        if (i2 != 0) {
            Drawable drawableB = AbstractC0200a.b(this.f2335a.getContext(), i2);
            if (drawableB != null) {
                I.a(drawableB);
            }
            this.f2335a.setImageDrawable(drawableB);
        } else {
            this.f2335a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (this.f2337c == null) {
            this.f2337c = new X();
        }
        X x2 = this.f2337c;
        x2.f2202a = colorStateList;
        x2.f2205d = true;
        c();
    }

    void k(PorterDuff.Mode mode) {
        if (this.f2337c == null) {
            this.f2337c = new X();
        }
        X x2 = this.f2337c;
        x2.f2203b = mode;
        x2.f2204c = true;
        c();
    }
}
