package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import h.InterfaceC0231e;

/* loaded from: classes.dex */
public abstract class N implements InterfaceC0231e {

    /* renamed from: A, reason: collision with root package name */
    private Runnable f2062A;

    /* renamed from: B, reason: collision with root package name */
    final Handler f2063B;

    /* renamed from: C, reason: collision with root package name */
    private final Rect f2064C;

    /* renamed from: D, reason: collision with root package name */
    private Rect f2065D;

    /* renamed from: E, reason: collision with root package name */
    private boolean f2066E;

    /* renamed from: F, reason: collision with root package name */
    PopupWindow f2067F;

    /* renamed from: a, reason: collision with root package name */
    private Context f2068a;

    /* renamed from: b, reason: collision with root package name */
    private ListAdapter f2069b;

    /* renamed from: c, reason: collision with root package name */
    J f2070c;

    /* renamed from: d, reason: collision with root package name */
    private int f2071d;

    /* renamed from: e, reason: collision with root package name */
    private int f2072e;

    /* renamed from: f, reason: collision with root package name */
    private int f2073f;

    /* renamed from: g, reason: collision with root package name */
    private int f2074g;

    /* renamed from: h, reason: collision with root package name */
    private int f2075h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f2076i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f2077j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f2078k;

    /* renamed from: l, reason: collision with root package name */
    private int f2079l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f2080m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f2081n;

    /* renamed from: o, reason: collision with root package name */
    int f2082o;

    /* renamed from: p, reason: collision with root package name */
    private View f2083p;

    /* renamed from: q, reason: collision with root package name */
    private int f2084q;

    /* renamed from: r, reason: collision with root package name */
    private DataSetObserver f2085r;

    /* renamed from: s, reason: collision with root package name */
    private View f2086s;

    /* renamed from: t, reason: collision with root package name */
    private Drawable f2087t;

    /* renamed from: u, reason: collision with root package name */
    private AdapterView.OnItemClickListener f2088u;

    /* renamed from: v, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f2089v;

    /* renamed from: w, reason: collision with root package name */
    final i f2090w;

    /* renamed from: x, reason: collision with root package name */
    private final h f2091x;

    /* renamed from: y, reason: collision with root package name */
    private final g f2092y;

    /* renamed from: z, reason: collision with root package name */
    private final e f2093z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewT = N.this.t();
            if (viewT == null || viewT.getWindowToken() == null) {
                return;
            }
            N.this.f();
        }
    }

    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i2, long j2) {
            J j3;
            if (i2 == -1 || (j3 = N.this.f2070c) == null) {
                return;
            }
            j3.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    static class c {
        static int a(PopupWindow popupWindow, View view, int i2, boolean z2) {
            return popupWindow.getMaxAvailableHeight(view, i2, z2);
        }
    }

    static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z2) {
            popupWindow.setIsClippedToScreen(z2);
        }
    }

    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            N.this.r();
        }
    }

    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (N.this.b()) {
                N.this.f();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            N.this.dismiss();
        }
    }

    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i2, int i3, int i4) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i2) {
            if (i2 != 1 || N.this.w() || N.this.f2067F.getContentView() == null) {
                return;
            }
            N n2 = N.this;
            n2.f2063B.removeCallbacks(n2.f2090w);
            N.this.f2090w.run();
        }
    }

    private class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x2 = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = N.this.f2067F) != null && popupWindow.isShowing() && x2 >= 0 && x2 < N.this.f2067F.getWidth() && y2 >= 0 && y2 < N.this.f2067F.getHeight()) {
                N n2 = N.this;
                n2.f2063B.postDelayed(n2.f2090w, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            N n3 = N.this;
            n3.f2063B.removeCallbacks(n3.f2090w);
            return false;
        }
    }

    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            J j2 = N.this.f2070c;
            if (j2 == null || !j2.isAttachedToWindow() || N.this.f2070c.getCount() <= N.this.f2070c.getChildCount()) {
                return;
            }
            int childCount = N.this.f2070c.getChildCount();
            N n2 = N.this;
            if (childCount <= n2.f2082o) {
                n2.f2067F.setInputMethodMode(2);
                N.this.f();
            }
        }
    }

    public N(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0);
    }

    private void J(boolean z2) {
        d.b(this.f2067F, z2);
    }

    private int q() {
        int measuredHeight;
        int i2;
        int iMakeMeasureSpec;
        int i3;
        if (this.f2070c == null) {
            Context context = this.f2068a;
            this.f2062A = new a();
            J jS = s(context, !this.f2066E);
            this.f2070c = jS;
            Drawable drawable = this.f2087t;
            if (drawable != null) {
                jS.setSelector(drawable);
            }
            this.f2070c.setAdapter(this.f2069b);
            this.f2070c.setOnItemClickListener(this.f2088u);
            this.f2070c.setFocusable(true);
            this.f2070c.setFocusableInTouchMode(true);
            this.f2070c.setOnItemSelectedListener(new b());
            this.f2070c.setOnScrollListener(this.f2092y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f2089v;
            if (onItemSelectedListener != null) {
                this.f2070c.setOnItemSelectedListener(onItemSelectedListener);
            }
            View view = this.f2070c;
            View view2 = this.f2083p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i4 = this.f2084q;
                if (i4 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(view, layoutParams);
                } else if (i4 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f2084q);
                } else {
                    linearLayout.addView(view, layoutParams);
                    linearLayout.addView(view2);
                }
                int i5 = this.f2072e;
                if (i5 >= 0) {
                    i3 = Integer.MIN_VALUE;
                } else {
                    i5 = 0;
                    i3 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i5, i3), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
            }
            this.f2067F.setContentView(view);
        } else {
            View view3 = this.f2083p;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f2067F.getBackground();
        if (background != null) {
            background.getPadding(this.f2064C);
            Rect rect = this.f2064C;
            int i6 = rect.top;
            i2 = rect.bottom + i6;
            if (!this.f2076i) {
                this.f2074g = -i6;
            }
        } else {
            this.f2064C.setEmpty();
            i2 = 0;
        }
        int iU = u(t(), this.f2074g, this.f2067F.getInputMethodMode() == 2);
        if (this.f2080m || this.f2071d == -1) {
            return iU + i2;
        }
        int i7 = this.f2072e;
        if (i7 == -2) {
            int i8 = this.f2068a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f2064C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i7 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
        } else {
            int i9 = this.f2068a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f2064C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9 - (rect3.left + rect3.right), 1073741824);
        }
        int iD = this.f2070c.d(iMakeMeasureSpec, 0, -1, iU - measuredHeight, -1);
        if (iD > 0) {
            measuredHeight += i2 + this.f2070c.getPaddingTop() + this.f2070c.getPaddingBottom();
        }
        return iD + measuredHeight;
    }

    private int u(View view, int i2, boolean z2) {
        return c.a(this.f2067F, view, i2, z2);
    }

    private void y() {
        View view = this.f2083p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f2083p);
            }
        }
    }

    public void A(int i2) {
        this.f2067F.setAnimationStyle(i2);
    }

    public void B(int i2) {
        Drawable background = this.f2067F.getBackground();
        if (background == null) {
            M(i2);
            return;
        }
        background.getPadding(this.f2064C);
        Rect rect = this.f2064C;
        this.f2072e = rect.left + rect.right + i2;
    }

    public void C(int i2) {
        this.f2079l = i2;
    }

    public void D(Rect rect) {
        this.f2065D = rect != null ? new Rect(rect) : null;
    }

    public void E(int i2) {
        this.f2067F.setInputMethodMode(i2);
    }

    public void F(boolean z2) {
        this.f2066E = z2;
        this.f2067F.setFocusable(z2);
    }

    public void G(PopupWindow.OnDismissListener onDismissListener) {
        this.f2067F.setOnDismissListener(onDismissListener);
    }

    public void H(AdapterView.OnItemClickListener onItemClickListener) {
        this.f2088u = onItemClickListener;
    }

    public void I(boolean z2) {
        this.f2078k = true;
        this.f2077j = z2;
    }

    public void K(int i2) {
        this.f2084q = i2;
    }

    public void L(int i2) {
        J j2 = this.f2070c;
        if (!b() || j2 == null) {
            return;
        }
        j2.setListSelectionHidden(false);
        j2.setSelection(i2);
        if (j2.getChoiceMode() != 0) {
            j2.setItemChecked(i2, true);
        }
    }

    public void M(int i2) {
        this.f2072e = i2;
    }

    @Override // h.InterfaceC0231e
    public boolean b() {
        return this.f2067F.isShowing();
    }

    public void c(int i2) {
        this.f2073f = i2;
    }

    public int d() {
        return this.f2073f;
    }

    @Override // h.InterfaceC0231e
    public void dismiss() {
        this.f2067F.dismiss();
        y();
        this.f2067F.setContentView(null);
        this.f2070c = null;
        this.f2063B.removeCallbacks(this.f2090w);
    }

    @Override // h.InterfaceC0231e
    public void f() {
        int iQ = q();
        boolean zW = w();
        androidx.core.widget.g.b(this.f2067F, this.f2075h);
        if (this.f2067F.isShowing()) {
            if (t().isAttachedToWindow()) {
                int width = this.f2072e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = t().getWidth();
                }
                int i2 = this.f2071d;
                if (i2 == -1) {
                    if (!zW) {
                        iQ = -1;
                    }
                    if (zW) {
                        this.f2067F.setWidth(this.f2072e == -1 ? -1 : 0);
                        this.f2067F.setHeight(0);
                    } else {
                        this.f2067F.setWidth(this.f2072e == -1 ? -1 : 0);
                        this.f2067F.setHeight(-1);
                    }
                } else if (i2 != -2) {
                    iQ = i2;
                }
                this.f2067F.setOutsideTouchable((this.f2081n || this.f2080m) ? false : true);
                this.f2067F.update(t(), this.f2073f, this.f2074g, width < 0 ? -1 : width, iQ < 0 ? -1 : iQ);
                return;
            }
            return;
        }
        int width2 = this.f2072e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = t().getWidth();
        }
        int i3 = this.f2071d;
        if (i3 == -1) {
            iQ = -1;
        } else if (i3 != -2) {
            iQ = i3;
        }
        this.f2067F.setWidth(width2);
        this.f2067F.setHeight(iQ);
        J(true);
        this.f2067F.setOutsideTouchable((this.f2081n || this.f2080m) ? false : true);
        this.f2067F.setTouchInterceptor(this.f2091x);
        if (this.f2078k) {
            androidx.core.widget.g.a(this.f2067F, this.f2077j);
        }
        d.a(this.f2067F, this.f2065D);
        androidx.core.widget.g.c(this.f2067F, t(), this.f2073f, this.f2074g, this.f2079l);
        this.f2070c.setSelection(-1);
        if (!this.f2066E || this.f2070c.isInTouchMode()) {
            r();
        }
        if (this.f2066E) {
            return;
        }
        this.f2063B.post(this.f2093z);
    }

    public int g() {
        if (this.f2076i) {
            return this.f2074g;
        }
        return 0;
    }

    public Drawable i() {
        return this.f2067F.getBackground();
    }

    @Override // h.InterfaceC0231e
    public ListView k() {
        return this.f2070c;
    }

    public void m(Drawable drawable) {
        this.f2067F.setBackgroundDrawable(drawable);
    }

    public void n(int i2) {
        this.f2074g = i2;
        this.f2076i = true;
    }

    public void o(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f2085r;
        if (dataSetObserver == null) {
            this.f2085r = new f();
        } else {
            ListAdapter listAdapter2 = this.f2069b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f2069b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f2085r);
        }
        J j2 = this.f2070c;
        if (j2 != null) {
            j2.setAdapter(this.f2069b);
        }
    }

    public void r() {
        J j2 = this.f2070c;
        if (j2 != null) {
            j2.setListSelectionHidden(true);
            j2.requestLayout();
        }
    }

    J s(Context context, boolean z2) {
        return new J(context, z2);
    }

    public View t() {
        return this.f2086s;
    }

    public int v() {
        return this.f2072e;
    }

    public boolean w() {
        return this.f2067F.getInputMethodMode() == 2;
    }

    public boolean x() {
        return this.f2066E;
    }

    public void z(View view) {
        this.f2086s = view;
    }

    public N(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.f2071d = -2;
        this.f2072e = -2;
        this.f2075h = 1002;
        this.f2079l = 0;
        this.f2080m = false;
        this.f2081n = false;
        this.f2082o = Integer.MAX_VALUE;
        this.f2084q = 0;
        this.f2090w = new i();
        this.f2091x = new h();
        this.f2092y = new g();
        this.f2093z = new e();
        this.f2064C = new Rect();
        this.f2068a = context;
        this.f2063B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.j.l1, i2, i3);
        this.f2073f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(d.j.m1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(d.j.n1, 0);
        this.f2074g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f2076i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C0131t c0131t = new C0131t(context, attributeSet, i2, i3);
        this.f2067F = c0131t;
        c0131t.setInputMethodMode(1);
    }
}
