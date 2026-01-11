package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import e.AbstractC0200a;
import u.AbstractC0649a;

/* renamed from: androidx.appcompat.widget.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0121i {

    /* renamed from: a, reason: collision with root package name */
    private final CheckedTextView f2300a;

    /* renamed from: b, reason: collision with root package name */
    private ColorStateList f2301b = null;

    /* renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f2302c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f2303d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f2304e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f2305f;

    C0121i(CheckedTextView checkedTextView) {
        this.f2300a = checkedTextView;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.b.a(this.f2300a);
        if (drawableA != null) {
            if (this.f2303d || this.f2304e) {
                Drawable drawableMutate = AbstractC0649a.i(drawableA).mutate();
                if (this.f2303d) {
                    AbstractC0649a.g(drawableMutate, this.f2301b);
                }
                if (this.f2304e) {
                    AbstractC0649a.h(drawableMutate, this.f2302c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f2300a.getDrawableState());
                }
                this.f2300a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f2301b;
    }

    PorterDuff.Mode c() {
        return this.f2302c;
    }

    void d(AttributeSet attributeSet, int i2) {
        int iM;
        int iM2;
        Context context = this.f2300a.getContext();
        int[] iArr = d.j.f4634P0;
        Z zU = Z.u(context, attributeSet, iArr, i2, 0);
        CheckedTextView checkedTextView = this.f2300a;
        B.L.F(checkedTextView, checkedTextView.getContext(), iArr, attributeSet, zU.q(), i2, 0);
        try {
            int i3 = d.j.f4638R0;
            if (!zU.r(i3) || (iM2 = zU.m(i3, 0)) == 0) {
                int i4 = d.j.f4636Q0;
                if (zU.r(i4) && (iM = zU.m(i4, 0)) != 0) {
                    CheckedTextView checkedTextView2 = this.f2300a;
                    checkedTextView2.setCheckMarkDrawable(AbstractC0200a.b(checkedTextView2.getContext(), iM));
                }
            } else {
                try {
                    CheckedTextView checkedTextView3 = this.f2300a;
                    checkedTextView3.setCheckMarkDrawable(AbstractC0200a.b(checkedTextView3.getContext(), iM2));
                } catch (Resources.NotFoundException unused) {
                }
            }
            int i5 = d.j.f4640S0;
            if (zU.r(i5)) {
                androidx.core.widget.b.b(this.f2300a, zU.c(i5));
            }
            int i6 = d.j.f4642T0;
            if (zU.r(i6)) {
                androidx.core.widget.b.c(this.f2300a, I.c(zU.j(i6, -1), null));
            }
        } finally {
            zU.w();
        }
    }

    void e() {
        if (this.f2305f) {
            this.f2305f = false;
        } else {
            this.f2305f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f2301b = colorStateList;
        this.f2303d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f2302c = mode;
        this.f2304e = true;
        a();
    }
}
