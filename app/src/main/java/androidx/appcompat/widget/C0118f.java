package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import d.AbstractC0189a;

/* renamed from: androidx.appcompat.widget.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0118f extends Button {

    /* renamed from: a, reason: collision with root package name */
    private final C0117e f2286a;

    /* renamed from: b, reason: collision with root package name */
    private final C f2287b;

    /* renamed from: c, reason: collision with root package name */
    private C0126n f2288c;

    public C0118f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0189a.f4469n);
    }

    private C0126n getEmojiTextViewHelper() {
        if (this.f2288c == null) {
            this.f2288c = new C0126n(this);
        }
        return this.f2288c;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0117e c0117e = this.f2286a;
        if (c0117e != null) {
            c0117e.b();
        }
        C c2 = this.f2287b;
        if (c2 != null) {
            c2.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (g0.f2295a) {
            return super.getAutoSizeMaxTextSize();
        }
        C c2 = this.f2287b;
        if (c2 != null) {
            return c2.e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (g0.f2295a) {
            return super.getAutoSizeMinTextSize();
        }
        C c2 = this.f2287b;
        if (c2 != null) {
            return c2.f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (g0.f2295a) {
            return super.getAutoSizeStepGranularity();
        }
        C c2 = this.f2287b;
        if (c2 != null) {
            return c2.g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (g0.f2295a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C c2 = this.f2287b;
        return c2 != null ? c2.h() : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (g0.f2295a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C c2 = this.f2287b;
        if (c2 != null) {
            return c2.i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.h.m(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0117e c0117e = this.f2286a;
        if (c0117e != null) {
            return c0117e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0117e c0117e = this.f2286a;
        if (c0117e != null) {
            return c0117e.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2287b.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2287b.k();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        C c2 = this.f2287b;
        if (c2 != null) {
            c2.o(z2, i2, i3, i4, i5);
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        C c2 = this.f2287b;
        if (c2 == null || g0.f2295a || !c2.l()) {
            return;
        }
        this.f2287b.c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().c(z2);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i2, int i3, int i4, int i5) {
        if (g0.f2295a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i2, i3, i4, i5);
            return;
        }
        C c2 = this.f2287b;
        if (c2 != null) {
            c2.t(i2, i3, i4, i5);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i2) {
        if (g0.f2295a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i2);
            return;
        }
        C c2 = this.f2287b;
        if (c2 != null) {
            c2.u(iArr, i2);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i2) {
        if (g0.f2295a) {
            super.setAutoSizeTextTypeWithDefaults(i2);
            return;
        }
        C c2 = this.f2287b;
        if (c2 != null) {
            c2.v(i2);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0117e c0117e = this.f2286a;
        if (c0117e != null) {
            c0117e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0117e c0117e = this.f2286a;
        if (c0117e != null) {
            c0117e.g(i2);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.h.n(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().d(z2);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z2) {
        C c2 = this.f2287b;
        if (c2 != null) {
            c2.s(z2);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0117e c0117e = this.f2286a;
        if (c0117e != null) {
            c0117e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0117e c0117e = this.f2286a;
        if (c0117e != null) {
            c0117e.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f2287b.w(colorStateList);
        this.f2287b.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f2287b.x(mode);
        this.f2287b.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        C c2 = this.f2287b;
        if (c2 != null) {
            c2.q(context, i2);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i2, float f2) {
        if (g0.f2295a) {
            super.setTextSize(i2, f2);
            return;
        }
        C c2 = this.f2287b;
        if (c2 != null) {
            c2.A(i2, f2);
        }
    }

    public C0118f(Context context, AttributeSet attributeSet, int i2) {
        super(W.b(context), attributeSet, i2);
        V.a(this, getContext());
        C0117e c0117e = new C0117e(this);
        this.f2286a = c0117e;
        c0117e.e(attributeSet, i2);
        C c2 = new C(this);
        this.f2287b = c2;
        c2.m(attributeSet, i2);
        c2.b();
        getEmojiTextViewHelper().b(attributeSet, i2);
    }
}
