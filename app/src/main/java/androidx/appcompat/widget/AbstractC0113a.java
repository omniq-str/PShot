package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import d.AbstractC0189a;

/* renamed from: androidx.appcompat.widget.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0113a extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    protected final C0024a f2210a;

    /* renamed from: b, reason: collision with root package name */
    protected final Context f2211b;

    /* renamed from: c, reason: collision with root package name */
    protected ActionMenuView f2212c;

    /* renamed from: d, reason: collision with root package name */
    protected C0115c f2213d;

    /* renamed from: e, reason: collision with root package name */
    protected int f2214e;

    /* renamed from: f, reason: collision with root package name */
    protected B.V f2215f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f2216g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f2217h;

    /* renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    protected class C0024a implements B.W {

        /* renamed from: a, reason: collision with root package name */
        private boolean f2218a = false;

        /* renamed from: b, reason: collision with root package name */
        int f2219b;

        protected C0024a() {
        }

        @Override // B.W
        public void a(View view) {
            if (this.f2218a) {
                return;
            }
            AbstractC0113a abstractC0113a = AbstractC0113a.this;
            abstractC0113a.f2215f = null;
            AbstractC0113a.super.setVisibility(this.f2219b);
        }

        @Override // B.W
        public void b(View view) {
            AbstractC0113a.super.setVisibility(0);
            this.f2218a = false;
        }

        @Override // B.W
        public void c(View view) {
            this.f2218a = true;
        }

        public C0024a d(B.V v2, int i2) {
            AbstractC0113a.this.f2215f = v2;
            this.f2219b = i2;
            return this;
        }
    }

    AbstractC0113a(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2210a = new C0024a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(AbstractC0189a.f4456a, typedValue, true) || typedValue.resourceId == 0) {
            this.f2211b = context;
        } else {
            this.f2211b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    protected static int d(int i2, int i3, boolean z2) {
        return z2 ? i2 - i3 : i2 + i3;
    }

    protected int c(View view, int i2, int i3, int i4) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), i3);
        return Math.max(0, (i2 - view.getMeasuredWidth()) - i4);
    }

    protected int e(View view, int i2, int i3, int i4, boolean z2) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i5 = i3 + ((i4 - measuredHeight) / 2);
        if (z2) {
            view.layout(i2 - measuredWidth, i5, i2, measuredHeight + i5);
        } else {
            view.layout(i2, i5, i2 + measuredWidth, measuredHeight + i5);
        }
        return z2 ? -measuredWidth : measuredWidth;
    }

    public B.V f(int i2, long j2) {
        B.V v2 = this.f2215f;
        if (v2 != null) {
            v2.c();
        }
        if (i2 != 0) {
            B.V vB = B.L.c(this).b(0.0f);
            vB.f(j2);
            vB.h(this.f2210a.d(vB, i2));
            return vB;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        B.V vB2 = B.L.c(this).b(1.0f);
        vB2.f(j2);
        vB2.h(this.f2210a.d(vB2, i2));
        return vB2;
    }

    public int getAnimatedVisibility() {
        return this.f2215f != null ? this.f2210a.f2219b : getVisibility();
    }

    public int getContentHeight() {
        return this.f2214e;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, d.j.f4655a, AbstractC0189a.f4458c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(d.j.f4681j, 0));
        typedArrayObtainStyledAttributes.recycle();
        C0115c c0115c = this.f2213d;
        if (c0115c != null) {
            c0115c.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2217h = false;
        }
        if (!this.f2217h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f2217h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2217h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2216g = false;
        }
        if (!this.f2216g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f2216g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2216g = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i2);

    @Override // android.view.View
    public void setVisibility(int i2) {
        if (i2 != getVisibility()) {
            B.V v2 = this.f2215f;
            if (v2 != null) {
                v2.c();
            }
            super.setVisibility(i2);
        }
    }
}
