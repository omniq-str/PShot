package androidx.appcompat.widget;

import B.Z;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.view.menu.j;
import d.AbstractC0189a;
import t.C0631b;

/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements G, B.A, B.B {

    /* renamed from: G, reason: collision with root package name */
    static final int[] f1894G = {AbstractC0189a.f4457b, R.attr.windowContentOverlay};

    /* renamed from: H, reason: collision with root package name */
    private static final B.Z f1895H = new Z.a().c(C0631b.b(0, 1, 0, 1)).a();

    /* renamed from: I, reason: collision with root package name */
    private static final Rect f1896I = new Rect();

    /* renamed from: A, reason: collision with root package name */
    ViewPropertyAnimator f1897A;

    /* renamed from: B, reason: collision with root package name */
    final AnimatorListenerAdapter f1898B;

    /* renamed from: C, reason: collision with root package name */
    private final Runnable f1899C;

    /* renamed from: D, reason: collision with root package name */
    private final Runnable f1900D;

    /* renamed from: E, reason: collision with root package name */
    private final B.C f1901E;

    /* renamed from: F, reason: collision with root package name */
    private final f f1902F;

    /* renamed from: a, reason: collision with root package name */
    private int f1903a;

    /* renamed from: b, reason: collision with root package name */
    private int f1904b;

    /* renamed from: c, reason: collision with root package name */
    private ContentFrameLayout f1905c;

    /* renamed from: d, reason: collision with root package name */
    ActionBarContainer f1906d;

    /* renamed from: e, reason: collision with root package name */
    private H f1907e;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f1908f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1909g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1910h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f1911i;

    /* renamed from: j, reason: collision with root package name */
    boolean f1912j;

    /* renamed from: k, reason: collision with root package name */
    private int f1913k;

    /* renamed from: l, reason: collision with root package name */
    private int f1914l;

    /* renamed from: m, reason: collision with root package name */
    private final Rect f1915m;

    /* renamed from: n, reason: collision with root package name */
    private final Rect f1916n;

    /* renamed from: o, reason: collision with root package name */
    private final Rect f1917o;

    /* renamed from: p, reason: collision with root package name */
    private final Rect f1918p;

    /* renamed from: q, reason: collision with root package name */
    private final Rect f1919q;

    /* renamed from: r, reason: collision with root package name */
    private final Rect f1920r;

    /* renamed from: s, reason: collision with root package name */
    private final Rect f1921s;

    /* renamed from: t, reason: collision with root package name */
    private final Rect f1922t;

    /* renamed from: u, reason: collision with root package name */
    private B.Z f1923u;

    /* renamed from: v, reason: collision with root package name */
    private B.Z f1924v;

    /* renamed from: w, reason: collision with root package name */
    private B.Z f1925w;

    /* renamed from: x, reason: collision with root package name */
    private B.Z f1926x;

    /* renamed from: y, reason: collision with root package name */
    private d f1927y;

    /* renamed from: z, reason: collision with root package name */
    private OverScroller f1928z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f1897A = null;
            actionBarOverlayLayout.f1912j = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f1897A = null;
            actionBarOverlayLayout.f1912j = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.v();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f1897A = actionBarOverlayLayout.f1906d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f1898B);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.v();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f1897A = actionBarOverlayLayout.f1906d.animate().translationY(-ActionBarOverlayLayout.this.f1906d.getHeight()).setListener(ActionBarOverlayLayout.this.f1898B);
        }
    }

    public interface d {
        void a(boolean z2);

        void b();

        void c();

        void d(int i2);

        void e();

        void f();
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i2, int i3) {
            super(i2, i3);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    private static final class f extends View {
        f(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1904b = 0;
        this.f1915m = new Rect();
        this.f1916n = new Rect();
        this.f1917o = new Rect();
        this.f1918p = new Rect();
        this.f1919q = new Rect();
        this.f1920r = new Rect();
        this.f1921s = new Rect();
        this.f1922t = new Rect();
        B.Z z2 = B.Z.f39b;
        this.f1923u = z2;
        this.f1924v = z2;
        this.f1925w = z2;
        this.f1926x = z2;
        this.f1898B = new a();
        this.f1899C = new b();
        this.f1900D = new c();
        w(context);
        this.f1901E = new B.C(this);
        f fVar = new f(context);
        this.f1902F = fVar;
        addView(fVar);
    }

    private void B() {
        v();
        this.f1899C.run();
    }

    private boolean C(float f2) {
        this.f1928z.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f1928z.getFinalY() > this.f1906d.getHeight();
    }

    private void p() {
        v();
        this.f1900D.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean q(android.view.View r2, android.graphics.Rect r3, boolean r4, boolean r5, boolean r6, boolean r7) {
        /*
            r1 = this;
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$e r1 = (androidx.appcompat.widget.ActionBarOverlayLayout.e) r1
            r2 = 1
            if (r4 == 0) goto L13
            int r4 = r1.leftMargin
            int r0 = r3.left
            if (r4 == r0) goto L13
            r1.leftMargin = r0
            r4 = r2
            goto L14
        L13:
            r4 = 0
        L14:
            if (r5 == 0) goto L1f
            int r5 = r1.topMargin
            int r0 = r3.top
            if (r5 == r0) goto L1f
            r1.topMargin = r0
            r4 = r2
        L1f:
            if (r7 == 0) goto L2a
            int r5 = r1.rightMargin
            int r7 = r3.right
            if (r5 == r7) goto L2a
            r1.rightMargin = r7
            r4 = r2
        L2a:
            if (r6 == 0) goto L35
            int r5 = r1.bottomMargin
            int r3 = r3.bottom
            if (r5 == r3) goto L35
            r1.bottomMargin = r3
            goto L36
        L35:
            r2 = r4
        L36:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.q(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    private boolean r() {
        B.L.d(this.f1902F, f1895H, this.f1918p);
        return !this.f1918p.equals(f1896I);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private H u(View view) {
        if (view instanceof H) {
            return (H) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void w(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f1894G);
        this.f1903a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f1908f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f1928z = new OverScroller(context);
    }

    private void y() {
        v();
        postDelayed(this.f1900D, 600L);
    }

    private void z() {
        v();
        postDelayed(this.f1899C, 600L);
    }

    void A() {
        if (this.f1905c == null) {
            this.f1905c = (ContentFrameLayout) findViewById(d.f.f4547b);
            this.f1906d = (ActionBarContainer) findViewById(d.f.f4548c);
            this.f1907e = u(findViewById(d.f.f4546a));
        }
    }

    @Override // androidx.appcompat.widget.G
    public void a(Menu menu, j.a aVar) {
        A();
        this.f1907e.a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.G
    public boolean b() {
        A();
        return this.f1907e.b();
    }

    @Override // androidx.appcompat.widget.G
    public boolean c() {
        A();
        return this.f1907e.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.G
    public boolean d() {
        A();
        return this.f1907e.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f1908f != null) {
            int bottom = this.f1906d.getVisibility() == 0 ? (int) (this.f1906d.getBottom() + this.f1906d.getTranslationY() + 0.5f) : 0;
            this.f1908f.setBounds(0, bottom, getWidth(), this.f1908f.getIntrinsicHeight() + bottom);
            this.f1908f.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.G
    public boolean e() {
        A();
        return this.f1907e.e();
    }

    @Override // androidx.appcompat.widget.G
    public void f() {
        A();
        this.f1907e.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.G
    public boolean g() {
        A();
        return this.f1907e.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f1906d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f1901E.a();
    }

    public CharSequence getTitle() {
        A();
        return this.f1907e.getTitle();
    }

    @Override // B.A
    public void h(View view, View view2, int i2, int i3) {
        if (i3 == 0) {
            onNestedScrollAccepted(view, view2, i2);
        }
    }

    @Override // B.A
    public void i(View view, int i2) {
        if (i2 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // B.A
    public void j(View view, int i2, int i3, int[] iArr, int i4) {
        if (i4 == 0) {
            onNestedPreScroll(view, i2, i3, iArr);
        }
    }

    @Override // androidx.appcompat.widget.G
    public void k(int i2) {
        A();
        if (i2 == 2) {
            this.f1907e.q();
        } else if (i2 == 5) {
            this.f1907e.s();
        } else {
            if (i2 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.G
    public void l() {
        A();
        this.f1907e.h();
    }

    @Override // B.B
    public void m(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        n(view, i2, i3, i4, i5, i6);
    }

    @Override // B.A
    public void n(View view, int i2, int i3, int i4, int i5, int i6) {
        if (i6 == 0) {
            onNestedScroll(view, i2, i3, i4, i5);
        }
    }

    @Override // B.A
    public boolean o(View view, View view2, int i2, int i3) {
        return i3 == 0 && onStartNestedScroll(view, view2, i2);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        A();
        B.Z zV = B.Z.v(windowInsets, this);
        boolean zQ = q(this.f1906d, new Rect(zV.i(), zV.k(), zV.j(), zV.h()), true, true, false, true);
        B.L.d(this, zV, this.f1915m);
        Rect rect = this.f1915m;
        B.Z zL = zV.l(rect.left, rect.top, rect.right, rect.bottom);
        this.f1923u = zL;
        boolean z2 = true;
        if (!this.f1924v.equals(zL)) {
            this.f1924v = this.f1923u;
            zQ = true;
        }
        if (this.f1916n.equals(this.f1915m)) {
            z2 = zQ;
        } else {
            this.f1916n.set(this.f1915m);
        }
        if (z2) {
            requestLayout();
        }
        return zV.a().c().b().t();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        w(getContext());
        B.L.E(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i7 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i8 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i7, i8, measuredWidth + i7, measuredHeight + i8);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        int measuredHeight;
        A();
        measureChildWithMargins(this.f1906d, i2, 0, i3, 0);
        e eVar = (e) this.f1906d.getLayoutParams();
        int iMax = Math.max(0, this.f1906d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f1906d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1906d.getMeasuredState());
        boolean z2 = (B.L.t(this) & 256) != 0;
        if (z2) {
            measuredHeight = this.f1903a;
            if (this.f1910h && this.f1906d.getTabContainer() != null) {
                measuredHeight += this.f1903a;
            }
        } else {
            measuredHeight = this.f1906d.getVisibility() != 8 ? this.f1906d.getMeasuredHeight() : 0;
        }
        this.f1917o.set(this.f1915m);
        this.f1925w = this.f1923u;
        if (this.f1909g || z2 || !r()) {
            this.f1925w = new Z.a(this.f1925w).c(C0631b.b(this.f1925w.i(), this.f1925w.k() + measuredHeight, this.f1925w.j(), this.f1925w.h())).a();
        } else {
            Rect rect = this.f1917o;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f1925w = this.f1925w.l(0, measuredHeight, 0, 0);
        }
        q(this.f1905c, this.f1917o, true, true, true, true);
        if (!this.f1926x.equals(this.f1925w)) {
            B.Z z3 = this.f1925w;
            this.f1926x = z3;
            B.L.e(this.f1905c, z3);
        }
        measureChildWithMargins(this.f1905c, i2, 0, i3, 0);
        e eVar2 = (e) this.f1905c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f1905c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f1905c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1905c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i2, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i3, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f2, float f3, boolean z2) {
        if (!this.f1911i || !z2) {
            return false;
        }
        if (C(f3)) {
            p();
        } else {
            B();
        }
        this.f1912j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        int i6 = this.f1913k + i3;
        this.f1913k = i6;
        setActionBarHideOffset(i6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i2) {
        this.f1901E.b(view, view2, i2);
        this.f1913k = getActionBarHideOffset();
        v();
        d dVar = this.f1927y;
        if (dVar != null) {
            dVar.c();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i2) {
        if ((i2 & 2) == 0 || this.f1906d.getVisibility() != 0) {
            return false;
        }
        return this.f1911i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f1911i && !this.f1912j) {
            if (this.f1913k <= this.f1906d.getHeight()) {
                z();
            } else {
                y();
            }
        }
        d dVar = this.f1927y;
        if (dVar != null) {
            dVar.f();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i2) {
        super.onWindowSystemUiVisibilityChanged(i2);
        A();
        int i3 = this.f1914l ^ i2;
        this.f1914l = i2;
        boolean z2 = (i2 & 4) == 0;
        boolean z3 = (i2 & 256) != 0;
        d dVar = this.f1927y;
        if (dVar != null) {
            dVar.a(!z3);
            if (z2 || !z3) {
                this.f1927y.b();
            } else {
                this.f1927y.e();
            }
        }
        if ((i3 & 256) == 0 || this.f1927y == null) {
            return;
        }
        B.L.E(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        this.f1904b = i2;
        d dVar = this.f1927y;
        if (dVar != null) {
            dVar.d(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    public void setActionBarHideOffset(int i2) {
        v();
        this.f1906d.setTranslationY(-Math.max(0, Math.min(i2, this.f1906d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f1927y = dVar;
        if (getWindowToken() != null) {
            this.f1927y.d(this.f1904b);
            int i2 = this.f1914l;
            if (i2 != 0) {
                onWindowSystemUiVisibilityChanged(i2);
                B.L.E(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z2) {
        this.f1910h = z2;
    }

    public void setHideOnContentScrollEnabled(boolean z2) {
        if (z2 != this.f1911i) {
            this.f1911i = z2;
            if (z2) {
                return;
            }
            v();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i2) {
        A();
        this.f1907e.setIcon(i2);
    }

    public void setLogo(int i2) {
        A();
        this.f1907e.k(i2);
    }

    public void setOverlayMode(boolean z2) {
        this.f1909g = z2;
    }

    public void setShowingForActionMode(boolean z2) {
    }

    public void setUiOptions(int i2) {
    }

    @Override // androidx.appcompat.widget.G
    public void setWindowCallback(Window.Callback callback) {
        A();
        this.f1907e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.G
    public void setWindowTitle(CharSequence charSequence) {
        A();
        this.f1907e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    void v() {
        removeCallbacks(this.f1899C);
        removeCallbacks(this.f1900D);
        ViewPropertyAnimator viewPropertyAnimator = this.f1897A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean x() {
        return this.f1909g;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        A();
        this.f1907e.setIcon(drawable);
    }
}
