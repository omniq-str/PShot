package androidx.viewpager.widget;

import B.C0072a;
import B.D;
import B.L;
import B.Z;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import r.AbstractC0588a;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: f0, reason: collision with root package name */
    static final int[] f3411f0 = {R.attr.layout_gravity};

    /* renamed from: g0, reason: collision with root package name */
    private static final Comparator f3412g0 = new a();

    /* renamed from: h0, reason: collision with root package name */
    private static final Interpolator f3413h0 = new b();

    /* renamed from: i0, reason: collision with root package name */
    private static final l f3414i0 = new l();

    /* renamed from: A, reason: collision with root package name */
    private int f3415A;

    /* renamed from: B, reason: collision with root package name */
    private int f3416B;

    /* renamed from: C, reason: collision with root package name */
    private int f3417C;

    /* renamed from: D, reason: collision with root package name */
    private float f3418D;

    /* renamed from: E, reason: collision with root package name */
    private float f3419E;

    /* renamed from: F, reason: collision with root package name */
    private float f3420F;

    /* renamed from: G, reason: collision with root package name */
    private float f3421G;

    /* renamed from: H, reason: collision with root package name */
    private int f3422H;

    /* renamed from: I, reason: collision with root package name */
    private VelocityTracker f3423I;

    /* renamed from: J, reason: collision with root package name */
    private int f3424J;

    /* renamed from: K, reason: collision with root package name */
    private int f3425K;

    /* renamed from: L, reason: collision with root package name */
    private int f3426L;

    /* renamed from: M, reason: collision with root package name */
    private int f3427M;

    /* renamed from: N, reason: collision with root package name */
    private boolean f3428N;

    /* renamed from: O, reason: collision with root package name */
    private EdgeEffect f3429O;

    /* renamed from: P, reason: collision with root package name */
    private EdgeEffect f3430P;

    /* renamed from: Q, reason: collision with root package name */
    private boolean f3431Q;

    /* renamed from: R, reason: collision with root package name */
    private boolean f3432R;

    /* renamed from: S, reason: collision with root package name */
    private boolean f3433S;

    /* renamed from: T, reason: collision with root package name */
    private int f3434T;

    /* renamed from: U, reason: collision with root package name */
    private List f3435U;

    /* renamed from: V, reason: collision with root package name */
    private i f3436V;

    /* renamed from: W, reason: collision with root package name */
    private i f3437W;

    /* renamed from: a, reason: collision with root package name */
    private int f3438a;

    /* renamed from: a0, reason: collision with root package name */
    private List f3439a0;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f3440b;

    /* renamed from: b0, reason: collision with root package name */
    private int f3441b0;

    /* renamed from: c, reason: collision with root package name */
    private final f f3442c;

    /* renamed from: c0, reason: collision with root package name */
    private ArrayList f3443c0;

    /* renamed from: d, reason: collision with root package name */
    private final Rect f3444d;

    /* renamed from: d0, reason: collision with root package name */
    private final Runnable f3445d0;

    /* renamed from: e, reason: collision with root package name */
    androidx.viewpager.widget.a f3446e;

    /* renamed from: e0, reason: collision with root package name */
    private int f3447e0;

    /* renamed from: f, reason: collision with root package name */
    int f3448f;

    /* renamed from: g, reason: collision with root package name */
    private int f3449g;

    /* renamed from: h, reason: collision with root package name */
    private Parcelable f3450h;

    /* renamed from: i, reason: collision with root package name */
    private ClassLoader f3451i;

    /* renamed from: j, reason: collision with root package name */
    private Scroller f3452j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f3453k;

    /* renamed from: l, reason: collision with root package name */
    private j f3454l;

    /* renamed from: m, reason: collision with root package name */
    private int f3455m;

    /* renamed from: n, reason: collision with root package name */
    private Drawable f3456n;

    /* renamed from: o, reason: collision with root package name */
    private int f3457o;

    /* renamed from: p, reason: collision with root package name */
    private int f3458p;

    /* renamed from: q, reason: collision with root package name */
    private float f3459q;

    /* renamed from: r, reason: collision with root package name */
    private float f3460r;

    /* renamed from: s, reason: collision with root package name */
    private int f3461s;

    /* renamed from: t, reason: collision with root package name */
    private int f3462t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f3463u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f3464v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f3465w;

    /* renamed from: x, reason: collision with root package name */
    private int f3466x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f3467y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f3468z;

    static class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(f fVar, f fVar2) {
            return fVar.f3473b - fVar2.f3473b;
        }
    }

    static class b implements Interpolator {
        b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            float f3 = f2 - 1.0f;
            return (f3 * f3 * f3 * f3 * f3) + 1.0f;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            ViewPager.this.setScrollState(0);
            ViewPager.this.C();
        }
    }

    class d implements D {

        /* renamed from: a, reason: collision with root package name */
        private final Rect f3470a = new Rect();

        d() {
        }

        @Override // B.D
        public Z a(View view, Z z2) {
            Z zY = L.y(view, z2);
            if (zY.n()) {
                return zY;
            }
            Rect rect = this.f3470a;
            rect.left = zY.i();
            rect.top = zY.k();
            rect.right = zY.j();
            rect.bottom = zY.h();
            int childCount = ViewPager.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                Z zE = L.e(ViewPager.this.getChildAt(i2), zY);
                rect.left = Math.min(zE.i(), rect.left);
                rect.top = Math.min(zE.k(), rect.top);
                rect.right = Math.min(zE.j(), rect.right);
                rect.bottom = Math.min(zE.h(), rect.bottom);
            }
            return zY.o(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface e {
    }

    static class f {

        /* renamed from: a, reason: collision with root package name */
        Object f3472a;

        /* renamed from: b, reason: collision with root package name */
        int f3473b;

        /* renamed from: c, reason: collision with root package name */
        boolean f3474c;

        /* renamed from: d, reason: collision with root package name */
        float f3475d;

        /* renamed from: e, reason: collision with root package name */
        float f3476e;

        f() {
        }
    }

    class h extends C0072a {
        h() {
        }

        private boolean n() {
            androidx.viewpager.widget.a aVar = ViewPager.this.f3446e;
            return aVar != null && aVar.d() > 1;
        }

        @Override // B.C0072a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            androidx.viewpager.widget.a aVar;
            super.f(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(n());
            if (accessibilityEvent.getEventType() != 4096 || (aVar = ViewPager.this.f3446e) == null) {
                return;
            }
            accessibilityEvent.setItemCount(aVar.d());
            accessibilityEvent.setFromIndex(ViewPager.this.f3448f);
            accessibilityEvent.setToIndex(ViewPager.this.f3448f);
        }

        @Override // B.C0072a
        public void g(View view, C.h hVar) {
            super.g(view, hVar);
            hVar.Q(ViewPager.class.getName());
            hVar.U(n());
            if (ViewPager.this.canScrollHorizontally(1)) {
                hVar.a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                hVar.a(8192);
            }
        }

        @Override // B.C0072a
        public boolean j(View view, int i2, Bundle bundle) throws Resources.NotFoundException {
            if (super.j(view, i2, bundle)) {
                return true;
            }
            if (i2 == 4096) {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.f3448f + 1);
                return true;
            }
            if (i2 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.setCurrentItem(viewPager2.f3448f - 1);
            return true;
        }
    }

    public interface i {
        void a(int i2, float f2, int i3);

        void b(int i2);

        void c(int i2);
    }

    private class j extends DataSetObserver {
        j() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() throws Resources.NotFoundException {
            ViewPager.this.g();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() throws Resources.NotFoundException {
            ViewPager.this.g();
        }
    }

    public static class k extends F.a {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        int f3485c;

        /* renamed from: d, reason: collision with root package name */
        Parcelable f3486d;

        /* renamed from: e, reason: collision with root package name */
        ClassLoader f3487e;

        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public k createFromParcel(Parcel parcel) {
                return new k(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public k createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new k(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public k[] newArray(int i2) {
                return new k[i2];
            }
        }

        public k(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f3485c + "}";
        }

        @Override // F.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f3485c);
            parcel.writeParcelable(this.f3486d, i2);
        }

        k(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f3485c = parcel.readInt();
            this.f3486d = parcel.readParcelable(classLoader);
            this.f3487e = classLoader;
        }
    }

    static class l implements Comparator {
        l() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            g gVar = (g) view.getLayoutParams();
            g gVar2 = (g) view2.getLayoutParams();
            boolean z2 = gVar.f3477a;
            return z2 != gVar2.f3477a ? z2 ? 1 : -1 : gVar.f3481e - gVar2.f3481e;
        }
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3440b = new ArrayList();
        this.f3442c = new f();
        this.f3444d = new Rect();
        this.f3449g = -1;
        this.f3450h = null;
        this.f3451i = null;
        this.f3459q = -3.4028235E38f;
        this.f3460r = Float.MAX_VALUE;
        this.f3466x = 1;
        this.f3422H = -1;
        this.f3431Q = true;
        this.f3432R = false;
        this.f3445d0 = new c();
        this.f3447e0 = 0;
        t();
    }

    private boolean A(int i2) {
        if (this.f3440b.size() == 0) {
            if (this.f3431Q) {
                return false;
            }
            this.f3433S = false;
            w(0, 0.0f, 0);
            if (this.f3433S) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        f fVarR = r();
        int clientWidth = getClientWidth();
        int i3 = this.f3455m;
        int i4 = clientWidth + i3;
        float f2 = clientWidth;
        int i5 = fVarR.f3473b;
        float f3 = ((i2 / f2) - fVarR.f3476e) / (fVarR.f3475d + (i3 / f2));
        this.f3433S = false;
        w(i5, f3, (int) (i4 * f3));
        if (this.f3433S) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean B(float f2) {
        boolean z2;
        boolean z3;
        float f3 = this.f3418D - f2;
        this.f3418D = f2;
        float scrollX = getScrollX() + f3;
        float clientWidth = getClientWidth();
        float f4 = this.f3459q * clientWidth;
        float f5 = this.f3460r * clientWidth;
        boolean z4 = false;
        f fVar = (f) this.f3440b.get(0);
        ArrayList arrayList = this.f3440b;
        f fVar2 = (f) arrayList.get(arrayList.size() - 1);
        if (fVar.f3473b != 0) {
            f4 = fVar.f3476e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (fVar2.f3473b != this.f3446e.d() - 1) {
            f5 = fVar2.f3476e * clientWidth;
            z3 = false;
        } else {
            z3 = true;
        }
        if (scrollX < f4) {
            if (z2) {
                this.f3429O.onPull(Math.abs(f4 - scrollX) / clientWidth);
                z4 = true;
            }
            scrollX = f4;
        } else if (scrollX > f5) {
            if (z3) {
                this.f3430P.onPull(Math.abs(scrollX - f5) / clientWidth);
                z4 = true;
            }
            scrollX = f5;
        }
        int i2 = (int) scrollX;
        this.f3418D += scrollX - i2;
        scrollTo(i2, getScrollY());
        A(i2);
        return z4;
    }

    private void E(int i2, int i3, int i4, int i5) {
        if (i3 > 0 && !this.f3440b.isEmpty()) {
            if (!this.f3452j.isFinished()) {
                this.f3452j.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i3 - getPaddingLeft()) - getPaddingRight()) + i5)) * (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)), getScrollY());
                return;
            }
        }
        f fVarS = s(this.f3448f);
        int iMin = (int) ((fVarS != null ? Math.min(fVarS.f3476e, this.f3460r) : 0.0f) * ((i2 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            f(false);
            scrollTo(iMin, getScrollY());
        }
    }

    private void F() {
        int i2 = 0;
        while (i2 < getChildCount()) {
            if (!((g) getChildAt(i2).getLayoutParams()).f3477a) {
                removeViewAt(i2);
                i2--;
            }
            i2++;
        }
    }

    private void G(boolean z2) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z2);
        }
    }

    private boolean H() {
        this.f3422H = -1;
        m();
        this.f3429O.onRelease();
        this.f3430P.onRelease();
        return this.f3429O.isFinished() || this.f3430P.isFinished();
    }

    private void I(int i2, boolean z2, int i3, boolean z3) throws Resources.NotFoundException {
        f fVarS = s(i2);
        int clientWidth = fVarS != null ? (int) (getClientWidth() * Math.max(this.f3459q, Math.min(fVarS.f3476e, this.f3460r))) : 0;
        if (z2) {
            M(clientWidth, 0, i3);
            if (z3) {
                j(i2);
                return;
            }
            return;
        }
        if (z3) {
            j(i2);
        }
        f(false);
        scrollTo(clientWidth, 0);
        A(clientWidth);
    }

    private void N() {
        if (this.f3441b0 != 0) {
            ArrayList arrayList = this.f3443c0;
            if (arrayList == null) {
                this.f3443c0 = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                this.f3443c0.add(getChildAt(i2));
            }
            Collections.sort(this.f3443c0, f3414i0);
        }
    }

    private void d(f fVar, int i2, f fVar2) {
        int i3;
        int i4;
        f fVar3;
        f fVar4;
        int iD = this.f3446e.d();
        int clientWidth = getClientWidth();
        float f2 = clientWidth > 0 ? this.f3455m / clientWidth : 0.0f;
        if (fVar2 != null) {
            int i5 = fVar2.f3473b;
            int i6 = fVar.f3473b;
            if (i5 < i6) {
                float f3 = fVar2.f3476e + fVar2.f3475d + f2;
                int i7 = i5 + 1;
                int i8 = 0;
                while (i7 <= fVar.f3473b && i8 < this.f3440b.size()) {
                    Object obj = this.f3440b.get(i8);
                    while (true) {
                        fVar4 = (f) obj;
                        if (i7 <= fVar4.f3473b || i8 >= this.f3440b.size() - 1) {
                            break;
                        }
                        i8++;
                        obj = this.f3440b.get(i8);
                    }
                    while (i7 < fVar4.f3473b) {
                        f3 += this.f3446e.f(i7) + f2;
                        i7++;
                    }
                    fVar4.f3476e = f3;
                    f3 += fVar4.f3475d + f2;
                    i7++;
                }
            } else if (i5 > i6) {
                int size = this.f3440b.size() - 1;
                float f4 = fVar2.f3476e;
                while (true) {
                    i5--;
                    if (i5 < fVar.f3473b || size < 0) {
                        break;
                    }
                    Object obj2 = this.f3440b.get(size);
                    while (true) {
                        fVar3 = (f) obj2;
                        if (i5 >= fVar3.f3473b || size <= 0) {
                            break;
                        }
                        size--;
                        obj2 = this.f3440b.get(size);
                    }
                    while (i5 > fVar3.f3473b) {
                        f4 -= this.f3446e.f(i5) + f2;
                        i5--;
                    }
                    f4 -= fVar3.f3475d + f2;
                    fVar3.f3476e = f4;
                }
            }
        }
        int size2 = this.f3440b.size();
        float f5 = fVar.f3476e;
        int i9 = fVar.f3473b;
        int i10 = i9 - 1;
        this.f3459q = i9 == 0 ? f5 : -3.4028235E38f;
        int i11 = iD - 1;
        this.f3460r = i9 == i11 ? (fVar.f3475d + f5) - 1.0f : Float.MAX_VALUE;
        int i12 = i2 - 1;
        while (i12 >= 0) {
            f fVar5 = (f) this.f3440b.get(i12);
            while (true) {
                i4 = fVar5.f3473b;
                if (i10 <= i4) {
                    break;
                }
                f5 -= this.f3446e.f(i10) + f2;
                i10--;
            }
            f5 -= fVar5.f3475d + f2;
            fVar5.f3476e = f5;
            if (i4 == 0) {
                this.f3459q = f5;
            }
            i12--;
            i10--;
        }
        float f6 = fVar.f3476e + fVar.f3475d + f2;
        int i13 = fVar.f3473b + 1;
        int i14 = i2 + 1;
        while (i14 < size2) {
            f fVar6 = (f) this.f3440b.get(i14);
            while (true) {
                i3 = fVar6.f3473b;
                if (i13 >= i3) {
                    break;
                }
                f6 += this.f3446e.f(i13) + f2;
                i13++;
            }
            if (i3 == i11) {
                this.f3460r = (fVar6.f3475d + f6) - 1.0f;
            }
            fVar6.f3476e = f6;
            f6 += fVar6.f3475d + f2;
            i14++;
            i13++;
        }
        this.f3432R = false;
    }

    private void f(boolean z2) {
        boolean z3 = this.f3447e0 == 2;
        if (z3) {
            setScrollingCacheEnabled(false);
            if (!this.f3452j.isFinished()) {
                this.f3452j.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f3452j.getCurrX();
                int currY = this.f3452j.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        A(currX);
                    }
                }
            }
        }
        this.f3465w = false;
        for (int i2 = 0; i2 < this.f3440b.size(); i2++) {
            f fVar = (f) this.f3440b.get(i2);
            if (fVar.f3474c) {
                fVar.f3474c = false;
                z3 = true;
            }
        }
        if (z3) {
            if (z2) {
                L.C(this, this.f3445d0);
            } else {
                this.f3445d0.run();
            }
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private int h(int i2, float f2, int i3, int i4) {
        if (Math.abs(i4) <= this.f3426L || Math.abs(i3) <= this.f3424J) {
            i2 += (int) (f2 + (i2 >= this.f3448f ? 0.4f : 0.6f));
        } else if (i3 <= 0) {
            i2++;
        }
        if (this.f3440b.size() <= 0) {
            return i2;
        }
        return Math.max(((f) this.f3440b.get(0)).f3473b, Math.min(i2, ((f) this.f3440b.get(r1.size() - 1)).f3473b));
    }

    private void i(int i2, float f2, int i3) {
        i iVar = this.f3436V;
        if (iVar != null) {
            iVar.a(i2, f2, i3);
        }
        List list = this.f3435U;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                i iVar2 = (i) this.f3435U.get(i4);
                if (iVar2 != null) {
                    iVar2.a(i2, f2, i3);
                }
            }
        }
        i iVar3 = this.f3437W;
        if (iVar3 != null) {
            iVar3.a(i2, f2, i3);
        }
    }

    private void j(int i2) {
        i iVar = this.f3436V;
        if (iVar != null) {
            iVar.c(i2);
        }
        List list = this.f3435U;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                i iVar2 = (i) this.f3435U.get(i3);
                if (iVar2 != null) {
                    iVar2.c(i2);
                }
            }
        }
        i iVar3 = this.f3437W;
        if (iVar3 != null) {
            iVar3.c(i2);
        }
    }

    private void k(int i2) {
        i iVar = this.f3436V;
        if (iVar != null) {
            iVar.b(i2);
        }
        List list = this.f3435U;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                i iVar2 = (i) this.f3435U.get(i3);
                if (iVar2 != null) {
                    iVar2.b(i2);
                }
            }
        }
        i iVar3 = this.f3437W;
        if (iVar3 != null) {
            iVar3.b(i2);
        }
    }

    private void m() {
        this.f3467y = false;
        this.f3468z = false;
        VelocityTracker velocityTracker = this.f3423I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3423I = null;
        }
    }

    private Rect o(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private f r() {
        int i2;
        int clientWidth = getClientWidth();
        float f2 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f3 = clientWidth > 0 ? this.f3455m / clientWidth : 0.0f;
        int i3 = 0;
        boolean z2 = true;
        f fVar = null;
        int i4 = -1;
        float f4 = 0.0f;
        while (i3 < this.f3440b.size()) {
            f fVar2 = (f) this.f3440b.get(i3);
            if (!z2 && fVar2.f3473b != (i2 = i4 + 1)) {
                fVar2 = this.f3442c;
                fVar2.f3476e = f2 + f4 + f3;
                fVar2.f3473b = i2;
                fVar2.f3475d = this.f3446e.f(i2);
                i3--;
            }
            f fVar3 = fVar2;
            f2 = fVar3.f3476e;
            float f5 = fVar3.f3475d + f2 + f3;
            if (!z2 && scrollX < f2) {
                return fVar;
            }
            if (scrollX < f5 || i3 == this.f3440b.size() - 1) {
                return fVar3;
            }
            int i5 = fVar3.f3473b;
            float f6 = fVar3.f3475d;
            i3++;
            z2 = false;
            i4 = i5;
            f4 = f6;
            fVar = fVar3;
        }
        return fVar;
    }

    private void setScrollingCacheEnabled(boolean z2) {
        if (this.f3464v != z2) {
            this.f3464v = z2;
        }
    }

    private static boolean u(View view) {
        return view.getClass().getAnnotation(e.class) != null;
    }

    private boolean v(float f2, float f3) {
        return (f2 < ((float) this.f3416B) && f3 > 0.0f) || (f2 > ((float) (getWidth() - this.f3416B)) && f3 < 0.0f);
    }

    private void x(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3422H) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.f3418D = motionEvent.getX(i2);
            this.f3422H = motionEvent.getPointerId(i2);
            VelocityTracker velocityTracker = this.f3423I;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    void C() throws Resources.NotFoundException {
        D(this.f3448f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cb A[PHI: r7 r10 r15
  0x00cb: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:64:0x00ef, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00cb: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:64:0x00ef, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00cb: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:64:0x00ef, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void D(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 615
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.D(int):void");
    }

    public void J(int i2, boolean z2) throws Resources.NotFoundException {
        this.f3465w = false;
        K(i2, z2, false);
    }

    void K(int i2, boolean z2, boolean z3) throws Resources.NotFoundException {
        L(i2, z2, z3, 0);
    }

    void L(int i2, boolean z2, boolean z3, int i3) throws Resources.NotFoundException {
        androidx.viewpager.widget.a aVar = this.f3446e;
        if (aVar == null || aVar.d() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z3 && this.f3448f == i2 && this.f3440b.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 >= this.f3446e.d()) {
            i2 = this.f3446e.d() - 1;
        }
        int i4 = this.f3466x;
        int i5 = this.f3448f;
        if (i2 > i5 + i4 || i2 < i5 - i4) {
            for (int i6 = 0; i6 < this.f3440b.size(); i6++) {
                ((f) this.f3440b.get(i6)).f3474c = true;
            }
        }
        boolean z4 = this.f3448f != i2;
        if (!this.f3431Q) {
            D(i2);
            I(i2, z2, i3, z4);
        } else {
            this.f3448f = i2;
            if (z4) {
                j(i2);
            }
            requestLayout();
        }
    }

    void M(int i2, int i3, int i4) throws Resources.NotFoundException {
        int scrollX;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f3452j;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.f3453k ? this.f3452j.getCurrX() : this.f3452j.getStartX();
            this.f3452j.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i5 = scrollX;
        int scrollY = getScrollY();
        int i6 = i2 - i5;
        int i7 = i3 - scrollY;
        if (i6 == 0 && i7 == 0) {
            f(false);
            C();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i8 = clientWidth / 2;
        float f2 = clientWidth;
        float f3 = i8;
        float fL = f3 + (l(Math.min(1.0f, (Math.abs(i6) * 1.0f) / f2)) * f3);
        int iAbs = Math.abs(i4);
        int iMin = Math.min(iAbs > 0 ? Math.round(Math.abs(fL / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i6) / ((f2 * this.f3446e.f(this.f3448f)) + this.f3455m)) + 1.0f) * 100.0f), 600);
        this.f3453k = false;
        this.f3452j.startScroll(i5, scrollY, i6, i7, iMin);
        L.B(this);
    }

    f a(int i2, int i3) {
        f fVar = new f();
        fVar.f3473b = i2;
        fVar.f3472a = this.f3446e.g(this, i2);
        fVar.f3475d = this.f3446e.f(i2);
        if (i3 < 0 || i3 >= this.f3440b.size()) {
            this.f3440b.add(fVar);
        } else {
            this.f3440b.add(i3, fVar);
        }
        return fVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i2, int i3) {
        f fVarQ;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0 && (fVarQ = q(childAt)) != null && fVarQ.f3473b == this.f3448f) {
                    childAt.addFocusables(arrayList, i2, i3);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i3 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList arrayList) {
        f fVarQ;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (fVarQ = q(childAt)) != null && fVarQ.f3473b == this.f3448f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        g gVar = (g) layoutParams;
        boolean zU = gVar.f3477a | u(view);
        gVar.f3477a = zU;
        if (!this.f3463u) {
            super.addView(view, i2, layoutParams);
        } else {
            if (zU) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            gVar.f3480d = true;
            addViewInLayout(view, i2, layoutParams);
        }
    }

    public void b(i iVar) {
        if (this.f3435U == null) {
            this.f3435U = new ArrayList();
        }
        this.f3435U.add(iVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(int r5) {
        /*
            r4 = this;
            android.view.View r0 = r4.findFocus()
            r1 = 0
            if (r0 != r4) goto L9
        L7:
            r0 = r1
            goto L63
        L9:
            if (r0 == 0) goto L63
            android.view.ViewParent r2 = r0.getParent()
        Lf:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1b
            if (r2 != r4) goto L16
            goto L63
        L16:
            android.view.ViewParent r2 = r2.getParent()
            goto Lf
        L1b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
        L2f:
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L48
            java.lang.String r3 = " => "
            r2.append(r3)
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
            goto L2f
        L48:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.append(r3)
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "ViewPager"
            android.util.Log.e(r2, r0)
            goto L7
        L63:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r4, r0, r5)
            r2 = 66
            r3 = 17
            if (r1 == 0) goto Lb3
            if (r1 == r0) goto Lb3
            if (r5 != r3) goto L93
            android.graphics.Rect r2 = r4.f3444d
            android.graphics.Rect r2 = r4.o(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.f3444d
            android.graphics.Rect r3 = r4.o(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto L8e
            if (r2 < r3) goto L8e
            boolean r0 = r4.y()
            goto Lca
        L8e:
            boolean r0 = r1.requestFocus()
            goto Lca
        L93:
            if (r5 != r2) goto Lbf
            android.graphics.Rect r2 = r4.f3444d
            android.graphics.Rect r2 = r4.o(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.f3444d
            android.graphics.Rect r3 = r4.o(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto Lae
            if (r2 > r3) goto Lae
            boolean r0 = r4.z()
            goto Lca
        Lae:
            boolean r0 = r1.requestFocus()
            goto Lca
        Lb3:
            if (r5 == r3) goto Lc6
            r0 = 1
            if (r5 != r0) goto Lb9
            goto Lc6
        Lb9:
            if (r5 == r2) goto Lc1
            r0 = 2
            if (r5 != r0) goto Lbf
            goto Lc1
        Lbf:
            r0 = 0
            goto Lca
        Lc1:
            boolean r0 = r4.z()
            goto Lca
        Lc6:
            boolean r0 = r4.y()
        Lca:
            if (r0 == 0) goto Ld3
            int r5 = android.view.SoundEffectConstants.getContantForFocusDirection(r5)
            r4.playSoundEffect(r5)
        Ld3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.c(int):boolean");
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i2) {
        if (this.f3446e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i2 < 0 ? scrollX > ((int) (((float) clientWidth) * this.f3459q)) : i2 > 0 && scrollX < ((int) (((float) clientWidth) * this.f3460r));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f3453k = true;
        if (this.f3452j.isFinished() || !this.f3452j.computeScrollOffset()) {
            f(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f3452j.getCurrX();
        int currY = this.f3452j.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!A(currX)) {
                this.f3452j.abortAnimation();
                scrollTo(0, currY);
            }
        }
        L.B(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || n(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        f fVarQ;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (fVarQ = q(childAt)) != null && fVarQ.f3473b == this.f3448f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        androidx.viewpager.widget.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f3446e) != null && aVar.d() > 1)) {
            if (!this.f3429O.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f3459q * width);
                this.f3429O.setSize(height, width);
                zDraw = this.f3429O.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f3430P.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f3460r + 1.0f)) * width2);
                this.f3430P.setSize(height2, width2);
                zDraw |= this.f3430P.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.f3429O.finish();
            this.f3430P.finish();
        }
        if (zDraw) {
            L.B(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f3456n;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    protected boolean e(View view, boolean z2, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && e(childAt, true, i2, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z2 && view.canScrollHorizontally(-i2);
    }

    void g() throws Resources.NotFoundException {
        int iD = this.f3446e.d();
        this.f3438a = iD;
        boolean z2 = this.f3440b.size() < (this.f3466x * 2) + 1 && this.f3440b.size() < iD;
        int iMax = this.f3448f;
        int i2 = 0;
        boolean z3 = false;
        while (i2 < this.f3440b.size()) {
            f fVar = (f) this.f3440b.get(i2);
            int iE = this.f3446e.e(fVar.f3472a);
            if (iE != -1) {
                if (iE == -2) {
                    this.f3440b.remove(i2);
                    i2--;
                    if (!z3) {
                        this.f3446e.o(this);
                        z3 = true;
                    }
                    this.f3446e.a(this, fVar.f3473b, fVar.f3472a);
                    int i3 = this.f3448f;
                    if (i3 == fVar.f3473b) {
                        iMax = Math.max(0, Math.min(i3, iD - 1));
                    }
                } else {
                    int i4 = fVar.f3473b;
                    if (i4 != iE) {
                        if (i4 == this.f3448f) {
                            iMax = iE;
                        }
                        fVar.f3473b = iE;
                    }
                }
                z2 = true;
            }
            i2++;
        }
        if (z3) {
            this.f3446e.c(this);
        }
        Collections.sort(this.f3440b, f3412g0);
        if (z2) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                g gVar = (g) getChildAt(i5).getLayoutParams();
                if (!gVar.f3477a) {
                    gVar.f3479c = 0.0f;
                }
            }
            K(iMax, false, true);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public androidx.viewpager.widget.a getAdapter() {
        return this.f3446e;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i2, int i3) {
        if (this.f3441b0 == 2) {
            i3 = (i2 - 1) - i3;
        }
        return ((g) ((View) this.f3443c0.get(i3)).getLayoutParams()).f3482f;
    }

    public int getCurrentItem() {
        return this.f3448f;
    }

    public int getOffscreenPageLimit() {
        return this.f3466x;
    }

    public int getPageMargin() {
        return this.f3455m;
    }

    float l(float f2) {
        return (float) Math.sin((f2 - 0.5f) * 0.47123894f);
    }

    public boolean n(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return keyEvent.hasModifiers(2) ? y() : c(17);
            }
            if (keyCode == 22) {
                return keyEvent.hasModifiers(2) ? z() : c(66);
            }
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return c(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return c(1);
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3431Q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f3445d0);
        Scroller scroller = this.f3452j;
        if (scroller != null && !scroller.isFinished()) {
            this.f3452j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i2;
        float f2;
        float f3;
        super.onDraw(canvas);
        if (this.f3455m <= 0 || this.f3456n == null || this.f3440b.size() <= 0 || this.f3446e == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f4 = this.f3455m / width;
        int i3 = 0;
        f fVar = (f) this.f3440b.get(0);
        float f5 = fVar.f3476e;
        int size = this.f3440b.size();
        int i4 = fVar.f3473b;
        int i5 = ((f) this.f3440b.get(size - 1)).f3473b;
        while (i4 < i5) {
            while (true) {
                i2 = fVar.f3473b;
                if (i4 <= i2 || i3 >= size) {
                    break;
                }
                i3++;
                fVar = (f) this.f3440b.get(i3);
            }
            if (i4 == i2) {
                float f6 = fVar.f3476e;
                float f7 = fVar.f3475d;
                f2 = (f6 + f7) * width;
                f5 = f6 + f7 + f4;
            } else {
                float f8 = this.f3446e.f(i4);
                f2 = (f5 + f8) * width;
                f5 += f8 + f4;
            }
            if (this.f3455m + f2 > scrollX) {
                f3 = f4;
                this.f3456n.setBounds(Math.round(f2), this.f3457o, Math.round(this.f3455m + f2), this.f3458p);
                this.f3456n.draw(canvas);
            } else {
                f3 = f4;
            }
            if (f2 > scrollX + r2) {
                return;
            }
            i4++;
            f4 = f3;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            H();
            return false;
        }
        if (action != 0) {
            if (this.f3467y) {
                return true;
            }
            if (this.f3468z) {
                return false;
            }
        }
        if (action == 0) {
            float x2 = motionEvent.getX();
            this.f3420F = x2;
            this.f3418D = x2;
            float y2 = motionEvent.getY();
            this.f3421G = y2;
            this.f3419E = y2;
            this.f3422H = motionEvent.getPointerId(0);
            this.f3468z = false;
            this.f3453k = true;
            this.f3452j.computeScrollOffset();
            if (this.f3447e0 != 2 || Math.abs(this.f3452j.getFinalX() - this.f3452j.getCurrX()) <= this.f3427M) {
                f(false);
                this.f3467y = false;
            } else {
                this.f3452j.abortAnimation();
                this.f3465w = false;
                C();
                this.f3467y = true;
                G(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i2 = this.f3422H;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                float x3 = motionEvent.getX(iFindPointerIndex);
                float f2 = x3 - this.f3418D;
                float fAbs = Math.abs(f2);
                float y3 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y3 - this.f3421G);
                if (f2 != 0.0f && !v(this.f3418D, f2) && e(this, false, (int) f2, (int) x3, (int) y3)) {
                    this.f3418D = x3;
                    this.f3419E = y3;
                    this.f3468z = true;
                    return false;
                }
                int i3 = this.f3417C;
                if (fAbs > i3 && fAbs * 0.5f > fAbs2) {
                    this.f3467y = true;
                    G(true);
                    setScrollState(1);
                    float f3 = this.f3420F;
                    float f4 = this.f3417C;
                    this.f3418D = f2 > 0.0f ? f3 + f4 : f3 - f4;
                    this.f3419E = y3;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i3) {
                    this.f3468z = true;
                }
                if (this.f3467y && B(x3)) {
                    L.B(this);
                }
            }
        } else if (action == 6) {
            x(motionEvent);
        }
        if (this.f3423I == null) {
            this.f3423I = VelocityTracker.obtain();
        }
        this.f3423I.addMovement(motionEvent);
        return this.f3467y;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onLayout(boolean r19, int r20, int r21, int r22, int r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) throws Resources.NotFoundException {
        g gVar;
        g gVar2;
        int i4;
        setMeasuredDimension(View.getDefaultSize(0, i2), View.getDefaultSize(0, i3));
        int measuredWidth = getMeasuredWidth();
        this.f3416B = Math.min(measuredWidth / 10, this.f3415A);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            boolean z2 = true;
            int i6 = 1073741824;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8 && (gVar2 = (g) childAt.getLayoutParams()) != null && gVar2.f3477a) {
                int i7 = gVar2.f3478b;
                int i8 = i7 & 7;
                int i9 = i7 & 112;
                boolean z3 = i9 == 48 || i9 == 80;
                if (i8 != 3 && i8 != 5) {
                    z2 = false;
                }
                int i10 = Integer.MIN_VALUE;
                if (z3) {
                    i4 = Integer.MIN_VALUE;
                    i10 = 1073741824;
                } else {
                    i4 = z2 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i11 = ((ViewGroup.LayoutParams) gVar2).width;
                if (i11 != -2) {
                    if (i11 == -1) {
                        i11 = paddingLeft;
                    }
                    i10 = 1073741824;
                } else {
                    i11 = paddingLeft;
                }
                int i12 = ((ViewGroup.LayoutParams) gVar2).height;
                if (i12 == -2) {
                    i12 = measuredHeight;
                    i6 = i4;
                } else if (i12 == -1) {
                    i12 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i11, i10), View.MeasureSpec.makeMeasureSpec(i12, i6));
                if (z3) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z2) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i5++;
        }
        this.f3461s = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f3462t = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f3463u = true;
        C();
        this.f3463u = false;
        int childCount2 = getChildCount();
        for (int i13 = 0; i13 < childCount2; i13++) {
            View childAt2 = getChildAt(i13);
            if (childAt2.getVisibility() != 8 && ((gVar = (g) childAt2.getLayoutParams()) == null || !gVar.f3477a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * gVar.f3479c), 1073741824), this.f3462t);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i2, Rect rect) {
        int i3;
        int i4;
        int i5;
        f fVarQ;
        int childCount = getChildCount();
        if ((i2 & 2) != 0) {
            i4 = childCount;
            i3 = 0;
            i5 = 1;
        } else {
            i3 = childCount - 1;
            i4 = -1;
            i5 = -1;
        }
        while (i3 != i4) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (fVarQ = q(childAt)) != null && fVarQ.f3473b == this.f3448f && childAt.requestFocus(i2, rect)) {
                return true;
            }
            i3 += i5;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof k)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        k kVar = (k) parcelable;
        super.onRestoreInstanceState(kVar.a());
        androidx.viewpager.widget.a aVar = this.f3446e;
        if (aVar != null) {
            aVar.i(kVar.f3486d, kVar.f3487e);
            K(kVar.f3485c, false, true);
        } else {
            this.f3449g = kVar.f3485c;
            this.f3450h = kVar.f3486d;
            this.f3451i = kVar.f3487e;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        k kVar = new k(super.onSaveInstanceState());
        kVar.f3485c = this.f3448f;
        androidx.viewpager.widget.a aVar = this.f3446e;
        if (aVar != null) {
            kVar.f3486d = aVar.j();
        }
        return kVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4) {
            int i6 = this.f3455m;
            E(i2, i4, i6, i6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00dc  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    f p(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return q(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    f q(View view) {
        for (int i2 = 0; i2 < this.f3440b.size(); i2++) {
            f fVar = (f) this.f3440b.get(i2);
            if (this.f3446e.h(view, fVar.f3472a)) {
                return fVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f3463u) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    f s(int i2) {
        for (int i3 = 0; i3 < this.f3440b.size(); i3++) {
            f fVar = (f) this.f3440b.get(i3);
            if (fVar.f3473b == i2) {
                return fVar;
            }
        }
        return null;
    }

    public void setAdapter(androidx.viewpager.widget.a aVar) throws Resources.NotFoundException {
        androidx.viewpager.widget.a aVar2 = this.f3446e;
        if (aVar2 != null) {
            aVar2.m(null);
            this.f3446e.o(this);
            for (int i2 = 0; i2 < this.f3440b.size(); i2++) {
                f fVar = (f) this.f3440b.get(i2);
                this.f3446e.a(this, fVar.f3473b, fVar.f3472a);
            }
            this.f3446e.c(this);
            this.f3440b.clear();
            F();
            this.f3448f = 0;
            scrollTo(0, 0);
        }
        this.f3446e = aVar;
        this.f3438a = 0;
        if (aVar != null) {
            if (this.f3454l == null) {
                this.f3454l = new j();
            }
            this.f3446e.m(this.f3454l);
            this.f3465w = false;
            boolean z2 = this.f3431Q;
            this.f3431Q = true;
            this.f3438a = this.f3446e.d();
            if (this.f3449g >= 0) {
                this.f3446e.i(this.f3450h, this.f3451i);
                K(this.f3449g, false, true);
                this.f3449g = -1;
                this.f3450h = null;
                this.f3451i = null;
            } else if (z2) {
                requestLayout();
            } else {
                C();
            }
        }
        List list = this.f3439a0;
        if (list == null || list.isEmpty() || this.f3439a0.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f3439a0.get(0));
        throw null;
    }

    public void setCurrentItem(int i2) throws Resources.NotFoundException {
        this.f3465w = false;
        K(i2, !this.f3431Q, false);
    }

    public void setOffscreenPageLimit(int i2) throws Resources.NotFoundException {
        if (i2 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i2 + " too small; defaulting to 1");
            i2 = 1;
        }
        if (i2 != this.f3466x) {
            this.f3466x = i2;
            C();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(i iVar) {
        this.f3436V = iVar;
    }

    public void setPageMargin(int i2) {
        int i3 = this.f3455m;
        this.f3455m = i2;
        int width = getWidth();
        E(width, width, i2, i3);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f3456n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i2) {
        if (this.f3447e0 == i2) {
            return;
        }
        this.f3447e0 = i2;
        k(i2);
    }

    void t() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f3452j = new Scroller(context, f3413h0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f3417C = viewConfiguration.getScaledPagingTouchSlop();
        this.f3424J = (int) (400.0f * f2);
        this.f3425K = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f3429O = new EdgeEffect(context);
        this.f3430P = new EdgeEffect(context);
        this.f3426L = (int) (25.0f * f2);
        this.f3427M = (int) (2.0f * f2);
        this.f3415A = (int) (f2 * 16.0f);
        L.H(this, new h());
        if (L.n(this) == 0) {
            L.M(this, 1);
        }
        L.O(this, new d());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3456n;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void w(int r12, float r13, int r14) {
        /*
            r11 = this;
            int r0 = r11.f3434T
            r1 = 1
            if (r0 <= 0) goto L6b
            int r0 = r11.getScrollX()
            int r2 = r11.getPaddingLeft()
            int r3 = r11.getPaddingRight()
            int r4 = r11.getWidth()
            int r5 = r11.getChildCount()
            r6 = 0
        L1a:
            if (r6 >= r5) goto L6b
            android.view.View r7 = r11.getChildAt(r6)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r8 = (androidx.viewpager.widget.ViewPager.g) r8
            boolean r9 = r8.f3477a
            if (r9 != 0) goto L2b
            goto L68
        L2b:
            int r8 = r8.f3478b
            r8 = r8 & 7
            if (r8 == r1) goto L4f
            r9 = 3
            if (r8 == r9) goto L49
            r9 = 5
            if (r8 == r9) goto L39
            r8 = r2
            goto L5c
        L39:
            int r8 = r4 - r3
            int r9 = r7.getMeasuredWidth()
            int r8 = r8 - r9
            int r9 = r7.getMeasuredWidth()
            int r3 = r3 + r9
        L45:
            r10 = r8
            r8 = r2
            r2 = r10
            goto L5c
        L49:
            int r8 = r7.getWidth()
            int r8 = r8 + r2
            goto L5c
        L4f:
            int r8 = r7.getMeasuredWidth()
            int r8 = r4 - r8
            int r8 = r8 / 2
            int r8 = java.lang.Math.max(r8, r2)
            goto L45
        L5c:
            int r2 = r2 + r0
            int r9 = r7.getLeft()
            int r2 = r2 - r9
            if (r2 == 0) goto L67
            r7.offsetLeftAndRight(r2)
        L67:
            r2 = r8
        L68:
            int r6 = r6 + 1
            goto L1a
        L6b:
            r11.i(r12, r13, r14)
            r11.f3433S = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.w(int, float, int):void");
    }

    boolean y() throws Resources.NotFoundException {
        int i2 = this.f3448f;
        if (i2 <= 0) {
            return false;
        }
        J(i2 - 1, true);
        return true;
    }

    boolean z() throws Resources.NotFoundException {
        androidx.viewpager.widget.a aVar = this.f3446e;
        if (aVar == null || this.f3448f >= aVar.d() - 1) {
            return false;
        }
        J(this.f3448f + 1, true);
        return true;
    }

    public static class g extends ViewGroup.LayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public boolean f3477a;

        /* renamed from: b, reason: collision with root package name */
        public int f3478b;

        /* renamed from: c, reason: collision with root package name */
        float f3479c;

        /* renamed from: d, reason: collision with root package name */
        boolean f3480d;

        /* renamed from: e, reason: collision with root package name */
        int f3481e;

        /* renamed from: f, reason: collision with root package name */
        int f3482f;

        public g() {
            super(-1, -1);
            this.f3479c = 0.0f;
        }

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3479c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f3411f0);
            this.f3478b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(int i2) {
        setPageMarginDrawable(AbstractC0588a.d(getContext(), i2));
    }
}
