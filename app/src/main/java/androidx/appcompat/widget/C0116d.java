package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import d.AbstractC0189a;
import e.AbstractC0200a;

/* renamed from: androidx.appcompat.widget.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0116d extends AutoCompleteTextView {

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f2254d = {R.attr.popupBackground};

    /* renamed from: a, reason: collision with root package name */
    private final C0117e f2255a;

    /* renamed from: b, reason: collision with root package name */
    private final C f2256b;

    /* renamed from: c, reason: collision with root package name */
    private final C0125m f2257c;

    public C0116d(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0189a.f4468m);
    }

    void a(C0125m c0125m) {
        KeyListener keyListener = getKeyListener();
        if (c0125m.b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerA = c0125m.a(keyListener);
            if (keyListenerA == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerA);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0117e c0117e = this.f2255a;
        if (c0117e != null) {
            c0117e.b();
        }
        C c2 = this.f2256b;
        if (c2 != null) {
            c2.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.h.m(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0117e c0117e = this.f2255a;
        if (c0117e != null) {
            return c0117e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0117e c0117e = this.f2255a;
        if (c0117e != null) {
            return c0117e.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2256b.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2256b.k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.f2257c.d(AbstractC0127o.a(super.onCreateInputConnection(editorInfo), editorInfo, this), editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0117e c0117e = this.f2255a;
        if (c0117e != null) {
            c0117e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0117e c0117e = this.f2255a;
        if (c0117e != null) {
            c0117e.g(i2);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C c2 = this.f2256b;
        if (c2 != null) {
            c2.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C c2 = this.f2256b;
        if (c2 != null) {
            c2.p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.h.n(this, callback));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i2) {
        setDropDownBackgroundDrawable(AbstractC0200a.b(getContext(), i2));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        this.f2257c.e(z2);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f2257c.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0117e c0117e = this.f2255a;
        if (c0117e != null) {
            c0117e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0117e c0117e = this.f2255a;
        if (c0117e != null) {
            c0117e.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f2256b.w(colorStateList);
        this.f2256b.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f2256b.x(mode);
        this.f2256b.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        C c2 = this.f2256b;
        if (c2 != null) {
            c2.q(context, i2);
        }
    }

    public C0116d(Context context, AttributeSet attributeSet, int i2) {
        super(W.b(context), attributeSet, i2);
        V.a(this, getContext());
        Z zU = Z.u(getContext(), attributeSet, f2254d, i2, 0);
        if (zU.r(0)) {
            setDropDownBackgroundDrawable(zU.f(0));
        }
        zU.w();
        C0117e c0117e = new C0117e(this);
        this.f2255a = c0117e;
        c0117e.e(attributeSet, i2);
        C c2 = new C(this);
        this.f2256b = c2;
        c2.m(attributeSet, i2);
        c2.b();
        C0125m c0125m = new C0125m(this);
        this.f2257c = c0125m;
        c0125m.c(attributeSet, i2);
        a(c0125m);
    }
}
