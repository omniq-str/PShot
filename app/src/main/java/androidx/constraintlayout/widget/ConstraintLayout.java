package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import n.C0269e;
import n.C0270f;
import n.g;
import n.i;
import o.AbstractC0296c;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    SparseArray f2388a;

    /* renamed from: b, reason: collision with root package name */
    private ArrayList f2389b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList f2390c;

    /* renamed from: d, reason: collision with root package name */
    g f2391d;

    /* renamed from: e, reason: collision with root package name */
    private int f2392e;

    /* renamed from: f, reason: collision with root package name */
    private int f2393f;

    /* renamed from: g, reason: collision with root package name */
    private int f2394g;

    /* renamed from: h, reason: collision with root package name */
    private int f2395h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f2396i;

    /* renamed from: j, reason: collision with root package name */
    private int f2397j;

    /* renamed from: k, reason: collision with root package name */
    private b f2398k;

    /* renamed from: l, reason: collision with root package name */
    private int f2399l;

    /* renamed from: m, reason: collision with root package name */
    private HashMap f2400m;

    /* renamed from: n, reason: collision with root package name */
    private int f2401n;

    /* renamed from: o, reason: collision with root package name */
    private int f2402o;

    /* renamed from: p, reason: collision with root package name */
    int f2403p;

    /* renamed from: q, reason: collision with root package name */
    int f2404q;

    /* renamed from: r, reason: collision with root package name */
    int f2405r;

    /* renamed from: s, reason: collision with root package name */
    int f2406s;

    public ConstraintLayout(Context context, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        super(context, attributeSet);
        this.f2388a = new SparseArray();
        this.f2389b = new ArrayList(4);
        this.f2390c = new ArrayList(100);
        this.f2391d = new g();
        this.f2392e = 0;
        this.f2393f = 0;
        this.f2394g = Integer.MAX_VALUE;
        this.f2395h = Integer.MAX_VALUE;
        this.f2396i = true;
        this.f2397j = 7;
        this.f2398k = null;
        this.f2399l = -1;
        this.f2400m = new HashMap();
        this.f2401n = -1;
        this.f2402o = -1;
        this.f2403p = -1;
        this.f2404q = -1;
        this.f2405r = 0;
        this.f2406s = 0;
        g(attributeSet);
    }

    private final C0270f d(int i2) {
        if (i2 == 0) {
            return this.f2391d;
        }
        View viewFindViewById = (View) this.f2388a.get(i2);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i2)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f2391d;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((a) viewFindViewById.getLayoutParams()).f2456l0;
    }

    private void g(AttributeSet attributeSet) throws XmlPullParserException, IOException {
        this.f2391d.W(this);
        this.f2388a.put(getId(), this);
        this.f2398k = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0296c.f5849a);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == AbstractC0296c.f5861e) {
                    this.f2392e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2392e);
                } else if (index == AbstractC0296c.f5864f) {
                    this.f2393f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2393f);
                } else if (index == AbstractC0296c.f5855c) {
                    this.f2394g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2394g);
                } else if (index == AbstractC0296c.f5858d) {
                    this.f2395h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2395h);
                } else if (index == AbstractC0296c.f5871h0) {
                    this.f2397j = typedArrayObtainStyledAttributes.getInt(index, this.f2397j);
                } else if (index == AbstractC0296c.f5873i) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        b bVar = new b();
                        this.f2398k = bVar;
                        bVar.d(getContext(), resourceId);
                    } catch (Resources.NotFoundException unused) {
                        this.f2398k = null;
                    }
                    this.f2399l = resourceId;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f2391d.c1(this.f2397j);
    }

    private void h(int i2, int i3) {
        boolean z2;
        boolean z3;
        int baseline;
        int childMeasureSpec;
        int childMeasureSpec2;
        boolean z4;
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                a aVar = (a) childAt.getLayoutParams();
                C0270f c0270f = aVar.f2456l0;
                if (!aVar.f2431Y && !aVar.f2432Z) {
                    c0270f.x0(childAt.getVisibility());
                    int measuredWidth = ((ViewGroup.MarginLayoutParams) aVar).width;
                    int measuredHeight = ((ViewGroup.MarginLayoutParams) aVar).height;
                    boolean z5 = aVar.f2428V;
                    if (z5 || (z4 = aVar.f2429W) || (!z5 && aVar.f2415I == 1) || measuredWidth == -1 || (!z4 && (aVar.f2416J == 1 || measuredHeight == -1))) {
                        if (measuredWidth == 0) {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingLeft, -2);
                            z2 = true;
                        } else if (measuredWidth == -1) {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingLeft, -1);
                            z2 = false;
                        } else {
                            z2 = measuredWidth == -2;
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingLeft, measuredWidth);
                        }
                        if (measuredHeight == 0) {
                            z3 = true;
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, paddingTop, -2);
                        } else if (measuredHeight == -1) {
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, paddingTop, -1);
                            z3 = false;
                        } else {
                            z3 = measuredHeight == -2;
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, paddingTop, measuredHeight);
                        }
                        childAt.measure(childMeasureSpec, childMeasureSpec2);
                        c0270f.z0(measuredWidth == -2);
                        c0270f.c0(measuredHeight == -2);
                        measuredWidth = childAt.getMeasuredWidth();
                        measuredHeight = childAt.getMeasuredHeight();
                    } else {
                        z2 = false;
                        z3 = false;
                    }
                    c0270f.y0(measuredWidth);
                    c0270f.b0(measuredHeight);
                    if (z2) {
                        c0270f.B0(measuredWidth);
                    }
                    if (z3) {
                        c0270f.A0(measuredHeight);
                    }
                    if (aVar.f2430X && (baseline = childAt.getBaseline()) != -1) {
                        c0270f.V(baseline);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void i(int r25, int r26) {
        /*
            Method dump skipped, instructions count: 681
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.i(int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v0, types: [android.view.View, android.view.ViewGroup, androidx.constraintlayout.widget.ConstraintLayout] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v32 */
    private void j() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        float f2;
        int i2;
        int i3;
        C0270f c0270fD;
        C0270f c0270fD2;
        C0270f c0270fD3;
        C0270f c0270fD4;
        int i4;
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        ?? r3 = 0;
        if (zIsInEditMode) {
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    k(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    d(childAt.getId()).X(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            C0270f c0270fF = f(getChildAt(i6));
            if (c0270fF != null) {
                c0270fF.Q();
            }
        }
        if (this.f2399l != -1) {
            for (int i7 = 0; i7 < childCount; i7++) {
                getChildAt(i7).getId();
            }
        }
        b bVar = this.f2398k;
        if (bVar != null) {
            bVar.a(this);
        }
        this.f2391d.M0();
        int size = this.f2389b.size();
        if (size > 0) {
            for (int i8 = 0; i8 < size; i8++) {
                ((androidx.constraintlayout.widget.a) this.f2389b.get(i8)).e(this);
            }
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            getChildAt(i9);
        }
        int i10 = 0;
        while (i10 < childCount) {
            View childAt2 = getChildAt(i10);
            C0270f c0270fF2 = f(childAt2);
            if (c0270fF2 != null) {
                a aVar = (a) childAt2.getLayoutParams();
                aVar.a();
                if (aVar.f2458m0) {
                    aVar.f2458m0 = r3;
                } else if (zIsInEditMode) {
                    try {
                        String resourceName2 = getResources().getResourceName(childAt2.getId());
                        k(r3, resourceName2, Integer.valueOf(childAt2.getId()));
                        d(childAt2.getId()).X(resourceName2.substring(resourceName2.indexOf("id/") + 3));
                    } catch (Resources.NotFoundException unused2) {
                    }
                }
                c0270fF2.x0(childAt2.getVisibility());
                if (aVar.f2434a0) {
                    c0270fF2.x0(8);
                }
                c0270fF2.W(childAt2);
                this.f2391d.I0(c0270fF2);
                if (!aVar.f2429W || !aVar.f2428V) {
                    this.f2390c.add(c0270fF2);
                }
                if (aVar.f2431Y) {
                    i iVar = (i) c0270fF2;
                    int i11 = aVar.f2450i0;
                    int i12 = aVar.f2452j0;
                    float f3 = aVar.f2454k0;
                    if (f3 != -1.0f) {
                        iVar.L0(f3);
                    } else if (i11 != -1) {
                        iVar.J0(i11);
                    } else if (i12 != -1) {
                        iVar.K0(i12);
                    }
                } else if (aVar.f2439d != -1 || aVar.f2441e != -1 || aVar.f2443f != -1 || aVar.f2445g != -1 || aVar.f2462q != -1 || aVar.f2461p != -1 || aVar.f2463r != -1 || aVar.f2464s != -1 || aVar.f2447h != -1 || aVar.f2449i != -1 || aVar.f2451j != -1 || aVar.f2453k != -1 || aVar.f2455l != -1 || aVar.f2423Q != -1 || aVar.f2424R != -1 || aVar.f2457m != -1 || ((ViewGroup.MarginLayoutParams) aVar).width == -1 || ((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                    int i13 = aVar.f2436b0;
                    int i14 = aVar.f2438c0;
                    int i15 = aVar.f2440d0;
                    int i16 = aVar.f2442e0;
                    int i17 = aVar.f2444f0;
                    int i18 = aVar.f2446g0;
                    float f4 = aVar.f2448h0;
                    int i19 = aVar.f2457m;
                    if (i19 != -1) {
                        C0270f c0270fD5 = d(i19);
                        if (c0270fD5 != null) {
                            c0270fF2.f(c0270fD5, aVar.f2460o, aVar.f2459n);
                        }
                    } else {
                        if (i13 != -1) {
                            C0270f c0270fD6 = d(i13);
                            if (c0270fD6 != null) {
                                C0269e.d dVar = C0269e.d.LEFT;
                                f2 = f4;
                                i2 = i18;
                                i3 = i16;
                                c0270fF2.J(dVar, c0270fD6, dVar, ((ViewGroup.MarginLayoutParams) aVar).leftMargin, i17);
                            } else {
                                f2 = f4;
                                i2 = i18;
                                i3 = i16;
                            }
                        } else {
                            f2 = f4;
                            i2 = i18;
                            i3 = i16;
                            if (i14 != -1 && (c0270fD = d(i14)) != null) {
                                c0270fF2.J(C0269e.d.LEFT, c0270fD, C0269e.d.RIGHT, ((ViewGroup.MarginLayoutParams) aVar).leftMargin, i17);
                            }
                        }
                        if (i15 != -1) {
                            C0270f c0270fD7 = d(i15);
                            if (c0270fD7 != null) {
                                c0270fF2.J(C0269e.d.RIGHT, c0270fD7, C0269e.d.LEFT, ((ViewGroup.MarginLayoutParams) aVar).rightMargin, i2);
                            }
                        } else {
                            int i20 = i3;
                            if (i20 != -1 && (c0270fD2 = d(i20)) != null) {
                                C0269e.d dVar2 = C0269e.d.RIGHT;
                                c0270fF2.J(dVar2, c0270fD2, dVar2, ((ViewGroup.MarginLayoutParams) aVar).rightMargin, i2);
                            }
                        }
                        int i21 = aVar.f2447h;
                        if (i21 != -1) {
                            C0270f c0270fD8 = d(i21);
                            if (c0270fD8 != null) {
                                C0269e.d dVar3 = C0269e.d.TOP;
                                c0270fF2.J(dVar3, c0270fD8, dVar3, ((ViewGroup.MarginLayoutParams) aVar).topMargin, aVar.f2466u);
                            }
                        } else {
                            int i22 = aVar.f2449i;
                            if (i22 != -1 && (c0270fD3 = d(i22)) != null) {
                                c0270fF2.J(C0269e.d.TOP, c0270fD3, C0269e.d.BOTTOM, ((ViewGroup.MarginLayoutParams) aVar).topMargin, aVar.f2466u);
                            }
                        }
                        int i23 = aVar.f2451j;
                        if (i23 != -1) {
                            C0270f c0270fD9 = d(i23);
                            if (c0270fD9 != null) {
                                c0270fF2.J(C0269e.d.BOTTOM, c0270fD9, C0269e.d.TOP, ((ViewGroup.MarginLayoutParams) aVar).bottomMargin, aVar.f2468w);
                            }
                        } else {
                            int i24 = aVar.f2453k;
                            if (i24 != -1 && (c0270fD4 = d(i24)) != null) {
                                C0269e.d dVar4 = C0269e.d.BOTTOM;
                                c0270fF2.J(dVar4, c0270fD4, dVar4, ((ViewGroup.MarginLayoutParams) aVar).bottomMargin, aVar.f2468w);
                            }
                        }
                        int i25 = aVar.f2455l;
                        if (i25 != -1) {
                            View view = (View) this.f2388a.get(i25);
                            C0270f c0270fD10 = d(aVar.f2455l);
                            if (c0270fD10 != null && view != null && (view.getLayoutParams() instanceof a)) {
                                a aVar2 = (a) view.getLayoutParams();
                                aVar.f2430X = true;
                                aVar2.f2430X = true;
                                C0269e.d dVar5 = C0269e.d.BASELINE;
                                c0270fF2.h(dVar5).a(c0270fD10.h(dVar5), 0, -1, C0269e.c.STRONG, 0, true);
                                c0270fF2.h(C0269e.d.TOP).m();
                                c0270fF2.h(C0269e.d.BOTTOM).m();
                            }
                        }
                        if (f2 >= 0.0f && f2 != 0.5f) {
                            c0270fF2.d0(f2);
                        }
                        float f5 = aVar.f2407A;
                        if (f5 >= 0.0f && f5 != 0.5f) {
                            c0270fF2.r0(f5);
                        }
                    }
                    if (zIsInEditMode && ((i4 = aVar.f2423Q) != -1 || aVar.f2424R != -1)) {
                        c0270fF2.o0(i4, aVar.f2424R);
                    }
                    if (aVar.f2428V) {
                        c0270fF2.g0(C0270f.b.FIXED);
                        c0270fF2.y0(((ViewGroup.MarginLayoutParams) aVar).width);
                    } else if (((ViewGroup.MarginLayoutParams) aVar).width == -1) {
                        c0270fF2.g0(C0270f.b.MATCH_PARENT);
                        c0270fF2.h(C0269e.d.LEFT).f5253e = ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
                        c0270fF2.h(C0269e.d.RIGHT).f5253e = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                    } else {
                        c0270fF2.g0(C0270f.b.MATCH_CONSTRAINT);
                        c0270fF2.y0(0);
                    }
                    if (aVar.f2429W) {
                        r3 = 0;
                        c0270fF2.u0(C0270f.b.FIXED);
                        c0270fF2.b0(((ViewGroup.MarginLayoutParams) aVar).height);
                    } else if (((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                        c0270fF2.u0(C0270f.b.MATCH_PARENT);
                        c0270fF2.h(C0269e.d.TOP).f5253e = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                        c0270fF2.h(C0269e.d.BOTTOM).f5253e = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                        r3 = 0;
                    } else {
                        c0270fF2.u0(C0270f.b.MATCH_CONSTRAINT);
                        r3 = 0;
                        c0270fF2.b0(0);
                    }
                    String str = aVar.f2408B;
                    if (str != null) {
                        c0270fF2.Y(str);
                    }
                    c0270fF2.i0(aVar.f2411E);
                    c0270fF2.w0(aVar.f2412F);
                    c0270fF2.e0(aVar.f2413G);
                    c0270fF2.s0(aVar.f2414H);
                    c0270fF2.h0(aVar.f2415I, aVar.f2417K, aVar.f2419M, aVar.f2421O);
                    c0270fF2.v0(aVar.f2416J, aVar.f2418L, aVar.f2420N, aVar.f2422P);
                }
            }
            i10++;
            r3 = r3;
        }
    }

    private void l(int i2, int i3) {
        int iMin;
        C0270f.b bVar;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        C0270f.b bVar2 = C0270f.b.FIXED;
        getLayoutParams();
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                bVar = C0270f.b.WRAP_CONTENT;
            } else if (mode != 1073741824) {
                bVar = bVar2;
            } else {
                iMin = Math.min(this.f2394g, size) - paddingLeft;
                bVar = bVar2;
            }
            iMin = 0;
        } else {
            iMin = size;
            bVar = C0270f.b.WRAP_CONTENT;
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                bVar2 = C0270f.b.WRAP_CONTENT;
            } else if (mode2 == 1073741824) {
                size2 = Math.min(this.f2395h, size2) - paddingTop;
            }
            size2 = 0;
        } else {
            bVar2 = C0270f.b.WRAP_CONTENT;
        }
        this.f2391d.m0(0);
        this.f2391d.l0(0);
        this.f2391d.g0(bVar);
        this.f2391d.y0(iMin);
        this.f2391d.u0(bVar2);
        this.f2391d.b0(size2);
        this.f2391d.m0((this.f2392e - getPaddingLeft()) - getPaddingRight());
        this.f2391d.l0((this.f2393f - getPaddingTop()) - getPaddingBottom());
    }

    private void n() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (getChildAt(i2).isLayoutRequested()) {
                this.f2390c.clear();
                j();
                return;
            }
        }
    }

    private void o() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            getChildAt(i2);
        }
        int size = this.f2389b.size();
        if (size > 0) {
            for (int i3 = 0; i3 < size; i3++) {
                ((androidx.constraintlayout.widget.a) this.f2389b.get(i3)).d(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i2, layoutParams);
    }

    @Override // android.view.ViewGroup
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public Object c(int i2, Object obj) {
        if (i2 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap map = this.f2400m;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f2400m.get(str);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Object tag;
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f2 = i6;
                        float f3 = i7;
                        float f4 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f2, f3, f4, f3, paint);
                        float f5 = i7 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f4, f3, f4, f5, paint);
                        canvas.drawLine(f4, f5, f2, f5, paint);
                        canvas.drawLine(f2, f5, f2, f3, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f2, f3, f4, f5, paint);
                        canvas.drawLine(f2, f5, f4, f3, paint);
                    }
                }
            }
        }
    }

    public View e(int i2) {
        return (View) this.f2388a.get(i2);
    }

    public final C0270f f(View view) {
        if (view == this) {
            return this.f2391d;
        }
        if (view == null) {
            return null;
        }
        return ((a) view.getLayoutParams()).f2456l0;
    }

    public int getMaxHeight() {
        return this.f2395h;
    }

    public int getMaxWidth() {
        return this.f2394g;
    }

    public int getMinHeight() {
        return this.f2393f;
    }

    public int getMinWidth() {
        return this.f2392e;
    }

    public int getOptimizationLevel() {
        return this.f2391d.R0();
    }

    public void k(int i2, Object obj, Object obj2) {
        if (i2 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f2400m == null) {
                this.f2400m = new HashMap();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.f2400m.put(strSubstring, num);
        }
    }

    protected void m(String str) {
        this.f2391d.K0();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            a aVar = (a) childAt.getLayoutParams();
            C0270f c0270f = aVar.f2456l0;
            if ((childAt.getVisibility() != 8 || aVar.f2431Y || aVar.f2432Z || zIsInEditMode) && !aVar.f2434a0) {
                int iP = c0270f.p();
                int iQ = c0270f.q();
                childAt.layout(iP, iQ, c0270f.D() + iP, c0270f.r() + iQ);
            }
        }
        int size = this.f2389b.size();
        if (size > 0) {
            for (int i7 = 0; i7 < size; i7++) {
                ((androidx.constraintlayout.widget.a) this.f2389b.get(i7)).c(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0117 A[PHI: r11
  0x0117: PHI (r11v1 int) = (r11v0 int), (r11v10 int), (r11v10 int) binds: [B:38:0x00ca, B:54:0x010a, B:56:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r21, int r22) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 881
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        C0270f c0270fF = f(view);
        if ((view instanceof c) && !(c0270fF instanceof i)) {
            a aVar = (a) view.getLayoutParams();
            i iVar = new i();
            aVar.f2456l0 = iVar;
            aVar.f2431Y = true;
            iVar.M0(aVar.f2425S);
        }
        if (view instanceof androidx.constraintlayout.widget.a) {
            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) view;
            aVar2.f();
            ((a) view.getLayoutParams()).f2432Z = true;
            if (!this.f2389b.contains(aVar2)) {
                this.f2389b.add(aVar2);
            }
        }
        this.f2388a.put(view.getId(), view);
        this.f2396i = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f2388a.remove(view.getId());
        C0270f c0270fF = f(view);
        this.f2391d.L0(c0270fF);
        this.f2389b.remove(view);
        this.f2390c.remove(c0270fF);
        this.f2396i = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        this.f2396i = true;
        this.f2401n = -1;
        this.f2402o = -1;
        this.f2403p = -1;
        this.f2404q = -1;
        this.f2405r = 0;
        this.f2406s = 0;
    }

    public void setConstraintSet(b bVar) {
        this.f2398k = bVar;
    }

    @Override // android.view.View
    public void setId(int i2) {
        this.f2388a.remove(getId());
        super.setId(i2);
        this.f2388a.put(getId(), this);
    }

    public void setMaxHeight(int i2) {
        if (i2 == this.f2395h) {
            return;
        }
        this.f2395h = i2;
        requestLayout();
    }

    public void setMaxWidth(int i2) {
        if (i2 == this.f2394g) {
            return;
        }
        this.f2394g = i2;
        requestLayout();
    }

    public void setMinHeight(int i2) {
        if (i2 == this.f2393f) {
            return;
        }
        this.f2393f = i2;
        requestLayout();
    }

    public void setMinWidth(int i2) {
        if (i2 == this.f2392e) {
            return;
        }
        this.f2392e = i2;
        requestLayout();
    }

    public void setOptimizationLevel(int i2) {
        this.f2391d.c1(i2);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public static class a extends ViewGroup.MarginLayoutParams {

        /* renamed from: A, reason: collision with root package name */
        public float f2407A;

        /* renamed from: B, reason: collision with root package name */
        public String f2408B;

        /* renamed from: C, reason: collision with root package name */
        float f2409C;

        /* renamed from: D, reason: collision with root package name */
        int f2410D;

        /* renamed from: E, reason: collision with root package name */
        public float f2411E;

        /* renamed from: F, reason: collision with root package name */
        public float f2412F;

        /* renamed from: G, reason: collision with root package name */
        public int f2413G;

        /* renamed from: H, reason: collision with root package name */
        public int f2414H;

        /* renamed from: I, reason: collision with root package name */
        public int f2415I;

        /* renamed from: J, reason: collision with root package name */
        public int f2416J;

        /* renamed from: K, reason: collision with root package name */
        public int f2417K;

        /* renamed from: L, reason: collision with root package name */
        public int f2418L;

        /* renamed from: M, reason: collision with root package name */
        public int f2419M;

        /* renamed from: N, reason: collision with root package name */
        public int f2420N;

        /* renamed from: O, reason: collision with root package name */
        public float f2421O;

        /* renamed from: P, reason: collision with root package name */
        public float f2422P;

        /* renamed from: Q, reason: collision with root package name */
        public int f2423Q;

        /* renamed from: R, reason: collision with root package name */
        public int f2424R;

        /* renamed from: S, reason: collision with root package name */
        public int f2425S;

        /* renamed from: T, reason: collision with root package name */
        public boolean f2426T;

        /* renamed from: U, reason: collision with root package name */
        public boolean f2427U;

        /* renamed from: V, reason: collision with root package name */
        boolean f2428V;

        /* renamed from: W, reason: collision with root package name */
        boolean f2429W;

        /* renamed from: X, reason: collision with root package name */
        boolean f2430X;

        /* renamed from: Y, reason: collision with root package name */
        boolean f2431Y;

        /* renamed from: Z, reason: collision with root package name */
        boolean f2432Z;

        /* renamed from: a, reason: collision with root package name */
        public int f2433a;

        /* renamed from: a0, reason: collision with root package name */
        boolean f2434a0;

        /* renamed from: b, reason: collision with root package name */
        public int f2435b;

        /* renamed from: b0, reason: collision with root package name */
        int f2436b0;

        /* renamed from: c, reason: collision with root package name */
        public float f2437c;

        /* renamed from: c0, reason: collision with root package name */
        int f2438c0;

        /* renamed from: d, reason: collision with root package name */
        public int f2439d;

        /* renamed from: d0, reason: collision with root package name */
        int f2440d0;

        /* renamed from: e, reason: collision with root package name */
        public int f2441e;

        /* renamed from: e0, reason: collision with root package name */
        int f2442e0;

        /* renamed from: f, reason: collision with root package name */
        public int f2443f;

        /* renamed from: f0, reason: collision with root package name */
        int f2444f0;

        /* renamed from: g, reason: collision with root package name */
        public int f2445g;

        /* renamed from: g0, reason: collision with root package name */
        int f2446g0;

        /* renamed from: h, reason: collision with root package name */
        public int f2447h;

        /* renamed from: h0, reason: collision with root package name */
        float f2448h0;

        /* renamed from: i, reason: collision with root package name */
        public int f2449i;

        /* renamed from: i0, reason: collision with root package name */
        int f2450i0;

        /* renamed from: j, reason: collision with root package name */
        public int f2451j;

        /* renamed from: j0, reason: collision with root package name */
        int f2452j0;

        /* renamed from: k, reason: collision with root package name */
        public int f2453k;

        /* renamed from: k0, reason: collision with root package name */
        float f2454k0;

        /* renamed from: l, reason: collision with root package name */
        public int f2455l;

        /* renamed from: l0, reason: collision with root package name */
        C0270f f2456l0;

        /* renamed from: m, reason: collision with root package name */
        public int f2457m;

        /* renamed from: m0, reason: collision with root package name */
        public boolean f2458m0;

        /* renamed from: n, reason: collision with root package name */
        public int f2459n;

        /* renamed from: o, reason: collision with root package name */
        public float f2460o;

        /* renamed from: p, reason: collision with root package name */
        public int f2461p;

        /* renamed from: q, reason: collision with root package name */
        public int f2462q;

        /* renamed from: r, reason: collision with root package name */
        public int f2463r;

        /* renamed from: s, reason: collision with root package name */
        public int f2464s;

        /* renamed from: t, reason: collision with root package name */
        public int f2465t;

        /* renamed from: u, reason: collision with root package name */
        public int f2466u;

        /* renamed from: v, reason: collision with root package name */
        public int f2467v;

        /* renamed from: w, reason: collision with root package name */
        public int f2468w;

        /* renamed from: x, reason: collision with root package name */
        public int f2469x;

        /* renamed from: y, reason: collision with root package name */
        public int f2470y;

        /* renamed from: z, reason: collision with root package name */
        public float f2471z;

        /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$a$a, reason: collision with other inner class name */
        private static class C0027a {

            /* renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f2472a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f2472a = sparseIntArray;
                sparseIntArray.append(AbstractC0296c.f5813I, 8);
                sparseIntArray.append(AbstractC0296c.f5815J, 9);
                sparseIntArray.append(AbstractC0296c.f5819L, 10);
                sparseIntArray.append(AbstractC0296c.f5821M, 11);
                sparseIntArray.append(AbstractC0296c.f5831R, 12);
                sparseIntArray.append(AbstractC0296c.f5829Q, 13);
                sparseIntArray.append(AbstractC0296c.f5889q, 14);
                sparseIntArray.append(AbstractC0296c.f5887p, 15);
                sparseIntArray.append(AbstractC0296c.f5883n, 16);
                sparseIntArray.append(AbstractC0296c.f5891r, 2);
                sparseIntArray.append(AbstractC0296c.f5895t, 3);
                sparseIntArray.append(AbstractC0296c.f5893s, 4);
                sparseIntArray.append(AbstractC0296c.f5847Z, 49);
                sparseIntArray.append(AbstractC0296c.f5850a0, 50);
                sparseIntArray.append(AbstractC0296c.f5903x, 5);
                sparseIntArray.append(AbstractC0296c.f5905y, 6);
                sparseIntArray.append(AbstractC0296c.f5907z, 7);
                sparseIntArray.append(AbstractC0296c.f5852b, 1);
                sparseIntArray.append(AbstractC0296c.f5823N, 17);
                sparseIntArray.append(AbstractC0296c.f5825O, 18);
                sparseIntArray.append(AbstractC0296c.f5901w, 19);
                sparseIntArray.append(AbstractC0296c.f5899v, 20);
                sparseIntArray.append(AbstractC0296c.f5859d0, 21);
                sparseIntArray.append(AbstractC0296c.f5868g0, 22);
                sparseIntArray.append(AbstractC0296c.f5862e0, 23);
                sparseIntArray.append(AbstractC0296c.f5853b0, 24);
                sparseIntArray.append(AbstractC0296c.f5865f0, 25);
                sparseIntArray.append(AbstractC0296c.f5856c0, 26);
                sparseIntArray.append(AbstractC0296c.f5805E, 29);
                sparseIntArray.append(AbstractC0296c.f5833S, 30);
                sparseIntArray.append(AbstractC0296c.f5897u, 44);
                sparseIntArray.append(AbstractC0296c.f5809G, 45);
                sparseIntArray.append(AbstractC0296c.f5837U, 46);
                sparseIntArray.append(AbstractC0296c.f5807F, 47);
                sparseIntArray.append(AbstractC0296c.f5835T, 48);
                sparseIntArray.append(AbstractC0296c.f5879l, 27);
                sparseIntArray.append(AbstractC0296c.f5877k, 28);
                sparseIntArray.append(AbstractC0296c.f5839V, 31);
                sparseIntArray.append(AbstractC0296c.f5797A, 32);
                sparseIntArray.append(AbstractC0296c.f5843X, 33);
                sparseIntArray.append(AbstractC0296c.f5841W, 34);
                sparseIntArray.append(AbstractC0296c.f5845Y, 35);
                sparseIntArray.append(AbstractC0296c.f5801C, 36);
                sparseIntArray.append(AbstractC0296c.f5799B, 37);
                sparseIntArray.append(AbstractC0296c.f5803D, 38);
                sparseIntArray.append(AbstractC0296c.f5811H, 39);
                sparseIntArray.append(AbstractC0296c.f5827P, 40);
                sparseIntArray.append(AbstractC0296c.f5817K, 41);
                sparseIntArray.append(AbstractC0296c.f5885o, 42);
                sparseIntArray.append(AbstractC0296c.f5881m, 43);
            }
        }

        public a(Context context, AttributeSet attributeSet) throws NumberFormatException {
            int i2;
            super(context, attributeSet);
            this.f2433a = -1;
            this.f2435b = -1;
            this.f2437c = -1.0f;
            this.f2439d = -1;
            this.f2441e = -1;
            this.f2443f = -1;
            this.f2445g = -1;
            this.f2447h = -1;
            this.f2449i = -1;
            this.f2451j = -1;
            this.f2453k = -1;
            this.f2455l = -1;
            this.f2457m = -1;
            this.f2459n = 0;
            this.f2460o = 0.0f;
            this.f2461p = -1;
            this.f2462q = -1;
            this.f2463r = -1;
            this.f2464s = -1;
            this.f2465t = -1;
            this.f2466u = -1;
            this.f2467v = -1;
            this.f2468w = -1;
            this.f2469x = -1;
            this.f2470y = -1;
            this.f2471z = 0.5f;
            this.f2407A = 0.5f;
            this.f2408B = null;
            this.f2409C = 0.0f;
            this.f2410D = 1;
            this.f2411E = -1.0f;
            this.f2412F = -1.0f;
            this.f2413G = 0;
            this.f2414H = 0;
            this.f2415I = 0;
            this.f2416J = 0;
            this.f2417K = 0;
            this.f2418L = 0;
            this.f2419M = 0;
            this.f2420N = 0;
            this.f2421O = 1.0f;
            this.f2422P = 1.0f;
            this.f2423Q = -1;
            this.f2424R = -1;
            this.f2425S = -1;
            this.f2426T = false;
            this.f2427U = false;
            this.f2428V = true;
            this.f2429W = true;
            this.f2430X = false;
            this.f2431Y = false;
            this.f2432Z = false;
            this.f2434a0 = false;
            this.f2436b0 = -1;
            this.f2438c0 = -1;
            this.f2440d0 = -1;
            this.f2442e0 = -1;
            this.f2444f0 = -1;
            this.f2446g0 = -1;
            this.f2448h0 = 0.5f;
            this.f2456l0 = new C0270f();
            this.f2458m0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0296c.f5849a);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                int i4 = C0027a.f2472a.get(index);
                switch (i4) {
                    case 1:
                        this.f2425S = typedArrayObtainStyledAttributes.getInt(index, this.f2425S);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f2457m);
                        this.f2457m = resourceId;
                        if (resourceId == -1) {
                            this.f2457m = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f2459n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2459n);
                        break;
                    case 4:
                        float f2 = typedArrayObtainStyledAttributes.getFloat(index, this.f2460o) % 360.0f;
                        this.f2460o = f2;
                        if (f2 < 0.0f) {
                            this.f2460o = (360.0f - f2) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f2433a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2433a);
                        break;
                    case 6:
                        this.f2435b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2435b);
                        break;
                    case 7:
                        this.f2437c = typedArrayObtainStyledAttributes.getFloat(index, this.f2437c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2439d);
                        this.f2439d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f2439d = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2441e);
                        this.f2441e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f2441e = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2443f);
                        this.f2443f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f2443f = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2445g);
                        this.f2445g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f2445g = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2447h);
                        this.f2447h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f2447h = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2449i);
                        this.f2449i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f2449i = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2451j);
                        this.f2451j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f2451j = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2453k);
                        this.f2453k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f2453k = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2455l);
                        this.f2455l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f2455l = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2461p);
                        this.f2461p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f2461p = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2462q);
                        this.f2462q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f2462q = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2463r);
                        this.f2463r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f2463r = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2464s);
                        this.f2464s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f2464s = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f2465t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2465t);
                        break;
                    case 22:
                        this.f2466u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2466u);
                        break;
                    case 23:
                        this.f2467v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2467v);
                        break;
                    case 24:
                        this.f2468w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2468w);
                        break;
                    case 25:
                        this.f2469x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2469x);
                        break;
                    case 26:
                        this.f2470y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2470y);
                        break;
                    case 27:
                        this.f2426T = typedArrayObtainStyledAttributes.getBoolean(index, this.f2426T);
                        break;
                    case 28:
                        this.f2427U = typedArrayObtainStyledAttributes.getBoolean(index, this.f2427U);
                        break;
                    case 29:
                        this.f2471z = typedArrayObtainStyledAttributes.getFloat(index, this.f2471z);
                        break;
                    case 30:
                        this.f2407A = typedArrayObtainStyledAttributes.getFloat(index, this.f2407A);
                        break;
                    case 31:
                        int i5 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f2415I = i5;
                        if (i5 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        int i6 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f2416J = i6;
                        if (i6 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.f2417K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2417K);
                            break;
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f2417K) == -2) {
                                this.f2417K = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.f2419M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2419M);
                            break;
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f2419M) == -2) {
                                this.f2419M = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.f2421O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f2421O));
                        break;
                    case 36:
                        try {
                            this.f2418L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2418L);
                            break;
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f2418L) == -2) {
                                this.f2418L = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.f2420N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2420N);
                            break;
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f2420N) == -2) {
                                this.f2420N = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.f2422P = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f2422P));
                        break;
                    default:
                        switch (i4) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.f2408B = string;
                                this.f2409C = Float.NaN;
                                this.f2410D = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.f2408B.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i2 = 0;
                                    } else {
                                        String strSubstring = this.f2408B.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.f2410D = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.f2410D = 1;
                                        }
                                        i2 = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.f2408B.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = this.f2408B.substring(i2);
                                        if (strSubstring2.length() > 0) {
                                            this.f2409C = Float.parseFloat(strSubstring2);
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        String strSubstring3 = this.f2408B.substring(i2, iIndexOf2);
                                        String strSubstring4 = this.f2408B.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                            break;
                                        } else {
                                            try {
                                                float f3 = Float.parseFloat(strSubstring3);
                                                float f4 = Float.parseFloat(strSubstring4);
                                                if (f3 <= 0.0f || f4 <= 0.0f) {
                                                    break;
                                                } else if (this.f2410D == 1) {
                                                    this.f2409C = Math.abs(f4 / f3);
                                                    break;
                                                } else {
                                                    this.f2409C = Math.abs(f3 / f4);
                                                    break;
                                                }
                                            } catch (NumberFormatException unused5) {
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                                break;
                            case 45:
                                this.f2411E = typedArrayObtainStyledAttributes.getFloat(index, this.f2411E);
                                break;
                            case 46:
                                this.f2412F = typedArrayObtainStyledAttributes.getFloat(index, this.f2412F);
                                break;
                            case 47:
                                this.f2413G = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f2414H = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f2423Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2423Q);
                                break;
                            case 50:
                                this.f2424R = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2424R);
                                break;
                        }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public void a() {
            this.f2431Y = false;
            this.f2428V = true;
            this.f2429W = true;
            int i2 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i2 == -2 && this.f2426T) {
                this.f2428V = false;
                this.f2415I = 1;
            }
            int i3 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i3 == -2 && this.f2427U) {
                this.f2429W = false;
                this.f2416J = 1;
            }
            if (i2 == 0 || i2 == -1) {
                this.f2428V = false;
                if (i2 == 0 && this.f2415I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f2426T = true;
                }
            }
            if (i3 == 0 || i3 == -1) {
                this.f2429W = false;
                if (i3 == 0 && this.f2416J == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f2427U = true;
                }
            }
            if (this.f2437c == -1.0f && this.f2433a == -1 && this.f2435b == -1) {
                return;
            }
            this.f2431Y = true;
            this.f2428V = true;
            this.f2429W = true;
            if (!(this.f2456l0 instanceof i)) {
                this.f2456l0 = new i();
            }
            ((i) this.f2456l0).M0(this.f2425S);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void resolveLayoutDirection(int r7) {
            /*
                Method dump skipped, instructions count: 256
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.a.resolveLayoutDirection(int):void");
        }

        public a(int i2, int i3) {
            super(i2, i3);
            this.f2433a = -1;
            this.f2435b = -1;
            this.f2437c = -1.0f;
            this.f2439d = -1;
            this.f2441e = -1;
            this.f2443f = -1;
            this.f2445g = -1;
            this.f2447h = -1;
            this.f2449i = -1;
            this.f2451j = -1;
            this.f2453k = -1;
            this.f2455l = -1;
            this.f2457m = -1;
            this.f2459n = 0;
            this.f2460o = 0.0f;
            this.f2461p = -1;
            this.f2462q = -1;
            this.f2463r = -1;
            this.f2464s = -1;
            this.f2465t = -1;
            this.f2466u = -1;
            this.f2467v = -1;
            this.f2468w = -1;
            this.f2469x = -1;
            this.f2470y = -1;
            this.f2471z = 0.5f;
            this.f2407A = 0.5f;
            this.f2408B = null;
            this.f2409C = 0.0f;
            this.f2410D = 1;
            this.f2411E = -1.0f;
            this.f2412F = -1.0f;
            this.f2413G = 0;
            this.f2414H = 0;
            this.f2415I = 0;
            this.f2416J = 0;
            this.f2417K = 0;
            this.f2418L = 0;
            this.f2419M = 0;
            this.f2420N = 0;
            this.f2421O = 1.0f;
            this.f2422P = 1.0f;
            this.f2423Q = -1;
            this.f2424R = -1;
            this.f2425S = -1;
            this.f2426T = false;
            this.f2427U = false;
            this.f2428V = true;
            this.f2429W = true;
            this.f2430X = false;
            this.f2431Y = false;
            this.f2432Z = false;
            this.f2434a0 = false;
            this.f2436b0 = -1;
            this.f2438c0 = -1;
            this.f2440d0 = -1;
            this.f2442e0 = -1;
            this.f2444f0 = -1;
            this.f2446g0 = -1;
            this.f2448h0 = 0.5f;
            this.f2456l0 = new C0270f();
            this.f2458m0 = false;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2433a = -1;
            this.f2435b = -1;
            this.f2437c = -1.0f;
            this.f2439d = -1;
            this.f2441e = -1;
            this.f2443f = -1;
            this.f2445g = -1;
            this.f2447h = -1;
            this.f2449i = -1;
            this.f2451j = -1;
            this.f2453k = -1;
            this.f2455l = -1;
            this.f2457m = -1;
            this.f2459n = 0;
            this.f2460o = 0.0f;
            this.f2461p = -1;
            this.f2462q = -1;
            this.f2463r = -1;
            this.f2464s = -1;
            this.f2465t = -1;
            this.f2466u = -1;
            this.f2467v = -1;
            this.f2468w = -1;
            this.f2469x = -1;
            this.f2470y = -1;
            this.f2471z = 0.5f;
            this.f2407A = 0.5f;
            this.f2408B = null;
            this.f2409C = 0.0f;
            this.f2410D = 1;
            this.f2411E = -1.0f;
            this.f2412F = -1.0f;
            this.f2413G = 0;
            this.f2414H = 0;
            this.f2415I = 0;
            this.f2416J = 0;
            this.f2417K = 0;
            this.f2418L = 0;
            this.f2419M = 0;
            this.f2420N = 0;
            this.f2421O = 1.0f;
            this.f2422P = 1.0f;
            this.f2423Q = -1;
            this.f2424R = -1;
            this.f2425S = -1;
            this.f2426T = false;
            this.f2427U = false;
            this.f2428V = true;
            this.f2429W = true;
            this.f2430X = false;
            this.f2431Y = false;
            this.f2432Z = false;
            this.f2434a0 = false;
            this.f2436b0 = -1;
            this.f2438c0 = -1;
            this.f2440d0 = -1;
            this.f2442e0 = -1;
            this.f2444f0 = -1;
            this.f2446g0 = -1;
            this.f2448h0 = 0.5f;
            this.f2456l0 = new C0270f();
            this.f2458m0 = false;
        }
    }
}
