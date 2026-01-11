package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import d.AbstractC0189a;

/* loaded from: classes.dex */
public class ActionBarContextView extends AbstractC0113a {

    /* renamed from: i, reason: collision with root package name */
    private CharSequence f1880i;

    /* renamed from: j, reason: collision with root package name */
    private CharSequence f1881j;

    /* renamed from: k, reason: collision with root package name */
    private View f1882k;

    /* renamed from: l, reason: collision with root package name */
    private View f1883l;

    /* renamed from: m, reason: collision with root package name */
    private View f1884m;

    /* renamed from: n, reason: collision with root package name */
    private LinearLayout f1885n;

    /* renamed from: o, reason: collision with root package name */
    private TextView f1886o;

    /* renamed from: p, reason: collision with root package name */
    private TextView f1887p;

    /* renamed from: q, reason: collision with root package name */
    private int f1888q;

    /* renamed from: r, reason: collision with root package name */
    private int f1889r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f1890s;

    /* renamed from: t, reason: collision with root package name */
    private int f1891t;

    class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f1892a;

        a(androidx.appcompat.view.b bVar) {
            this.f1892a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f1892a.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    private void i() {
        if (this.f1885n == null) {
            LayoutInflater.from(getContext()).inflate(d.g.f4572a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f1885n = linearLayout;
            this.f1886o = (TextView) linearLayout.findViewById(d.f.f4550e);
            this.f1887p = (TextView) this.f1885n.findViewById(d.f.f4549d);
            if (this.f1888q != 0) {
                this.f1886o.setTextAppearance(getContext(), this.f1888q);
            }
            if (this.f1889r != 0) {
                this.f1887p.setTextAppearance(getContext(), this.f1889r);
            }
        }
        this.f1886o.setText(this.f1880i);
        this.f1887p.setText(this.f1881j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f1880i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f1881j);
        this.f1887p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f1885n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f1885n.getParent() == null) {
            addView(this.f1885n);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0113a
    public /* bridge */ /* synthetic */ B.V f(int i2, long j2) {
        return super.f(i2, j2);
    }

    public void g() {
        if (this.f1882k == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbstractC0113a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC0113a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f1881j;
    }

    public CharSequence getTitle() {
        return this.f1880i;
    }

    public void h(androidx.appcompat.view.b bVar) {
        View view = this.f1882k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f1891t, (ViewGroup) this, false);
            this.f1882k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f1882k);
        }
        View viewFindViewById = this.f1882k.findViewById(d.f.f4554i);
        this.f1883l = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) bVar.e();
        C0115c c0115c = this.f2213d;
        if (c0115c != null) {
            c0115c.y();
        }
        C0115c c0115c2 = new C0115c(getContext());
        this.f2213d = c0115c2;
        c0115c2.J(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        eVar.c(this.f2213d, this.f2211b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f2213d.o(this);
        this.f2212c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f2212c, layoutParams);
    }

    public boolean j() {
        return this.f1890s;
    }

    public void k() {
        removeAllViews();
        this.f1884m = null;
        this.f2212c = null;
        this.f2213d = null;
        View view = this.f1883l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        C0115c c0115c = this.f2213d;
        if (c0115c != null) {
            return c0115c.K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0115c c0115c = this.f2213d;
        if (c0115c != null) {
            c0115c.B();
            this.f2213d.C();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0113a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        boolean zB = g0.b(this);
        int paddingRight = zB ? (i4 - i2) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i5 - i3) - getPaddingTop()) - getPaddingBottom();
        View view = this.f1882k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1882k.getLayoutParams();
            int i6 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i7 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iD = AbstractC0113a.d(paddingRight, i6, zB);
            paddingRight = AbstractC0113a.d(iD + e(this.f1882k, iD, paddingTop, paddingTop2, zB), i7, zB);
        }
        int iE = paddingRight;
        LinearLayout linearLayout = this.f1885n;
        if (linearLayout != null && this.f1884m == null && linearLayout.getVisibility() != 8) {
            iE += e(this.f1885n, iE, paddingTop, paddingTop2, zB);
        }
        int i8 = iE;
        View view2 = this.f1884m;
        if (view2 != null) {
            e(view2, i8, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i4 - i2) - getPaddingRight();
        ActionMenuView actionMenuView = this.f2212c;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i3) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i2);
        int size2 = this.f2214e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i3);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f1882k;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1882k.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f2212c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f2212c, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f1885n;
        if (linearLayout != null && this.f1884m == null) {
            if (this.f1890s) {
                this.f1885n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f1885n.getMeasuredWidth();
                boolean z2 = measuredWidth <= paddingLeft;
                if (z2) {
                    paddingLeft -= measuredWidth;
                }
                this.f1885n.setVisibility(z2 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f1884m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i4 = layoutParams.width;
            int i5 = i4 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i4 >= 0) {
                paddingLeft = Math.min(i4, paddingLeft);
            }
            int i6 = layoutParams.height;
            int i7 = i6 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i6 >= 0) {
                iMin = Math.min(i6, iMin);
            }
            this.f1884m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i5), View.MeasureSpec.makeMeasureSpec(iMin, i7));
        }
        if (this.f2214e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            int measuredHeight = getChildAt(i9).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i8) {
                i8 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i8);
    }

    @Override // androidx.appcompat.widget.AbstractC0113a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC0113a
    public void setContentHeight(int i2) {
        this.f2214e = i2;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f1884m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f1884m = view;
        if (view != null && (linearLayout = this.f1885n) != null) {
            removeView(linearLayout);
            this.f1885n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f1881j = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f1880i = charSequence;
        i();
        B.L.I(this, charSequence);
    }

    public void setTitleOptional(boolean z2) {
        if (z2 != this.f1890s) {
            requestLayout();
        }
        this.f1890s = z2;
    }

    @Override // androidx.appcompat.widget.AbstractC0113a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i2) {
        super.setVisibility(i2);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0189a.f4462g);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Z zU = Z.u(context, attributeSet, d.j.f4711y, i2, 0);
        setBackground(zU.f(d.j.f4713z));
        this.f1888q = zU.m(d.j.f4609D, 0);
        this.f1889r = zU.m(d.j.f4607C, 0);
        this.f2214e = zU.l(d.j.f4605B, 0);
        this.f1891t = zU.m(d.j.f4603A, d.g.f4575d);
        zU.w();
    }
}
