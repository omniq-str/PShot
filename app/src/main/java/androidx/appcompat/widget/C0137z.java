package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import u.AbstractC0649a;

/* renamed from: androidx.appcompat.widget.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0137z extends C0132u {

    /* renamed from: d, reason: collision with root package name */
    private final SeekBar f2358d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f2359e;

    /* renamed from: f, reason: collision with root package name */
    private ColorStateList f2360f;

    /* renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f2361g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f2362h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f2363i;

    C0137z(SeekBar seekBar) {
        super(seekBar);
        this.f2360f = null;
        this.f2361g = null;
        this.f2362h = false;
        this.f2363i = false;
        this.f2358d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f2359e;
        if (drawable != null) {
            if (this.f2362h || this.f2363i) {
                Drawable drawableI = AbstractC0649a.i(drawable.mutate());
                this.f2359e = drawableI;
                if (this.f2362h) {
                    AbstractC0649a.g(drawableI, this.f2360f);
                }
                if (this.f2363i) {
                    AbstractC0649a.h(this.f2359e, this.f2361g);
                }
                if (this.f2359e.isStateful()) {
                    this.f2359e.setState(this.f2358d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.C0132u
    void c(AttributeSet attributeSet, int i2) {
        super.c(attributeSet, i2);
        Context context = this.f2358d.getContext();
        int[] iArr = d.j.f4641T;
        Z zU = Z.u(context, attributeSet, iArr, i2, 0);
        SeekBar seekBar = this.f2358d;
        B.L.F(seekBar, seekBar.getContext(), iArr, attributeSet, zU.q(), i2, 0);
        Drawable drawableG = zU.g(d.j.f4643U);
        if (drawableG != null) {
            this.f2358d.setThumb(drawableG);
        }
        j(zU.f(d.j.f4645V));
        int i3 = d.j.f4649X;
        if (zU.r(i3)) {
            this.f2361g = I.c(zU.j(i3, -1), this.f2361g);
            this.f2363i = true;
        }
        int i4 = d.j.f4647W;
        if (zU.r(i4)) {
            this.f2360f = zU.c(i4);
            this.f2362h = true;
        }
        zU.w();
        f();
    }

    void g(Canvas canvas) {
        if (this.f2359e != null) {
            int max = this.f2358d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f2359e.getIntrinsicWidth();
                int intrinsicHeight = this.f2359e.getIntrinsicHeight();
                int i2 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i3 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f2359e.setBounds(-i2, -i3, i2, i3);
                float width = ((this.f2358d.getWidth() - this.f2358d.getPaddingLeft()) - this.f2358d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f2358d.getPaddingLeft(), this.f2358d.getHeight() / 2);
                for (int i4 = 0; i4 <= max; i4++) {
                    this.f2359e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f2359e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f2358d.getDrawableState())) {
            this.f2358d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f2359e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f2359e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2359e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f2358d);
            AbstractC0649a.e(drawable, this.f2358d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f2358d.getDrawableState());
            }
            f();
        }
        this.f2358d.invalidate();
    }
}
