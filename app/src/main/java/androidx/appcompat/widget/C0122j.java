package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import e.AbstractC0200a;
import u.AbstractC0649a;

/* renamed from: androidx.appcompat.widget.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0122j {

    /* renamed from: a, reason: collision with root package name */
    private final CompoundButton f2306a;

    /* renamed from: b, reason: collision with root package name */
    private ColorStateList f2307b = null;

    /* renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f2308c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f2309d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f2310e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f2311f;

    C0122j(CompoundButton compoundButton) {
        this.f2306a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f2306a);
        if (drawableA != null) {
            if (this.f2309d || this.f2310e) {
                Drawable drawableMutate = AbstractC0649a.i(drawableA).mutate();
                if (this.f2309d) {
                    AbstractC0649a.g(drawableMutate, this.f2307b);
                }
                if (this.f2310e) {
                    AbstractC0649a.h(drawableMutate, this.f2308c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f2306a.getDrawableState());
                }
                this.f2306a.setButtonDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f2307b;
    }

    PorterDuff.Mode c() {
        return this.f2308c;
    }

    void d(AttributeSet attributeSet, int i2) {
        int iM;
        int iM2;
        Context context = this.f2306a.getContext();
        int[] iArr = d.j.f4644U0;
        Z zU = Z.u(context, attributeSet, iArr, i2, 0);
        CompoundButton compoundButton = this.f2306a;
        B.L.F(compoundButton, compoundButton.getContext(), iArr, attributeSet, zU.q(), i2, 0);
        try {
            int i3 = d.j.f4648W0;
            if (!zU.r(i3) || (iM2 = zU.m(i3, 0)) == 0) {
                int i4 = d.j.f4646V0;
                if (zU.r(i4) && (iM = zU.m(i4, 0)) != 0) {
                    CompoundButton compoundButton2 = this.f2306a;
                    compoundButton2.setButtonDrawable(AbstractC0200a.b(compoundButton2.getContext(), iM));
                }
            } else {
                try {
                    CompoundButton compoundButton3 = this.f2306a;
                    compoundButton3.setButtonDrawable(AbstractC0200a.b(compoundButton3.getContext(), iM2));
                } catch (Resources.NotFoundException unused) {
                }
            }
            int i5 = d.j.f4650X0;
            if (zU.r(i5)) {
                androidx.core.widget.c.b(this.f2306a, zU.c(i5));
            }
            int i6 = d.j.f4652Y0;
            if (zU.r(i6)) {
                androidx.core.widget.c.c(this.f2306a, I.c(zU.j(i6, -1), null));
            }
        } finally {
            zU.w();
        }
    }

    void e() {
        if (this.f2311f) {
            this.f2311f = false;
        } else {
            this.f2311f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f2307b = colorStateList;
        this.f2309d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f2308c = mode;
        this.f2310e = true;
        a();
    }
}
