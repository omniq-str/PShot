package androidx.appcompat.widget;

import B.C0092v;
import B.InterfaceC0091u;
import B.InterfaceC0094x;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.a;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import d.AbstractC0189a;
import e.AbstractC0200a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC0091u {

    /* renamed from: A, reason: collision with root package name */
    private ColorStateList f2129A;

    /* renamed from: B, reason: collision with root package name */
    private boolean f2130B;

    /* renamed from: C, reason: collision with root package name */
    private boolean f2131C;

    /* renamed from: D, reason: collision with root package name */
    private final ArrayList f2132D;

    /* renamed from: E, reason: collision with root package name */
    private final ArrayList f2133E;

    /* renamed from: F, reason: collision with root package name */
    private final int[] f2134F;

    /* renamed from: G, reason: collision with root package name */
    final C0092v f2135G;

    /* renamed from: H, reason: collision with root package name */
    private ArrayList f2136H;

    /* renamed from: I, reason: collision with root package name */
    private final ActionMenuView.e f2137I;

    /* renamed from: J, reason: collision with root package name */
    private d0 f2138J;

    /* renamed from: K, reason: collision with root package name */
    private C0115c f2139K;

    /* renamed from: L, reason: collision with root package name */
    private f f2140L;

    /* renamed from: M, reason: collision with root package name */
    private j.a f2141M;

    /* renamed from: N, reason: collision with root package name */
    e.a f2142N;

    /* renamed from: O, reason: collision with root package name */
    private boolean f2143O;

    /* renamed from: P, reason: collision with root package name */
    private OnBackInvokedCallback f2144P;

    /* renamed from: Q, reason: collision with root package name */
    private OnBackInvokedDispatcher f2145Q;

    /* renamed from: R, reason: collision with root package name */
    private boolean f2146R;

    /* renamed from: S, reason: collision with root package name */
    private final Runnable f2147S;

    /* renamed from: a, reason: collision with root package name */
    ActionMenuView f2148a;

    /* renamed from: b, reason: collision with root package name */
    private TextView f2149b;

    /* renamed from: c, reason: collision with root package name */
    private TextView f2150c;

    /* renamed from: d, reason: collision with root package name */
    private ImageButton f2151d;

    /* renamed from: e, reason: collision with root package name */
    private ImageView f2152e;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f2153f;

    /* renamed from: g, reason: collision with root package name */
    private CharSequence f2154g;

    /* renamed from: h, reason: collision with root package name */
    ImageButton f2155h;

    /* renamed from: i, reason: collision with root package name */
    View f2156i;

    /* renamed from: j, reason: collision with root package name */
    private Context f2157j;

    /* renamed from: k, reason: collision with root package name */
    private int f2158k;

    /* renamed from: l, reason: collision with root package name */
    private int f2159l;

    /* renamed from: m, reason: collision with root package name */
    private int f2160m;

    /* renamed from: n, reason: collision with root package name */
    int f2161n;

    /* renamed from: o, reason: collision with root package name */
    private int f2162o;

    /* renamed from: p, reason: collision with root package name */
    private int f2163p;

    /* renamed from: q, reason: collision with root package name */
    private int f2164q;

    /* renamed from: r, reason: collision with root package name */
    private int f2165r;

    /* renamed from: s, reason: collision with root package name */
    private int f2166s;

    /* renamed from: t, reason: collision with root package name */
    private T f2167t;

    /* renamed from: u, reason: collision with root package name */
    private int f2168u;

    /* renamed from: v, reason: collision with root package name */
    private int f2169v;

    /* renamed from: w, reason: collision with root package name */
    private int f2170w;

    /* renamed from: x, reason: collision with root package name */
    private CharSequence f2171x;

    /* renamed from: y, reason: collision with root package name */
    private CharSequence f2172y;

    /* renamed from: z, reason: collision with root package name */
    private ColorStateList f2173z;

    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f2135G.d(menuItem)) {
                return true;
            }
            Toolbar.this.getClass();
            return false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.P();
        }
    }

    class c implements e.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            e.a aVar = Toolbar.this.f2142N;
            return aVar != null && aVar.a(eVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (!Toolbar.this.f2148a.H()) {
                Toolbar.this.f2135G.e(eVar);
            }
            e.a aVar = Toolbar.this.f2142N;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    static class e {
        static OnBackInvokedDispatcher a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.c0
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        static void d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    private class f implements androidx.appcompat.view.menu.j {

        /* renamed from: a, reason: collision with root package name */
        androidx.appcompat.view.menu.e f2178a;

        /* renamed from: b, reason: collision with root package name */
        androidx.appcompat.view.menu.g f2179b;

        f() {
        }

        @Override // androidx.appcompat.view.menu.j
        public void a(androidx.appcompat.view.menu.e eVar, boolean z2) {
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean c() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public void d(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f2178a;
            if (eVar2 != null && (gVar = this.f2179b) != null) {
                eVar2.f(gVar);
            }
            this.f2178a = eVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean e(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            KeyEvent.Callback callback = Toolbar.this.f2156i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).d();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f2156i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f2155h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f2156i = null;
            toolbar3.a();
            this.f2179b = null;
            Toolbar.this.requestLayout();
            gVar.r(false);
            Toolbar.this.Q();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean g(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f2155h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f2155h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f2155h);
            }
            Toolbar.this.f2156i = gVar.getActionView();
            this.f2179b = gVar;
            ViewParent parent2 = Toolbar.this.f2156i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f2156i);
                }
                g gVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                gVarGenerateDefaultLayoutParams.f1382a = (toolbar4.f2161n & 112) | 8388611;
                gVarGenerateDefaultLayoutParams.f2181b = 2;
                toolbar4.f2156i.setLayoutParams(gVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f2156i);
            }
            Toolbar.this.I();
            Toolbar.this.requestLayout();
            gVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f2156i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).c();
            }
            Toolbar.this.Q();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean i(androidx.appcompat.view.menu.m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public void j(boolean z2) {
            if (this.f2179b != null) {
                androidx.appcompat.view.menu.e eVar = this.f2178a;
                if (eVar != null) {
                    int size = eVar.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (this.f2178a.getItem(i2) == this.f2179b) {
                            return;
                        }
                    }
                }
                e(this.f2178a, this.f2179b);
            }
        }
    }

    public interface h {
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0189a.f4455H);
    }

    private int C(View view, int i2, int[] iArr, int i3) {
        g gVar = (g) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int iMax = i2 + Math.max(0, i4);
        iArr[0] = Math.max(0, -i4);
        int iQ = q(view, i3);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iQ, iMax + measuredWidth, view.getMeasuredHeight() + iQ);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int D(View view, int i2, int[] iArr, int i3) {
        g gVar = (g) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int iMax = i2 - Math.max(0, i4);
        iArr[1] = Math.max(0, -i4);
        int iQ = q(view, i3);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iQ, iMax, view.getMeasuredHeight() + iQ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int E(View view, int i2, int i3, int i4, int i5, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i6 = marginLayoutParams.leftMargin - iArr[0];
        int i7 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i7);
        iArr[0] = Math.max(0, -i6);
        iArr[1] = Math.max(0, -i7);
        view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingLeft() + getPaddingRight() + iMax + i3, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i4, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i5, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void F(View view, int i2, int i3, int i4, int i5, int i6) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i4, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i5, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i6 >= 0) {
            if (mode != 0) {
                i6 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i6);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f2135G.b(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f2136H = currentMenuItems2;
    }

    private void H() {
        removeCallbacks(this.f2147S);
        post(this.f2147S);
    }

    private boolean N() {
        if (!this.f2143O) {
            return false;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (O(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean O(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List list, int i2) {
        boolean z2 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int iA = B.r.a(i2, getLayoutDirection());
        list.clear();
        if (!z2) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f2181b == 0 && O(childAt) && p(gVar.f1382a) == iA) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f2181b == 0 && O(childAt2) && p(gVar2.f1382a) == iA) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        g gVarGenerateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (g) layoutParams;
        gVarGenerateDefaultLayoutParams.f2181b = 1;
        if (!z2 || this.f2156i == null) {
            addView(view, gVarGenerateDefaultLayoutParams);
        } else {
            view.setLayoutParams(gVarGenerateDefaultLayoutParams);
            this.f2133E.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i2 = 0; i2 < menu.size(); i2++) {
            arrayList.add(menu.getItem(i2));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.g(getContext());
    }

    private void h() {
        if (this.f2167t == null) {
            this.f2167t = new T();
        }
    }

    private void i() {
        if (this.f2152e == null) {
            this.f2152e = new r(getContext());
        }
    }

    private void j() {
        k();
        if (this.f2148a.L() == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) this.f2148a.getMenu();
            if (this.f2140L == null) {
                this.f2140L = new f();
            }
            this.f2148a.setExpandedActionViewsExclusive(true);
            eVar.c(this.f2140L, this.f2157j);
            Q();
        }
    }

    private void k() {
        if (this.f2148a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f2148a = actionMenuView;
            actionMenuView.setPopupTheme(this.f2158k);
            this.f2148a.setOnMenuItemClickListener(this.f2137I);
            this.f2148a.M(this.f2141M, new c());
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f1382a = (this.f2161n & 112) | 8388613;
            this.f2148a.setLayoutParams(gVarGenerateDefaultLayoutParams);
            c(this.f2148a, false);
        }
    }

    private void l() {
        if (this.f2151d == null) {
            this.f2151d = new C0128p(getContext(), null, AbstractC0189a.f4454G);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f1382a = (this.f2161n & 112) | 8388611;
            this.f2151d.setLayoutParams(gVarGenerateDefaultLayoutParams);
        }
    }

    private int p(int i2) {
        int layoutDirection = getLayoutDirection();
        int iA = B.r.a(i2, layoutDirection) & 7;
        return (iA == 1 || iA == 3 || iA == 5) ? iA : layoutDirection == 1 ? 5 : 3;
    }

    private int q(View view, int i2) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i3 = i2 > 0 ? (measuredHeight - i2) / 2 : 0;
        int iR = r(gVar.f1382a);
        if (iR == 48) {
            return getPaddingTop() - i3;
        }
        if (iR == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i3;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    private int r(int i2) {
        int i3 = i2 & 112;
        return (i3 == 16 || i3 == 48 || i3 == 80) ? i3 : this.f2170w & 112;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List list, int[] iArr) {
        int i2 = iArr[0];
        int i3 = iArr[1];
        int size = list.size();
        int i4 = 0;
        int measuredWidth = 0;
        while (i4 < size) {
            View view = (View) list.get(i4);
            g gVar = (g) view.getLayoutParams();
            int i5 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i2;
            int i6 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i3;
            int iMax = Math.max(0, i5);
            int iMax2 = Math.max(0, i6);
            int iMax3 = Math.max(0, -i5);
            int iMax4 = Math.max(0, -i6);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i4++;
            i3 = iMax4;
            i2 = iMax3;
        }
        return measuredWidth;
    }

    private boolean z(View view) {
        return view.getParent() == this || this.f2133E.contains(view);
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f2148a;
        return actionMenuView != null && actionMenuView.G();
    }

    public boolean B() {
        ActionMenuView actionMenuView = this.f2148a;
        return actionMenuView != null && actionMenuView.H();
    }

    @Override // B.InterfaceC0091u
    public void D0(InterfaceC0094x interfaceC0094x) {
        this.f2135G.f(interfaceC0094x);
    }

    void I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).f2181b != 2 && childAt != this.f2148a) {
                removeViewAt(childCount);
                this.f2133E.add(childAt);
            }
        }
    }

    public void J(int i2, int i3) {
        h();
        this.f2167t.g(i2, i3);
    }

    public void K(androidx.appcompat.view.menu.e eVar, C0115c c0115c) {
        if (eVar == null && this.f2148a == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.e eVarL = this.f2148a.L();
        if (eVarL == eVar) {
            return;
        }
        if (eVarL != null) {
            eVarL.P(this.f2139K);
            eVarL.P(this.f2140L);
        }
        if (this.f2140L == null) {
            this.f2140L = new f();
        }
        c0115c.G(true);
        if (eVar != null) {
            eVar.c(c0115c, this.f2157j);
            eVar.c(this.f2140L, this.f2157j);
        } else {
            c0115c.d(this.f2157j, null);
            this.f2140L.d(this.f2157j, null);
            c0115c.j(true);
            this.f2140L.j(true);
        }
        this.f2148a.setPopupTheme(this.f2158k);
        this.f2148a.setPresenter(c0115c);
        this.f2139K = c0115c;
        Q();
    }

    public void L(Context context, int i2) {
        this.f2160m = i2;
        TextView textView = this.f2150c;
        if (textView != null) {
            textView.setTextAppearance(context, i2);
        }
    }

    public void M(Context context, int i2) {
        this.f2159l = i2;
        TextView textView = this.f2149b;
        if (textView != null) {
            textView.setTextAppearance(context, i2);
        }
    }

    public boolean P() {
        ActionMenuView actionMenuView = this.f2148a;
        return actionMenuView != null && actionMenuView.N();
    }

    void Q() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            boolean z2 = v() && onBackInvokedDispatcherA != null && isAttachedToWindow() && this.f2146R;
            if (z2 && this.f2145Q == null) {
                if (this.f2144P == null) {
                    this.f2144P = e.b(new Runnable() { // from class: androidx.appcompat.widget.a0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f2221a.e();
                        }
                    });
                }
                e.c(onBackInvokedDispatcherA, this.f2144P);
                this.f2145Q = onBackInvokedDispatcherA;
                return;
            }
            if (z2 || (onBackInvokedDispatcher = this.f2145Q) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.f2144P);
            this.f2145Q = null;
        }
    }

    @Override // B.InterfaceC0091u
    public void R(InterfaceC0094x interfaceC0094x) {
        this.f2135G.a(interfaceC0094x);
    }

    void a() {
        for (int size = this.f2133E.size() - 1; size >= 0; size--) {
            addView((View) this.f2133E.get(size));
        }
        this.f2133E.clear();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f2148a) != null && actionMenuView.I();
    }

    public void e() {
        f fVar = this.f2140L;
        androidx.appcompat.view.menu.g gVar = fVar == null ? null : fVar.f2179b;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f2148a;
        if (actionMenuView != null) {
            actionMenuView.z();
        }
    }

    void g() {
        if (this.f2155h == null) {
            C0128p c0128p = new C0128p(getContext(), null, AbstractC0189a.f4454G);
            this.f2155h = c0128p;
            c0128p.setImageDrawable(this.f2153f);
            this.f2155h.setContentDescription(this.f2154g);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f1382a = (this.f2161n & 112) | 8388611;
            gVarGenerateDefaultLayoutParams.f2181b = 2;
            this.f2155h.setLayoutParams(gVarGenerateDefaultLayoutParams);
            this.f2155h.setOnClickListener(new d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f2155h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f2155h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        T t2 = this.f2167t;
        if (t2 != null) {
            return t2.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i2 = this.f2169v;
        return i2 != Integer.MIN_VALUE ? i2 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        T t2 = this.f2167t;
        if (t2 != null) {
            return t2.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        T t2 = this.f2167t;
        if (t2 != null) {
            return t2.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        T t2 = this.f2167t;
        if (t2 != null) {
            return t2.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i2 = this.f2168u;
        return i2 != Integer.MIN_VALUE ? i2 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e eVarL;
        ActionMenuView actionMenuView = this.f2148a;
        return (actionMenuView == null || (eVarL = actionMenuView.L()) == null || !eVarL.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f2169v, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f2168u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f2152e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f2152e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f2148a.getMenu();
    }

    View getNavButtonView() {
        return this.f2151d;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f2151d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f2151d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    C0115c getOuterActionMenuPresenter() {
        return this.f2139K;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f2148a.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f2157j;
    }

    public int getPopupTheme() {
        return this.f2158k;
    }

    public CharSequence getSubtitle() {
        return this.f2172y;
    }

    final TextView getSubtitleTextView() {
        return this.f2150c;
    }

    public CharSequence getTitle() {
        return this.f2171x;
    }

    public int getTitleMarginBottom() {
        return this.f2166s;
    }

    public int getTitleMarginEnd() {
        return this.f2164q;
    }

    public int getTitleMarginStart() {
        return this.f2163p;
    }

    public int getTitleMarginTop() {
        return this.f2165r;
    }

    final TextView getTitleTextView() {
        return this.f2149b;
    }

    public H getWrapper() {
        if (this.f2138J == null) {
            this.f2138J = new d0(this, true);
        }
        return this.f2138J;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public g generateDefaultLayoutParams() {
        return new g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof g ? new g((g) layoutParams) : layoutParams instanceof a.C0021a ? new g((a.C0021a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new g((ViewGroup.MarginLayoutParams) layoutParams) : new g(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f2147S);
        Q();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2131C = false;
        }
        if (!this.f2131C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f2131C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2131C = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02a1 A[LOOP:0: B:106:0x029f->B:107:0x02a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02c3 A[LOOP:1: B:109:0x02c1->B:110:0x02c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02fc A[LOOP:2: B:118:0x02fa->B:119:0x02fc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0227  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int measuredHeight;
        int iCombineMeasuredStates2;
        int iMax2;
        int[] iArr = this.f2134F;
        boolean zB = g0.b(this);
        int i4 = !zB ? 1 : 0;
        if (O(this.f2151d)) {
            F(this.f2151d, i2, 0, i3, 0, this.f2162o);
            measuredWidth = this.f2151d.getMeasuredWidth() + s(this.f2151d);
            iMax = Math.max(0, this.f2151d.getMeasuredHeight() + t(this.f2151d));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f2151d.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (O(this.f2155h)) {
            F(this.f2155h, i2, 0, i3, 0, this.f2162o);
            measuredWidth = this.f2155h.getMeasuredWidth() + s(this.f2155h);
            iMax = Math.max(iMax, this.f2155h.getMeasuredHeight() + t(this.f2155h));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2155h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (O(this.f2148a)) {
            F(this.f2148a, i2, iMax3, i3, 0, this.f2162o);
            measuredWidth2 = this.f2148a.getMeasuredWidth() + s(this.f2148a);
            iMax = Math.max(iMax, this.f2148a.getMeasuredHeight() + t(this.f2148a));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2148a.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr[i4] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (O(this.f2156i)) {
            iMax4 += E(this.f2156i, i2, iMax4, i3, 0, iArr);
            iMax = Math.max(iMax, this.f2156i.getMeasuredHeight() + t(this.f2156i));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2156i.getMeasuredState());
        }
        if (O(this.f2152e)) {
            iMax4 += E(this.f2152e, i2, iMax4, i3, 0, iArr);
            iMax = Math.max(iMax, this.f2152e.getMeasuredHeight() + t(this.f2152e));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2152e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (((g) childAt.getLayoutParams()).f2181b == 0 && O(childAt)) {
                iMax4 += E(childAt, i2, iMax4, i3, 0, iArr);
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i6 = this.f2165r + this.f2166s;
        int i7 = this.f2163p + this.f2164q;
        if (O(this.f2149b)) {
            E(this.f2149b, i2, iMax4 + i7, i3, i6, iArr);
            int measuredWidth3 = this.f2149b.getMeasuredWidth() + s(this.f2149b);
            measuredHeight = this.f2149b.getMeasuredHeight() + t(this.f2149b);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f2149b.getMeasuredState());
            iMax2 = measuredWidth3;
        } else {
            measuredHeight = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (O(this.f2150c)) {
            iMax2 = Math.max(iMax2, E(this.f2150c, i2, iMax4 + i7, i3, measuredHeight + i6, iArr));
            measuredHeight += this.f2150c.getMeasuredHeight() + t(this.f2150c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f2150c.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax4 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i2, (-16777216) & iCombineMeasuredStates2), N() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i3, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.a());
        ActionMenuView actionMenuView = this.f2148a;
        androidx.appcompat.view.menu.e eVarL = actionMenuView != null ? actionMenuView.L() : null;
        int i2 = iVar.f2182c;
        if (i2 != 0 && this.f2140L != null && eVarL != null && (menuItemFindItem = eVarL.findItem(i2)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (iVar.f2183d) {
            H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        h();
        this.f2167t.f(i2 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        i iVar = new i(super.onSaveInstanceState());
        f fVar = this.f2140L;
        if (fVar != null && (gVar = fVar.f2179b) != null) {
            iVar.f2182c = gVar.getItemId();
        }
        iVar.f2183d = B();
        return iVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2130B = false;
        }
        if (!this.f2130B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f2130B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2130B = false;
        }
        return true;
    }

    public void setBackInvokedCallbackEnabled(boolean z2) {
        if (this.f2146R != z2) {
            this.f2146R = z2;
            Q();
        }
    }

    public void setCollapseContentDescription(int i2) {
        setCollapseContentDescription(i2 != 0 ? getContext().getText(i2) : null);
    }

    public void setCollapseIcon(int i2) {
        setCollapseIcon(AbstractC0200a.b(getContext(), i2));
    }

    public void setCollapsible(boolean z2) {
        this.f2143O = z2;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i2) {
        if (i2 < 0) {
            i2 = Integer.MIN_VALUE;
        }
        if (i2 != this.f2169v) {
            this.f2169v = i2;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i2) {
        if (i2 < 0) {
            i2 = Integer.MIN_VALUE;
        }
        if (i2 != this.f2168u) {
            this.f2168u = i2;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i2) {
        setLogo(AbstractC0200a.b(getContext(), i2));
    }

    public void setLogoDescription(int i2) {
        setLogoDescription(getContext().getText(i2));
    }

    public void setNavigationContentDescription(int i2) {
        setNavigationContentDescription(i2 != 0 ? getContext().getText(i2) : null);
    }

    public void setNavigationIcon(int i2) {
        setNavigationIcon(AbstractC0200a.b(getContext(), i2));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f2151d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f2148a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i2) {
        if (this.f2158k != i2) {
            this.f2158k = i2;
            if (i2 == 0) {
                this.f2157j = getContext();
            } else {
                this.f2157j = new ContextThemeWrapper(getContext(), i2);
            }
        }
    }

    public void setSubtitle(int i2) {
        setSubtitle(getContext().getText(i2));
    }

    public void setSubtitleTextColor(int i2) {
        setSubtitleTextColor(ColorStateList.valueOf(i2));
    }

    public void setTitle(int i2) {
        setTitle(getContext().getText(i2));
    }

    public void setTitleMarginBottom(int i2) {
        this.f2166s = i2;
        requestLayout();
    }

    public void setTitleMarginEnd(int i2) {
        this.f2164q = i2;
        requestLayout();
    }

    public void setTitleMarginStart(int i2) {
        this.f2163p = i2;
        requestLayout();
    }

    public void setTitleMarginTop(int i2) {
        this.f2165r = i2;
        requestLayout();
    }

    public void setTitleTextColor(int i2) {
        setTitleTextColor(ColorStateList.valueOf(i2));
    }

    public boolean v() {
        f fVar = this.f2140L;
        return (fVar == null || fVar.f2179b == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f2148a;
        return actionMenuView != null && actionMenuView.F();
    }

    public void x(int i2) {
        getMenuInflater().inflate(i2, getMenu());
    }

    public void y() {
        Iterator it = this.f2136H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        G();
    }

    public static class g extends a.C0021a {

        /* renamed from: b, reason: collision with root package name */
        int f2181b;

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2181b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i2, int i3) {
            super(i2, i3);
            this.f2181b = 0;
            this.f1382a = 8388627;
        }

        public g(g gVar) {
            super((a.C0021a) gVar);
            this.f2181b = 0;
            this.f2181b = gVar.f2181b;
        }

        public g(a.C0021a c0021a) {
            super(c0021a);
            this.f2181b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2181b = 0;
            a(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2181b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2170w = 8388627;
        this.f2132D = new ArrayList();
        this.f2133E = new ArrayList();
        this.f2134F = new int[2];
        this.f2135G = new C0092v(new Runnable() { // from class: androidx.appcompat.widget.b0
            @Override // java.lang.Runnable
            public final void run() {
                this.f2223a.y();
            }
        });
        this.f2136H = new ArrayList();
        this.f2137I = new a();
        this.f2147S = new b();
        Context context2 = getContext();
        int[] iArr = d.j.x2;
        Z zU = Z.u(context2, attributeSet, iArr, i2, 0);
        B.L.F(this, context, iArr, attributeSet, zU.q(), i2, 0);
        this.f2159l = zU.m(d.j.Z2, 0);
        this.f2160m = zU.m(d.j.Q2, 0);
        this.f2170w = zU.k(d.j.y2, this.f2170w);
        this.f2161n = zU.k(d.j.z2, 48);
        int iD = zU.d(d.j.T2, 0);
        int i3 = d.j.Y2;
        iD = zU.r(i3) ? zU.d(i3, iD) : iD;
        this.f2166s = iD;
        this.f2165r = iD;
        this.f2164q = iD;
        this.f2163p = iD;
        int iD2 = zU.d(d.j.W2, -1);
        if (iD2 >= 0) {
            this.f2163p = iD2;
        }
        int iD3 = zU.d(d.j.V2, -1);
        if (iD3 >= 0) {
            this.f2164q = iD3;
        }
        int iD4 = zU.d(d.j.X2, -1);
        if (iD4 >= 0) {
            this.f2165r = iD4;
        }
        int iD5 = zU.d(d.j.U2, -1);
        if (iD5 >= 0) {
            this.f2166s = iD5;
        }
        this.f2162o = zU.e(d.j.K2, -1);
        int iD6 = zU.d(d.j.G2, Integer.MIN_VALUE);
        int iD7 = zU.d(d.j.C2, Integer.MIN_VALUE);
        int iE = zU.e(d.j.E2, 0);
        int iE2 = zU.e(d.j.F2, 0);
        h();
        this.f2167t.e(iE, iE2);
        if (iD6 != Integer.MIN_VALUE || iD7 != Integer.MIN_VALUE) {
            this.f2167t.g(iD6, iD7);
        }
        this.f2168u = zU.d(d.j.H2, Integer.MIN_VALUE);
        this.f2169v = zU.d(d.j.D2, Integer.MIN_VALUE);
        this.f2153f = zU.f(d.j.B2);
        this.f2154g = zU.o(d.j.A2);
        CharSequence charSequenceO = zU.o(d.j.S2);
        if (!TextUtils.isEmpty(charSequenceO)) {
            setTitle(charSequenceO);
        }
        CharSequence charSequenceO2 = zU.o(d.j.P2);
        if (!TextUtils.isEmpty(charSequenceO2)) {
            setSubtitle(charSequenceO2);
        }
        this.f2157j = getContext();
        setPopupTheme(zU.m(d.j.O2, 0));
        Drawable drawableF = zU.f(d.j.N2);
        if (drawableF != null) {
            setNavigationIcon(drawableF);
        }
        CharSequence charSequenceO3 = zU.o(d.j.M2);
        if (!TextUtils.isEmpty(charSequenceO3)) {
            setNavigationContentDescription(charSequenceO3);
        }
        Drawable drawableF2 = zU.f(d.j.I2);
        if (drawableF2 != null) {
            setLogo(drawableF2);
        }
        CharSequence charSequenceO4 = zU.o(d.j.J2);
        if (!TextUtils.isEmpty(charSequenceO4)) {
            setLogoDescription(charSequenceO4);
        }
        int i4 = d.j.a3;
        if (zU.r(i4)) {
            setTitleTextColor(zU.c(i4));
        }
        int i5 = d.j.R2;
        if (zU.r(i5)) {
            setSubtitleTextColor(zU.c(i5));
        }
        int i6 = d.j.L2;
        if (zU.r(i6)) {
            x(zU.m(i6, 0));
        }
        zU.w();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f2155h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f2155h.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f2155h;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f2153f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!z(this.f2152e)) {
                c(this.f2152e, true);
            }
        } else {
            ImageView imageView = this.f2152e;
            if (imageView != null && z(imageView)) {
                removeView(this.f2152e);
                this.f2133E.remove(this.f2152e);
            }
        }
        ImageView imageView2 = this.f2152e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f2152e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f2151d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            e0.a(this.f2151d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!z(this.f2151d)) {
                c(this.f2151d, true);
            }
        } else {
            ImageButton imageButton = this.f2151d;
            if (imageButton != null && z(imageButton)) {
                removeView(this.f2151d);
                this.f2133E.remove(this.f2151d);
            }
        }
        ImageButton imageButton2 = this.f2151d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f2150c;
            if (textView != null && z(textView)) {
                removeView(this.f2150c);
                this.f2133E.remove(this.f2150c);
            }
        } else {
            if (this.f2150c == null) {
                Context context = getContext();
                D d2 = new D(context);
                this.f2150c = d2;
                d2.setSingleLine();
                this.f2150c.setEllipsize(TextUtils.TruncateAt.END);
                int i2 = this.f2160m;
                if (i2 != 0) {
                    this.f2150c.setTextAppearance(context, i2);
                }
                ColorStateList colorStateList = this.f2129A;
                if (colorStateList != null) {
                    this.f2150c.setTextColor(colorStateList);
                }
            }
            if (!z(this.f2150c)) {
                c(this.f2150c, true);
            }
        }
        TextView textView2 = this.f2150c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f2172y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f2129A = colorStateList;
        TextView textView = this.f2150c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f2149b;
            if (textView != null && z(textView)) {
                removeView(this.f2149b);
                this.f2133E.remove(this.f2149b);
            }
        } else {
            if (this.f2149b == null) {
                Context context = getContext();
                D d2 = new D(context);
                this.f2149b = d2;
                d2.setSingleLine();
                this.f2149b.setEllipsize(TextUtils.TruncateAt.END);
                int i2 = this.f2159l;
                if (i2 != 0) {
                    this.f2149b.setTextAppearance(context, i2);
                }
                ColorStateList colorStateList = this.f2173z;
                if (colorStateList != null) {
                    this.f2149b.setTextColor(colorStateList);
                }
            }
            if (!z(this.f2149b)) {
                c(this.f2149b, true);
            }
        }
        TextView textView2 = this.f2149b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f2171x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f2173z = colorStateList;
        TextView textView = this.f2149b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static class i extends F.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        int f2182c;

        /* renamed from: d, reason: collision with root package name */
        boolean f2183d;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i2) {
                return new i[i2];
            }
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2182c = parcel.readInt();
            this.f2183d = parcel.readInt() != 0;
        }

        @Override // F.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f2182c);
            parcel.writeInt(this.f2183d ? 1 : 0);
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
