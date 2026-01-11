package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import e.AbstractC0200a;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import t.AbstractC0636g;
import z.AbstractC0678a;

/* loaded from: classes.dex */
public class D extends TextView {

    /* renamed from: a, reason: collision with root package name */
    private final C0117e f1985a;

    /* renamed from: b, reason: collision with root package name */
    private final C f1986b;

    /* renamed from: c, reason: collision with root package name */
    private final B f1987c;

    /* renamed from: d, reason: collision with root package name */
    private C0126n f1988d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1989e;

    /* renamed from: f, reason: collision with root package name */
    private a f1990f;

    /* renamed from: g, reason: collision with root package name */
    private Future f1991g;

    private interface a {
        void a(int[] iArr, int i2);

        void b(TextClassifier textClassifier);

        int c();

        int[] d();

        void e(int i2);

        void f(int i2);

        TextClassifier g();

        int h();

        int i();

        void j(int i2);

        void k(int i2, int i3, int i4, int i5);

        void l(int i2, float f2);

        int m();
    }

    class b implements a {
        b() {
        }

        @Override // androidx.appcompat.widget.D.a
        public void a(int[] iArr, int i2) {
            D.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i2);
        }

        @Override // androidx.appcompat.widget.D.a
        public void b(TextClassifier textClassifier) {
            D.super.setTextClassifier(textClassifier);
        }

        @Override // androidx.appcompat.widget.D.a
        public int c() {
            return D.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.D.a
        public int[] d() {
            return D.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.D.a
        public TextClassifier g() {
            return D.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.D.a
        public int h() {
            return D.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.D.a
        public int i() {
            return D.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.D.a
        public void j(int i2) {
            D.super.setAutoSizeTextTypeWithDefaults(i2);
        }

        @Override // androidx.appcompat.widget.D.a
        public void k(int i2, int i3, int i4, int i5) {
            D.super.setAutoSizeTextTypeUniformWithConfiguration(i2, i3, i4, i5);
        }

        @Override // androidx.appcompat.widget.D.a
        public void l(int i2, float f2) {
        }

        @Override // androidx.appcompat.widget.D.a
        public int m() {
            return D.super.getAutoSizeTextType();
        }
    }

    class c extends b {
        c() {
            super();
        }

        @Override // androidx.appcompat.widget.D.a
        public void e(int i2) {
            D.super.setLastBaselineToBottomHeight(i2);
        }

        @Override // androidx.appcompat.widget.D.a
        public void f(int i2) {
            D.super.setFirstBaselineToTopHeight(i2);
        }
    }

    class d extends c {
        d() {
            super();
        }

        @Override // androidx.appcompat.widget.D.b, androidx.appcompat.widget.D.a
        public void l(int i2, float f2) {
            D.super.setLineHeight(i2, f2);
        }
    }

    public D(Context context) {
        this(context, null);
    }

    private C0126n getEmojiTextViewHelper() {
        if (this.f1988d == null) {
            this.f1988d = new C0126n(this);
        }
        return this.f1988d;
    }

    private void r() {
        Future future = this.f1991g;
        if (future != null) {
            try {
                this.f1991g = null;
                android.support.v4.media.session.b.a(future.get());
                androidx.core.widget.h.k(this, null);
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0117e c0117e = this.f1985a;
        if (c0117e != null) {
            c0117e.b();
        }
        C c2 = this.f1986b;
        if (c2 != null) {
            c2.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (g0.f2295a) {
            return getSuperCaller().i();
        }
        C c2 = this.f1986b;
        if (c2 != null) {
            return c2.e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (g0.f2295a) {
            return getSuperCaller().c();
        }
        C c2 = this.f1986b;
        if (c2 != null) {
            return c2.f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (g0.f2295a) {
            return getSuperCaller().h();
        }
        C c2 = this.f1986b;
        if (c2 != null) {
            return c2.g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (g0.f2295a) {
            return getSuperCaller().d();
        }
        C c2 = this.f1986b;
        return c2 != null ? c2.h() : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (g0.f2295a) {
            return getSuperCaller().m() == 1 ? 1 : 0;
        }
        C c2 = this.f1986b;
        if (c2 != null) {
            return c2.i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.h.m(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return androidx.core.widget.h.a(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return androidx.core.widget.h.b(this);
    }

    a getSuperCaller() {
        if (this.f1990f == null) {
            if (Build.VERSION.SDK_INT >= 34) {
                this.f1990f = new d();
            } else {
                this.f1990f = new c();
            }
        }
        return this.f1990f;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0117e c0117e = this.f1985a;
        if (c0117e != null) {
            return c0117e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0117e c0117e = this.f1985a;
        if (c0117e != null) {
            return c0117e.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1986b.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1986b.k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        r();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return getSuperCaller().g();
    }

    public AbstractC0678a.C0071a getTextMetricsParamsCompat() {
        return androidx.core.widget.h.d(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f1986b.r(this, inputConnectionOnCreateInputConnection, editorInfo);
        return AbstractC0127o.a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30 || i2 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        C c2 = this.f1986b;
        if (c2 != null) {
            c2.o(z2, i2, i3, i4, i5);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i2, int i3) {
        r();
        super.onMeasure(i2, i3);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        C c2 = this.f1986b;
        if (c2 == null || g0.f2295a || !c2.l()) {
            return;
        }
        this.f1986b.c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().c(z2);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i2, int i3, int i4, int i5) {
        if (g0.f2295a) {
            getSuperCaller().k(i2, i3, i4, i5);
            return;
        }
        C c2 = this.f1986b;
        if (c2 != null) {
            c2.t(i2, i3, i4, i5);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i2) {
        if (g0.f2295a) {
            getSuperCaller().a(iArr, i2);
            return;
        }
        C c2 = this.f1986b;
        if (c2 != null) {
            c2.u(iArr, i2);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i2) {
        if (g0.f2295a) {
            getSuperCaller().j(i2);
            return;
        }
        C c2 = this.f1986b;
        if (c2 != null) {
            c2.v(i2);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0117e c0117e = this.f1985a;
        if (c0117e != null) {
            c0117e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0117e c0117e = this.f1985a;
        if (c0117e != null) {
            c0117e.g(i2);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C c2 = this.f1986b;
        if (c2 != null) {
            c2.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C c2 = this.f1986b;
        if (c2 != null) {
            c2.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C c2 = this.f1986b;
        if (c2 != null) {
            c2.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C c2 = this.f1986b;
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

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i2) {
        getSuperCaller().f(i2);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i2) {
        getSuperCaller().e(i2);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i2) {
        androidx.core.widget.h.i(this, i2);
    }

    public void setPrecomputedText(AbstractC0678a abstractC0678a) {
        androidx.core.widget.h.k(this, abstractC0678a);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0117e c0117e = this.f1985a;
        if (c0117e != null) {
            c0117e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0117e c0117e = this.f1985a;
        if (c0117e != null) {
            c0117e.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f1986b.w(colorStateList);
        this.f1986b.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f1986b.x(mode);
        this.f1986b.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        C c2 = this.f1986b;
        if (c2 != null) {
            c2.q(context, i2);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        getSuperCaller().b(textClassifier);
    }

    public void setTextFuture(Future<AbstractC0678a> future) {
        this.f1991g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(AbstractC0678a.C0071a c0071a) {
        androidx.core.widget.h.l(this, c0071a);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i2, float f2) {
        if (g0.f2295a) {
            super.setTextSize(i2, f2);
            return;
        }
        C c2 = this.f1986b;
        if (c2 != null) {
            c2.A(i2, f2);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i2) {
        if (this.f1989e) {
            return;
        }
        Typeface typefaceA = (typeface == null || i2 <= 0) ? null : AbstractC0636g.a(getContext(), typeface, i2);
        this.f1989e = true;
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        try {
            super.setTypeface(typeface, i2);
        } finally {
            this.f1989e = false;
        }
    }

    public D(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i2, float f2) {
        if (Build.VERSION.SDK_INT >= 34) {
            getSuperCaller().l(i2, f2);
        } else {
            androidx.core.widget.h.j(this, i2, f2);
        }
    }

    public D(Context context, AttributeSet attributeSet, int i2) {
        super(W.b(context), attributeSet, i2);
        this.f1989e = false;
        this.f1990f = null;
        V.a(this, getContext());
        C0117e c0117e = new C0117e(this);
        this.f1985a = c0117e;
        c0117e.e(attributeSet, i2);
        C c2 = new C(this);
        this.f1986b = c2;
        c2.m(attributeSet, i2);
        c2.b();
        this.f1987c = new B(this);
        getEmojiTextViewHelper().b(attributeSet, i2);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i2 != 0 ? AbstractC0200a.b(context, i2) : null, i3 != 0 ? AbstractC0200a.b(context, i3) : null, i4 != 0 ? AbstractC0200a.b(context, i4) : null, i5 != 0 ? AbstractC0200a.b(context, i5) : null);
        C c2 = this.f1986b;
        if (c2 != null) {
            c2.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i2 != 0 ? AbstractC0200a.b(context, i2) : null, i3 != 0 ? AbstractC0200a.b(context, i3) : null, i4 != 0 ? AbstractC0200a.b(context, i4) : null, i5 != 0 ? AbstractC0200a.b(context, i5) : null);
        C c2 = this.f1986b;
        if (c2 != null) {
            c2.p();
        }
    }
}
