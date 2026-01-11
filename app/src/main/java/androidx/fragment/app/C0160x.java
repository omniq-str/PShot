package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.fragment.app.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0160x extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private final List f3195a;

    /* renamed from: b, reason: collision with root package name */
    private final List f3196b;

    /* renamed from: c, reason: collision with root package name */
    private View.OnApplyWindowInsetsListener f3197c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3198d;

    /* renamed from: androidx.fragment.app.x$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f3199a = new a();

        private a() {
        }

        public final WindowInsets a(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, View view, WindowInsets windowInsets) {
            B0.i.e(onApplyWindowInsetsListener, "onApplyWindowInsetsListener");
            B0.i.e(view, "v");
            B0.i.e(windowInsets, "insets");
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            B0.i.d(windowInsetsOnApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            return windowInsetsOnApplyWindowInsets;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0160x(Context context, AttributeSet attributeSet, J j2) {
        String str;
        super(context, attributeSet);
        B0.i.e(context, "context");
        B0.i.e(attributeSet, "attrs");
        B0.i.e(j2, "fm");
        this.f3195a = new ArrayList();
        this.f3196b = new ArrayList();
        this.f3198d = true;
        String classAttribute = attributeSet.getClassAttribute();
        int[] iArr = K.c.f433e;
        B0.i.d(iArr, "FragmentContainerView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(K.c.f434f) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(K.c.f435g);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        Fragment fragmentL0 = j2.l0(id);
        if (classAttribute != null && fragmentL0 == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag " + string;
                } else {
                    str = "";
                }
                throw new IllegalStateException("FragmentContainerView must have an android:id to add Fragment " + classAttribute + str);
            }
            Fragment fragmentA = j2.y0().a(context.getClassLoader(), classAttribute);
            B0.i.d(fragmentA, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            fragmentA.f2818z = id;
            fragmentA.f2763A = id;
            fragmentA.f2764B = string;
            fragmentA.f2814v = j2;
            fragmentA.f2815w = j2.A0();
            fragmentA.Z0(context, attributeSet, null);
            j2.r().p(true).d(this, fragmentA, string).j();
        }
        j2.g1(this);
    }

    private final void a(View view) {
        if (this.f3196b.contains(view)) {
            this.f3195a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        B0.i.e(view, "child");
        if (J.H0(view) != null) {
            super.addView(view, i2, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        B.Z zY;
        B0.i.e(windowInsets, "insets");
        B.Z zU = B.Z.u(windowInsets);
        B0.i.d(zU, "toWindowInsetsCompat(insets)");
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f3197c;
        if (onApplyWindowInsetsListener != null) {
            a aVar = a.f3199a;
            B0.i.b(onApplyWindowInsetsListener);
            zY = B.Z.u(aVar.a(onApplyWindowInsetsListener, this, windowInsets));
        } else {
            zY = B.L.y(this, zU);
        }
        B0.i.d(zY, "if (applyWindowInsetsLis…, insetsCompat)\n        }");
        if (!zY.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                B.L.e(getChildAt(i2), zY);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        B0.i.e(canvas, "canvas");
        if (this.f3198d) {
            Iterator it = this.f3195a.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j2) {
        B0.i.e(canvas, "canvas");
        B0.i.e(view, "child");
        if (this.f3198d && !this.f3195a.isEmpty() && this.f3195a.contains(view)) {
            return false;
        }
        return super.drawChild(canvas, view, j2);
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        B0.i.e(view, "view");
        this.f3196b.remove(view);
        if (this.f3195a.remove(view)) {
            this.f3198d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends Fragment> F getFragment() {
        return (F) J.o0(this).l0(getId());
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        B0.i.e(windowInsets, "insets");
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                B0.i.d(childAt, "view");
                a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        B0.i.e(view, "view");
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i2) {
        View childAt = getChildAt(i2);
        B0.i.d(childAt, "view");
        a(childAt);
        super.removeViewAt(i2);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        B0.i.e(view, "view");
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i2, int i3) {
        int i4 = i2 + i3;
        for (int i5 = i2; i5 < i4; i5++) {
            View childAt = getChildAt(i5);
            B0.i.d(childAt, "view");
            a(childAt);
        }
        super.removeViews(i2, i3);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i2, int i3) {
        int i4 = i2 + i3;
        for (int i5 = i2; i5 < i4; i5++) {
            View childAt = getChildAt(i5);
            B0.i.d(childAt, "view");
            a(childAt);
        }
        super.removeViewsInLayout(i2, i3);
    }

    public final void setDrawDisappearingViewsLast(boolean z2) {
        this.f3198d = z2;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.f3197c = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        B0.i.e(view, "view");
        if (view.getParent() == this) {
            this.f3196b.add(view);
        }
        super.startViewTransition(view);
    }
}
