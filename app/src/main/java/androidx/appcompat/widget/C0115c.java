package androidx.appcompat.widget;

import B.AbstractC0073b;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import d.AbstractC0189a;
import h.InterfaceC0231e;
import java.util.ArrayList;
import u.AbstractC0649a;

/* renamed from: androidx.appcompat.widget.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0115c extends androidx.appcompat.view.menu.a implements AbstractC0073b.a {

    /* renamed from: A, reason: collision with root package name */
    RunnableC0025c f2224A;

    /* renamed from: B, reason: collision with root package name */
    private b f2225B;

    /* renamed from: C, reason: collision with root package name */
    final f f2226C;

    /* renamed from: D, reason: collision with root package name */
    int f2227D;

    /* renamed from: k, reason: collision with root package name */
    d f2228k;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f2229l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f2230m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f2231n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f2232o;

    /* renamed from: p, reason: collision with root package name */
    private int f2233p;

    /* renamed from: q, reason: collision with root package name */
    private int f2234q;

    /* renamed from: r, reason: collision with root package name */
    private int f2235r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f2236s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f2237t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f2238u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f2239v;

    /* renamed from: w, reason: collision with root package name */
    private int f2240w;

    /* renamed from: x, reason: collision with root package name */
    private final SparseBooleanArray f2241x;

    /* renamed from: y, reason: collision with root package name */
    e f2242y;

    /* renamed from: z, reason: collision with root package name */
    a f2243z;

    /* renamed from: androidx.appcompat.widget.c$a */
    private class a extends androidx.appcompat.view.menu.i {
        public a(Context context, androidx.appcompat.view.menu.m mVar, View view) {
            super(context, mVar, view, false, AbstractC0189a.f4464i);
            if (!((androidx.appcompat.view.menu.g) mVar.getItem()).l()) {
                View view2 = C0115c.this.f2228k;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.a) C0115c.this).f1683i : view2);
            }
            j(C0115c.this.f2226C);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            C0115c c0115c = C0115c.this;
            c0115c.f2243z = null;
            c0115c.f2227D = 0;
            super.e();
        }
    }

    /* renamed from: androidx.appcompat.widget.c$b */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public InterfaceC0231e a() {
            a aVar = C0115c.this.f2243z;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    private class RunnableC0025c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private e f2246a;

        public RunnableC0025c(e eVar) {
            this.f2246a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.a) C0115c.this).f1677c != null) {
                ((androidx.appcompat.view.menu.a) C0115c.this).f1677c.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.a) C0115c.this).f1683i;
            if (view != null && view.getWindowToken() != null && this.f2246a.m()) {
                C0115c.this.f2242y = this.f2246a;
            }
            C0115c.this.f2224A = null;
        }
    }

    /* renamed from: androidx.appcompat.widget.c$d */
    private class d extends r implements ActionMenuView.a {

        /* renamed from: androidx.appcompat.widget.c$d$a */
        class a extends L {

            /* renamed from: j, reason: collision with root package name */
            final /* synthetic */ C0115c f2249j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, C0115c c0115c) {
                super(view);
                this.f2249j = c0115c;
            }

            @Override // androidx.appcompat.widget.L
            public InterfaceC0231e b() {
                e eVar = C0115c.this.f2242y;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.L
            public boolean c() {
                C0115c.this.K();
                return true;
            }

            @Override // androidx.appcompat.widget.L
            public boolean d() {
                C0115c c0115c = C0115c.this;
                if (c0115c.f2224A != null) {
                    return false;
                }
                c0115c.B();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, AbstractC0189a.f4463h);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            e0.a(this, getContentDescription());
            setOnTouchListener(new a(this, C0115c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            C0115c.this.K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i2, int i3, int i4, int i5) {
            boolean frame = super.setFrame(i2, i3, i4, i5);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                AbstractC0649a.d(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* renamed from: androidx.appcompat.widget.c$e */
    private class e extends androidx.appcompat.view.menu.i {
        public e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z2) {
            super(context, eVar, view, z2, AbstractC0189a.f4464i);
            h(8388613);
            j(C0115c.this.f2226C);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            if (((androidx.appcompat.view.menu.a) C0115c.this).f1677c != null) {
                ((androidx.appcompat.view.menu.a) C0115c.this).f1677c.close();
            }
            C0115c.this.f2242y = null;
            super.e();
        }
    }

    /* renamed from: androidx.appcompat.widget.c$f */
    private class f implements j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z2) {
            if (eVar instanceof androidx.appcompat.view.menu.m) {
                eVar.D().e(false);
            }
            j.a aVarM = C0115c.this.m();
            if (aVarM != null) {
                aVarM.a(eVar, z2);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            if (eVar == ((androidx.appcompat.view.menu.a) C0115c.this).f1677c) {
                return false;
            }
            C0115c.this.f2227D = ((androidx.appcompat.view.menu.m) eVar).getItem().getItemId();
            j.a aVarM = C0115c.this.m();
            if (aVarM != null) {
                return aVarM.b(eVar);
            }
            return false;
        }
    }

    public C0115c(Context context) {
        super(context, d.g.f4574c, d.g.f4573b);
        this.f2241x = new SparseBooleanArray();
        this.f2226C = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f1683i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof k.a) && ((k.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable A() {
        d dVar = this.f2228k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f2230m) {
            return this.f2229l;
        }
        return null;
    }

    public boolean B() {
        Object obj;
        RunnableC0025c runnableC0025c = this.f2224A;
        if (runnableC0025c != null && (obj = this.f1683i) != null) {
            ((View) obj).removeCallbacks(runnableC0025c);
            this.f2224A = null;
            return true;
        }
        e eVar = this.f2242y;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    public boolean C() {
        a aVar = this.f2243z;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean D() {
        return this.f2224A != null || E();
    }

    public boolean E() {
        e eVar = this.f2242y;
        return eVar != null && eVar.d();
    }

    public void F(Configuration configuration) {
        if (!this.f2236s) {
            this.f2235r = androidx.appcompat.view.a.b(this.f1676b).d();
        }
        androidx.appcompat.view.menu.e eVar = this.f1677c;
        if (eVar != null) {
            eVar.L(true);
        }
    }

    public void G(boolean z2) {
        this.f2239v = z2;
    }

    public void H(ActionMenuView actionMenuView) {
        this.f1683i = actionMenuView;
        actionMenuView.b(this.f1677c);
    }

    public void I(Drawable drawable) {
        d dVar = this.f2228k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f2230m = true;
            this.f2229l = drawable;
        }
    }

    public void J(boolean z2) {
        this.f2231n = z2;
        this.f2232o = true;
    }

    public boolean K() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.f2231n || E() || (eVar = this.f1677c) == null || this.f1683i == null || this.f2224A != null || eVar.z().isEmpty()) {
            return false;
        }
        RunnableC0025c runnableC0025c = new RunnableC0025c(new e(this.f1676b, this.f1677c, this.f2228k, true));
        this.f2224A = runnableC0025c;
        ((View) this.f1683i).post(runnableC0025c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void a(androidx.appcompat.view.menu.e eVar, boolean z2) {
        y();
        super.a(eVar, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        ArrayList arrayListE;
        int size;
        int i2;
        int iJ;
        boolean z2;
        int i3;
        C0115c c0115c = this;
        androidx.appcompat.view.menu.e eVar = c0115c.f1677c;
        View view = null;
        ?? r3 = 0;
        if (eVar != null) {
            arrayListE = eVar.E();
            size = arrayListE.size();
        } else {
            arrayListE = null;
            size = 0;
        }
        int i4 = c0115c.f2235r;
        int i5 = c0115c.f2234q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c0115c.f1683i;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) arrayListE.get(i8);
            if (gVar.o()) {
                i6++;
            } else if (gVar.n()) {
                i7++;
            } else {
                z3 = true;
            }
            if (c0115c.f2239v && gVar.isActionViewExpanded()) {
                i4 = 0;
            }
        }
        if (c0115c.f2231n && (z3 || i7 + i6 > i4)) {
            i4--;
        }
        int i9 = i4 - i6;
        SparseBooleanArray sparseBooleanArray = c0115c.f2241x;
        sparseBooleanArray.clear();
        if (c0115c.f2237t) {
            int i10 = c0115c.f2240w;
            iJ = i5 / i10;
            i2 = i10 + ((i5 % i10) / iJ);
        } else {
            i2 = 0;
            iJ = 0;
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            androidx.appcompat.view.menu.g gVar2 = (androidx.appcompat.view.menu.g) arrayListE.get(i11);
            if (gVar2.o()) {
                View viewN = c0115c.n(gVar2, view, viewGroup);
                if (c0115c.f2237t) {
                    iJ -= ActionMenuView.J(viewN, i2, iJ, iMakeMeasureSpec, r3);
                } else {
                    viewN.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewN.getMeasuredWidth();
                i5 -= measuredWidth;
                if (i12 == 0) {
                    i12 = measuredWidth;
                }
                int groupId = gVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                gVar2.u(true);
                z2 = r3;
                i3 = size;
            } else if (gVar2.n()) {
                int groupId2 = gVar2.getGroupId();
                boolean z4 = sparseBooleanArray.get(groupId2);
                boolean z5 = (i9 > 0 || z4) && i5 > 0 && (!c0115c.f2237t || iJ > 0);
                boolean z6 = z5;
                i3 = size;
                if (z5) {
                    View viewN2 = c0115c.n(gVar2, null, viewGroup);
                    if (c0115c.f2237t) {
                        int iJ2 = ActionMenuView.J(viewN2, i2, iJ, iMakeMeasureSpec, 0);
                        iJ -= iJ2;
                        if (iJ2 == 0) {
                            z6 = false;
                        }
                    } else {
                        viewN2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z7 = z6;
                    int measuredWidth2 = viewN2.getMeasuredWidth();
                    i5 -= measuredWidth2;
                    if (i12 == 0) {
                        i12 = measuredWidth2;
                    }
                    z5 = z7 & (!c0115c.f2237t ? i5 + i12 <= 0 : i5 < 0);
                }
                if (z5 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z4) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i13 = 0; i13 < i11; i13++) {
                        androidx.appcompat.view.menu.g gVar3 = (androidx.appcompat.view.menu.g) arrayListE.get(i13);
                        if (gVar3.getGroupId() == groupId2) {
                            if (gVar3.l()) {
                                i9++;
                            }
                            gVar3.u(false);
                        }
                    }
                }
                if (z5) {
                    i9--;
                }
                gVar2.u(z5);
                z2 = false;
            } else {
                z2 = r3;
                i3 = size;
                gVar2.u(z2);
            }
            i11++;
            r3 = z2;
            size = i3;
            view = null;
            c0115c = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void d(Context context, androidx.appcompat.view.menu.e eVar) {
        super.d(context, eVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(context);
        if (!this.f2232o) {
            this.f2231n = aVarB.f();
        }
        if (!this.f2238u) {
            this.f2233p = aVarB.c();
        }
        if (!this.f2236s) {
            this.f2235r = aVarB.d();
        }
        int measuredWidth = this.f2233p;
        if (this.f2231n) {
            if (this.f2228k == null) {
                d dVar = new d(this.f1675a);
                this.f2228k = dVar;
                if (this.f2230m) {
                    dVar.setImageDrawable(this.f2229l);
                    this.f2229l = null;
                    this.f2230m = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f2228k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f2228k.getMeasuredWidth();
        } else {
            this.f2228k = null;
        }
        this.f2234q = measuredWidth;
        this.f2240w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.a
    public void f(androidx.appcompat.view.menu.g gVar, k.a aVar) {
        aVar.d(gVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f1683i);
        if (this.f2225B == null) {
            this.f2225B = new b();
        }
        actionMenuItemView.setPopupCallback(this.f2225B);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public boolean i(androidx.appcompat.view.menu.m mVar) {
        boolean z2 = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.m mVar2 = mVar;
        while (mVar2.f0() != this.f1677c) {
            mVar2 = (androidx.appcompat.view.menu.m) mVar2.f0();
        }
        View viewZ = z(mVar2.getItem());
        if (viewZ == null) {
            return false;
        }
        this.f2227D = mVar.getItem().getItemId();
        int size = mVar.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            MenuItem item = mVar.getItem(i2);
            if (item.isVisible() && item.getIcon() != null) {
                z2 = true;
                break;
            }
            i2++;
        }
        a aVar = new a(this.f1676b, mVar, viewZ);
        this.f2243z = aVar;
        aVar.g(z2);
        this.f2243z.k();
        super.i(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void j(boolean z2) {
        super.j(z2);
        ((View) this.f1683i).requestLayout();
        androidx.appcompat.view.menu.e eVar = this.f1677c;
        boolean z3 = false;
        if (eVar != null) {
            ArrayList arrayListS = eVar.s();
            int size = arrayListS.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0073b abstractC0073bA = ((androidx.appcompat.view.menu.g) arrayListS.get(i2)).a();
                if (abstractC0073bA != null) {
                    abstractC0073bA.h(this);
                }
            }
        }
        androidx.appcompat.view.menu.e eVar2 = this.f1677c;
        ArrayList arrayListZ = eVar2 != null ? eVar2.z() : null;
        if (this.f2231n && arrayListZ != null) {
            int size2 = arrayListZ.size();
            if (size2 == 1) {
                z3 = !((androidx.appcompat.view.menu.g) arrayListZ.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z3 = true;
            }
        }
        if (z3) {
            if (this.f2228k == null) {
                this.f2228k = new d(this.f1675a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f2228k.getParent();
            if (viewGroup != this.f1683i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f2228k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f1683i;
                actionMenuView.addView(this.f2228k, actionMenuView.D());
            }
        } else {
            d dVar = this.f2228k;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f1683i;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f2228k);
                }
            }
        }
        ((ActionMenuView) this.f1683i).setOverflowReserved(this.f2231n);
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean l(ViewGroup viewGroup, int i2) {
        if (viewGroup.getChildAt(i2) == this.f2228k) {
            return false;
        }
        return super.l(viewGroup, i2);
    }

    @Override // androidx.appcompat.view.menu.a
    public View n(androidx.appcompat.view.menu.g gVar, View view, ViewGroup viewGroup) {
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.j()) {
            actionView = super.n(gVar, view, viewGroup);
        }
        actionView.setVisibility(gVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a
    public androidx.appcompat.view.menu.k o(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.k kVar = this.f1683i;
        androidx.appcompat.view.menu.k kVarO = super.o(viewGroup);
        if (kVar != kVarO) {
            ((ActionMenuView) kVarO).setPresenter(this);
        }
        return kVarO;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean q(int i2, androidx.appcompat.view.menu.g gVar) {
        return gVar.l();
    }

    public boolean y() {
        return C() | B();
    }
}
