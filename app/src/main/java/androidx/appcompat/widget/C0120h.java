package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import d.AbstractC0189a;
import e.AbstractC0200a;

/* renamed from: androidx.appcompat.widget.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0120h extends CheckedTextView {

    /* renamed from: a, reason: collision with root package name */
    private final C0121i f2296a;

    /* renamed from: b, reason: collision with root package name */
    private final C0117e f2297b;

    /* renamed from: c, reason: collision with root package name */
    private final C f2298c;

    /* renamed from: d, reason: collision with root package name */
    private C0126n f2299d;

    public C0120h(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0189a.f4471p);
    }

    private C0126n getEmojiTextViewHelper() {
        if (this.f2299d == null) {
            this.f2299d = new C0126n(this);
        }
        return this.f2299d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C c2 = this.f2298c;
        if (c2 != null) {
            c2.b();
        }
        C0117e c0117e = this.f2297b;
        if (c0117e != null) {
            c0117e.b();
        }
        C0121i c0121i = this.f2296a;
        if (c0121i != null) {
            c0121i.a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.h.m(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0117e c0117e = this.f2297b;
        if (c0117e != null) {
            return c0117e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0117e c0117e = this.f2297b;
        if (c0117e != null) {
            return c0117e.d();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C0121i c0121i = this.f2296a;
        if (c0121i != null) {
            return c0121i.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C0121i c0121i = this.f2296a;
        if (c0121i != null) {
            return c0121i.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2298c.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2298c.k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return AbstractC0127o.a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().c(z2);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0117e c0117e = this.f2297b;
        if (c0117e != null) {
            c0117e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0117e c0117e = this.f2297b;
        if (c0117e != null) {
            c0117e.g(i2);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C0121i c0121i = this.f2296a;
        if (c0121i != null) {
            c0121i.e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C c2 = this.f2298c;
        if (c2 != null) {
            c2.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C c2 = this.f2298c;
        if (c2 != null) {
            c2.p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.h.n(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().d(z2);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0117e c0117e = this.f2297b;
        if (c0117e != null) {
            c0117e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0117e c0117e = this.f2297b;
        if (c0117e != null) {
            c0117e.j(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C0121i c0121i = this.f2296a;
        if (c0121i != null) {
            c0121i.f(colorStateList);
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C0121i c0121i = this.f2296a;
        if (c0121i != null) {
            c0121i.g(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f2298c.w(colorStateList);
        this.f2298c.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f2298c.x(mode);
        this.f2298c.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        C c2 = this.f2298c;
        if (c2 != null) {
            c2.q(context, i2);
        }
    }

    public C0120h(Context context, AttributeSet attributeSet, int i2) {
        super(W.b(context), attributeSet, i2);
        V.a(this, getContext());
        C c2 = new C(this);
        this.f2298c = c2;
        c2.m(attributeSet, i2);
        c2.b();
        C0117e c0117e = new C0117e(this);
        this.f2297b = c0117e;
        c0117e.e(attributeSet, i2);
        C0121i c0121i = new C0121i(this);
        this.f2296a = c0121i;
        c0121i.d(attributeSet, i2);
        getEmojiTextViewHelper().b(attributeSet, i2);
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i2) {
        setCheckMarkDrawable(AbstractC0200a.b(getContext(), i2));
    }
}
