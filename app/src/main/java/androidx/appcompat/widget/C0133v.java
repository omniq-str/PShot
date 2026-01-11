package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import d.AbstractC0189a;
import e.AbstractC0200a;

/* renamed from: androidx.appcompat.widget.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0133v extends RadioButton {

    /* renamed from: a, reason: collision with root package name */
    private final C0122j f2352a;

    /* renamed from: b, reason: collision with root package name */
    private final C0117e f2353b;

    /* renamed from: c, reason: collision with root package name */
    private final C f2354c;

    /* renamed from: d, reason: collision with root package name */
    private C0126n f2355d;

    public C0133v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0189a.f4450C);
    }

    private C0126n getEmojiTextViewHelper() {
        if (this.f2355d == null) {
            this.f2355d = new C0126n(this);
        }
        return this.f2355d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0117e c0117e = this.f2353b;
        if (c0117e != null) {
            c0117e.b();
        }
        C c2 = this.f2354c;
        if (c2 != null) {
            c2.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0117e c0117e = this.f2353b;
        if (c0117e != null) {
            return c0117e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0117e c0117e = this.f2353b;
        if (c0117e != null) {
            return c0117e.d();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        C0122j c0122j = this.f2352a;
        if (c0122j != null) {
            return c0122j.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0122j c0122j = this.f2352a;
        if (c0122j != null) {
            return c0122j.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2354c.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2354c.k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().c(z2);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0117e c0117e = this.f2353b;
        if (c0117e != null) {
            c0117e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0117e c0117e = this.f2353b;
        if (c0117e != null) {
            c0117e.g(i2);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0122j c0122j = this.f2352a;
        if (c0122j != null) {
            c0122j.e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C c2 = this.f2354c;
        if (c2 != null) {
            c2.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C c2 = this.f2354c;
        if (c2 != null) {
            c2.p();
        }
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().d(z2);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0117e c0117e = this.f2353b;
        if (c0117e != null) {
            c0117e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0117e c0117e = this.f2353b;
        if (c0117e != null) {
            c0117e.j(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0122j c0122j = this.f2352a;
        if (c0122j != null) {
            c0122j.f(colorStateList);
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0122j c0122j = this.f2352a;
        if (c0122j != null) {
            c0122j.g(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f2354c.w(colorStateList);
        this.f2354c.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f2354c.x(mode);
        this.f2354c.b();
    }

    public C0133v(Context context, AttributeSet attributeSet, int i2) {
        super(W.b(context), attributeSet, i2);
        V.a(this, getContext());
        C0122j c0122j = new C0122j(this);
        this.f2352a = c0122j;
        c0122j.d(attributeSet, i2);
        C0117e c0117e = new C0117e(this);
        this.f2353b = c0117e;
        c0117e.e(attributeSet, i2);
        C c2 = new C(this);
        this.f2354c = c2;
        c2.m(attributeSet, i2);
        getEmojiTextViewHelper().b(attributeSet, i2);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i2) {
        setButtonDrawable(AbstractC0200a.b(getContext(), i2));
    }
}
