package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import o.AbstractC0295b;
import o.AbstractC0296c;
import o.C0294a;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f2479b = {0, 4, 8};

    /* renamed from: c, reason: collision with root package name */
    private static SparseIntArray f2480c;

    /* renamed from: a, reason: collision with root package name */
    private HashMap f2481a = new HashMap();

    /* renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    private static class C0028b {

        /* renamed from: A, reason: collision with root package name */
        public int f2482A;

        /* renamed from: B, reason: collision with root package name */
        public int f2483B;

        /* renamed from: C, reason: collision with root package name */
        public int f2484C;

        /* renamed from: D, reason: collision with root package name */
        public int f2485D;

        /* renamed from: E, reason: collision with root package name */
        public int f2486E;

        /* renamed from: F, reason: collision with root package name */
        public int f2487F;

        /* renamed from: G, reason: collision with root package name */
        public int f2488G;

        /* renamed from: H, reason: collision with root package name */
        public int f2489H;

        /* renamed from: I, reason: collision with root package name */
        public int f2490I;

        /* renamed from: J, reason: collision with root package name */
        public int f2491J;

        /* renamed from: K, reason: collision with root package name */
        public int f2492K;

        /* renamed from: L, reason: collision with root package name */
        public int f2493L;

        /* renamed from: M, reason: collision with root package name */
        public int f2494M;

        /* renamed from: N, reason: collision with root package name */
        public int f2495N;

        /* renamed from: O, reason: collision with root package name */
        public int f2496O;

        /* renamed from: P, reason: collision with root package name */
        public int f2497P;

        /* renamed from: Q, reason: collision with root package name */
        public float f2498Q;

        /* renamed from: R, reason: collision with root package name */
        public float f2499R;

        /* renamed from: S, reason: collision with root package name */
        public int f2500S;

        /* renamed from: T, reason: collision with root package name */
        public int f2501T;

        /* renamed from: U, reason: collision with root package name */
        public float f2502U;

        /* renamed from: V, reason: collision with root package name */
        public boolean f2503V;

        /* renamed from: W, reason: collision with root package name */
        public float f2504W;

        /* renamed from: X, reason: collision with root package name */
        public float f2505X;

        /* renamed from: Y, reason: collision with root package name */
        public float f2506Y;

        /* renamed from: Z, reason: collision with root package name */
        public float f2507Z;

        /* renamed from: a, reason: collision with root package name */
        boolean f2508a;

        /* renamed from: a0, reason: collision with root package name */
        public float f2509a0;

        /* renamed from: b, reason: collision with root package name */
        public int f2510b;

        /* renamed from: b0, reason: collision with root package name */
        public float f2511b0;

        /* renamed from: c, reason: collision with root package name */
        public int f2512c;

        /* renamed from: c0, reason: collision with root package name */
        public float f2513c0;

        /* renamed from: d, reason: collision with root package name */
        int f2514d;

        /* renamed from: d0, reason: collision with root package name */
        public float f2515d0;

        /* renamed from: e, reason: collision with root package name */
        public int f2516e;

        /* renamed from: e0, reason: collision with root package name */
        public float f2517e0;

        /* renamed from: f, reason: collision with root package name */
        public int f2518f;

        /* renamed from: f0, reason: collision with root package name */
        public float f2519f0;

        /* renamed from: g, reason: collision with root package name */
        public float f2520g;

        /* renamed from: g0, reason: collision with root package name */
        public float f2521g0;

        /* renamed from: h, reason: collision with root package name */
        public int f2522h;

        /* renamed from: h0, reason: collision with root package name */
        public boolean f2523h0;

        /* renamed from: i, reason: collision with root package name */
        public int f2524i;

        /* renamed from: i0, reason: collision with root package name */
        public boolean f2525i0;

        /* renamed from: j, reason: collision with root package name */
        public int f2526j;

        /* renamed from: j0, reason: collision with root package name */
        public int f2527j0;

        /* renamed from: k, reason: collision with root package name */
        public int f2528k;

        /* renamed from: k0, reason: collision with root package name */
        public int f2529k0;

        /* renamed from: l, reason: collision with root package name */
        public int f2530l;

        /* renamed from: l0, reason: collision with root package name */
        public int f2531l0;

        /* renamed from: m, reason: collision with root package name */
        public int f2532m;

        /* renamed from: m0, reason: collision with root package name */
        public int f2533m0;

        /* renamed from: n, reason: collision with root package name */
        public int f2534n;

        /* renamed from: n0, reason: collision with root package name */
        public int f2535n0;

        /* renamed from: o, reason: collision with root package name */
        public int f2536o;

        /* renamed from: o0, reason: collision with root package name */
        public int f2537o0;

        /* renamed from: p, reason: collision with root package name */
        public int f2538p;

        /* renamed from: p0, reason: collision with root package name */
        public float f2539p0;

        /* renamed from: q, reason: collision with root package name */
        public int f2540q;

        /* renamed from: q0, reason: collision with root package name */
        public float f2541q0;

        /* renamed from: r, reason: collision with root package name */
        public int f2542r;

        /* renamed from: r0, reason: collision with root package name */
        public boolean f2543r0;

        /* renamed from: s, reason: collision with root package name */
        public int f2544s;

        /* renamed from: s0, reason: collision with root package name */
        public int f2545s0;

        /* renamed from: t, reason: collision with root package name */
        public int f2546t;

        /* renamed from: t0, reason: collision with root package name */
        public int f2547t0;

        /* renamed from: u, reason: collision with root package name */
        public float f2548u;

        /* renamed from: u0, reason: collision with root package name */
        public int[] f2549u0;

        /* renamed from: v, reason: collision with root package name */
        public float f2550v;

        /* renamed from: v0, reason: collision with root package name */
        public String f2551v0;

        /* renamed from: w, reason: collision with root package name */
        public String f2552w;

        /* renamed from: x, reason: collision with root package name */
        public int f2553x;

        /* renamed from: y, reason: collision with root package name */
        public int f2554y;

        /* renamed from: z, reason: collision with root package name */
        public float f2555z;

        private C0028b() {
            this.f2508a = false;
            this.f2516e = -1;
            this.f2518f = -1;
            this.f2520g = -1.0f;
            this.f2522h = -1;
            this.f2524i = -1;
            this.f2526j = -1;
            this.f2528k = -1;
            this.f2530l = -1;
            this.f2532m = -1;
            this.f2534n = -1;
            this.f2536o = -1;
            this.f2538p = -1;
            this.f2540q = -1;
            this.f2542r = -1;
            this.f2544s = -1;
            this.f2546t = -1;
            this.f2548u = 0.5f;
            this.f2550v = 0.5f;
            this.f2552w = null;
            this.f2553x = -1;
            this.f2554y = 0;
            this.f2555z = 0.0f;
            this.f2482A = -1;
            this.f2483B = -1;
            this.f2484C = -1;
            this.f2485D = -1;
            this.f2486E = -1;
            this.f2487F = -1;
            this.f2488G = -1;
            this.f2489H = -1;
            this.f2490I = -1;
            this.f2491J = 0;
            this.f2492K = -1;
            this.f2493L = -1;
            this.f2494M = -1;
            this.f2495N = -1;
            this.f2496O = -1;
            this.f2497P = -1;
            this.f2498Q = 0.0f;
            this.f2499R = 0.0f;
            this.f2500S = 0;
            this.f2501T = 0;
            this.f2502U = 1.0f;
            this.f2503V = false;
            this.f2504W = 0.0f;
            this.f2505X = 0.0f;
            this.f2506Y = 0.0f;
            this.f2507Z = 0.0f;
            this.f2509a0 = 1.0f;
            this.f2511b0 = 1.0f;
            this.f2513c0 = Float.NaN;
            this.f2515d0 = Float.NaN;
            this.f2517e0 = 0.0f;
            this.f2519f0 = 0.0f;
            this.f2521g0 = 0.0f;
            this.f2523h0 = false;
            this.f2525i0 = false;
            this.f2527j0 = 0;
            this.f2529k0 = 0;
            this.f2531l0 = -1;
            this.f2533m0 = -1;
            this.f2535n0 = -1;
            this.f2537o0 = -1;
            this.f2539p0 = 1.0f;
            this.f2541q0 = 1.0f;
            this.f2543r0 = false;
            this.f2545s0 = -1;
            this.f2547t0 = -1;
        }

        public void a(ConstraintLayout.a aVar) {
            aVar.f2439d = this.f2522h;
            aVar.f2441e = this.f2524i;
            aVar.f2443f = this.f2526j;
            aVar.f2445g = this.f2528k;
            aVar.f2447h = this.f2530l;
            aVar.f2449i = this.f2532m;
            aVar.f2451j = this.f2534n;
            aVar.f2453k = this.f2536o;
            aVar.f2455l = this.f2538p;
            aVar.f2461p = this.f2540q;
            aVar.f2462q = this.f2542r;
            aVar.f2463r = this.f2544s;
            aVar.f2464s = this.f2546t;
            ((ViewGroup.MarginLayoutParams) aVar).leftMargin = this.f2485D;
            ((ViewGroup.MarginLayoutParams) aVar).rightMargin = this.f2486E;
            ((ViewGroup.MarginLayoutParams) aVar).topMargin = this.f2487F;
            ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = this.f2488G;
            aVar.f2469x = this.f2497P;
            aVar.f2470y = this.f2496O;
            aVar.f2471z = this.f2548u;
            aVar.f2407A = this.f2550v;
            aVar.f2457m = this.f2553x;
            aVar.f2459n = this.f2554y;
            aVar.f2460o = this.f2555z;
            aVar.f2408B = this.f2552w;
            aVar.f2423Q = this.f2482A;
            aVar.f2424R = this.f2483B;
            aVar.f2412F = this.f2498Q;
            aVar.f2411E = this.f2499R;
            aVar.f2414H = this.f2501T;
            aVar.f2413G = this.f2500S;
            aVar.f2426T = this.f2523h0;
            aVar.f2427U = this.f2525i0;
            aVar.f2415I = this.f2527j0;
            aVar.f2416J = this.f2529k0;
            aVar.f2419M = this.f2531l0;
            aVar.f2420N = this.f2533m0;
            aVar.f2417K = this.f2535n0;
            aVar.f2418L = this.f2537o0;
            aVar.f2421O = this.f2539p0;
            aVar.f2422P = this.f2541q0;
            aVar.f2425S = this.f2484C;
            aVar.f2437c = this.f2520g;
            aVar.f2433a = this.f2516e;
            aVar.f2435b = this.f2518f;
            ((ViewGroup.MarginLayoutParams) aVar).width = this.f2510b;
            ((ViewGroup.MarginLayoutParams) aVar).height = this.f2512c;
            aVar.setMarginStart(this.f2490I);
            aVar.setMarginEnd(this.f2489H);
            aVar.a();
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0028b clone() {
            C0028b c0028b = new C0028b();
            c0028b.f2508a = this.f2508a;
            c0028b.f2510b = this.f2510b;
            c0028b.f2512c = this.f2512c;
            c0028b.f2516e = this.f2516e;
            c0028b.f2518f = this.f2518f;
            c0028b.f2520g = this.f2520g;
            c0028b.f2522h = this.f2522h;
            c0028b.f2524i = this.f2524i;
            c0028b.f2526j = this.f2526j;
            c0028b.f2528k = this.f2528k;
            c0028b.f2530l = this.f2530l;
            c0028b.f2532m = this.f2532m;
            c0028b.f2534n = this.f2534n;
            c0028b.f2536o = this.f2536o;
            c0028b.f2538p = this.f2538p;
            c0028b.f2540q = this.f2540q;
            c0028b.f2542r = this.f2542r;
            c0028b.f2544s = this.f2544s;
            c0028b.f2546t = this.f2546t;
            c0028b.f2548u = this.f2548u;
            c0028b.f2550v = this.f2550v;
            c0028b.f2552w = this.f2552w;
            c0028b.f2482A = this.f2482A;
            c0028b.f2483B = this.f2483B;
            c0028b.f2548u = this.f2548u;
            c0028b.f2548u = this.f2548u;
            c0028b.f2548u = this.f2548u;
            c0028b.f2548u = this.f2548u;
            c0028b.f2548u = this.f2548u;
            c0028b.f2484C = this.f2484C;
            c0028b.f2485D = this.f2485D;
            c0028b.f2486E = this.f2486E;
            c0028b.f2487F = this.f2487F;
            c0028b.f2488G = this.f2488G;
            c0028b.f2489H = this.f2489H;
            c0028b.f2490I = this.f2490I;
            c0028b.f2491J = this.f2491J;
            c0028b.f2492K = this.f2492K;
            c0028b.f2493L = this.f2493L;
            c0028b.f2494M = this.f2494M;
            c0028b.f2495N = this.f2495N;
            c0028b.f2496O = this.f2496O;
            c0028b.f2497P = this.f2497P;
            c0028b.f2498Q = this.f2498Q;
            c0028b.f2499R = this.f2499R;
            c0028b.f2500S = this.f2500S;
            c0028b.f2501T = this.f2501T;
            c0028b.f2502U = this.f2502U;
            c0028b.f2503V = this.f2503V;
            c0028b.f2504W = this.f2504W;
            c0028b.f2505X = this.f2505X;
            c0028b.f2506Y = this.f2506Y;
            c0028b.f2507Z = this.f2507Z;
            c0028b.f2509a0 = this.f2509a0;
            c0028b.f2511b0 = this.f2511b0;
            c0028b.f2513c0 = this.f2513c0;
            c0028b.f2515d0 = this.f2515d0;
            c0028b.f2517e0 = this.f2517e0;
            c0028b.f2519f0 = this.f2519f0;
            c0028b.f2521g0 = this.f2521g0;
            c0028b.f2523h0 = this.f2523h0;
            c0028b.f2525i0 = this.f2525i0;
            c0028b.f2527j0 = this.f2527j0;
            c0028b.f2529k0 = this.f2529k0;
            c0028b.f2531l0 = this.f2531l0;
            c0028b.f2533m0 = this.f2533m0;
            c0028b.f2535n0 = this.f2535n0;
            c0028b.f2537o0 = this.f2537o0;
            c0028b.f2539p0 = this.f2539p0;
            c0028b.f2541q0 = this.f2541q0;
            c0028b.f2545s0 = this.f2545s0;
            c0028b.f2547t0 = this.f2547t0;
            int[] iArr = this.f2549u0;
            if (iArr != null) {
                c0028b.f2549u0 = Arrays.copyOf(iArr, iArr.length);
            }
            c0028b.f2553x = this.f2553x;
            c0028b.f2554y = this.f2554y;
            c0028b.f2555z = this.f2555z;
            c0028b.f2543r0 = this.f2543r0;
            return c0028b;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2480c = sparseIntArray;
        sparseIntArray.append(AbstractC0296c.f5872h1, 25);
        f2480c.append(AbstractC0296c.i1, 26);
        f2480c.append(AbstractC0296c.k1, 29);
        f2480c.append(AbstractC0296c.l1, 30);
        f2480c.append(AbstractC0296c.q1, 36);
        f2480c.append(AbstractC0296c.p1, 35);
        f2480c.append(AbstractC0296c.f5828P0, 4);
        f2480c.append(AbstractC0296c.f5826O0, 3);
        f2480c.append(AbstractC0296c.f5822M0, 1);
        f2480c.append(AbstractC0296c.y1, 6);
        f2480c.append(AbstractC0296c.z1, 7);
        f2480c.append(AbstractC0296c.f5842W0, 17);
        f2480c.append(AbstractC0296c.f5844X0, 18);
        f2480c.append(AbstractC0296c.f5846Y0, 19);
        f2480c.append(AbstractC0296c.f5878k0, 27);
        f2480c.append(AbstractC0296c.m1, 32);
        f2480c.append(AbstractC0296c.n1, 33);
        f2480c.append(AbstractC0296c.f5840V0, 10);
        f2480c.append(AbstractC0296c.f5838U0, 9);
        f2480c.append(AbstractC0296c.C1, 13);
        f2480c.append(AbstractC0296c.F1, 16);
        f2480c.append(AbstractC0296c.D1, 14);
        f2480c.append(AbstractC0296c.A1, 11);
        f2480c.append(AbstractC0296c.E1, 15);
        f2480c.append(AbstractC0296c.B1, 12);
        f2480c.append(AbstractC0296c.t1, 40);
        f2480c.append(AbstractC0296c.f5866f1, 39);
        f2480c.append(AbstractC0296c.f5863e1, 41);
        f2480c.append(AbstractC0296c.s1, 42);
        f2480c.append(AbstractC0296c.f5860d1, 20);
        f2480c.append(AbstractC0296c.r1, 37);
        f2480c.append(AbstractC0296c.f5836T0, 5);
        f2480c.append(AbstractC0296c.f5869g1, 75);
        f2480c.append(AbstractC0296c.o1, 75);
        f2480c.append(AbstractC0296c.j1, 75);
        f2480c.append(AbstractC0296c.f5824N0, 75);
        f2480c.append(AbstractC0296c.f5820L0, 75);
        f2480c.append(AbstractC0296c.f5888p0, 24);
        f2480c.append(AbstractC0296c.f5892r0, 28);
        f2480c.append(AbstractC0296c.f5804D0, 31);
        f2480c.append(AbstractC0296c.f5806E0, 8);
        f2480c.append(AbstractC0296c.f5890q0, 34);
        f2480c.append(AbstractC0296c.f5894s0, 2);
        f2480c.append(AbstractC0296c.f5884n0, 23);
        f2480c.append(AbstractC0296c.f5886o0, 21);
        f2480c.append(AbstractC0296c.f5882m0, 22);
        f2480c.append(AbstractC0296c.f5896t0, 43);
        f2480c.append(AbstractC0296c.f5810G0, 44);
        f2480c.append(AbstractC0296c.f5800B0, 45);
        f2480c.append(AbstractC0296c.f5802C0, 46);
        f2480c.append(AbstractC0296c.f5798A0, 60);
        f2480c.append(AbstractC0296c.f5906y0, 47);
        f2480c.append(AbstractC0296c.f5908z0, 48);
        f2480c.append(AbstractC0296c.f5898u0, 49);
        f2480c.append(AbstractC0296c.f5900v0, 50);
        f2480c.append(AbstractC0296c.f5902w0, 51);
        f2480c.append(AbstractC0296c.f5904x0, 52);
        f2480c.append(AbstractC0296c.f5808F0, 53);
        f2480c.append(AbstractC0296c.u1, 54);
        f2480c.append(AbstractC0296c.f5848Z0, 55);
        f2480c.append(AbstractC0296c.v1, 56);
        f2480c.append(AbstractC0296c.f5851a1, 57);
        f2480c.append(AbstractC0296c.w1, 58);
        f2480c.append(AbstractC0296c.f5854b1, 59);
        f2480c.append(AbstractC0296c.f5830Q0, 61);
        f2480c.append(AbstractC0296c.f5834S0, 62);
        f2480c.append(AbstractC0296c.f5832R0, 63);
        f2480c.append(AbstractC0296c.f5880l0, 38);
        f2480c.append(AbstractC0296c.x1, 69);
        f2480c.append(AbstractC0296c.f5857c1, 70);
        f2480c.append(AbstractC0296c.f5816J0, 71);
        f2480c.append(AbstractC0296c.f5814I0, 72);
        f2480c.append(AbstractC0296c.f5818K0, 73);
        f2480c.append(AbstractC0296c.f5812H0, 74);
    }

    private int[] b(View view, String str) throws IllegalAccessException, IllegalArgumentException {
        int iIntValue;
        Object objC;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < strArrSplit.length) {
            String strTrim = strArrSplit[i2].trim();
            try {
                iIntValue = AbstractC0295b.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objC = ((ConstraintLayout) view.getParent()).c(0, strTrim)) != null && (objC instanceof Integer)) {
                iIntValue = ((Integer) objC).intValue();
            }
            iArr[i3] = iIntValue;
            i2++;
            i3++;
        }
        return i3 != strArrSplit.length ? Arrays.copyOf(iArr, i3) : iArr;
    }

    private C0028b c(Context context, AttributeSet attributeSet) {
        C0028b c0028b = new C0028b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0296c.f5876j0);
        f(c0028b, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return c0028b;
    }

    private static int e(TypedArray typedArray, int i2, int i3) {
        int resourceId = typedArray.getResourceId(i2, i3);
        return resourceId == -1 ? typedArray.getInt(i2, -1) : resourceId;
    }

    private void f(C0028b c0028b, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArray.getIndex(i2);
            int i3 = f2480c.get(index);
            switch (i3) {
                case 1:
                    c0028b.f2538p = e(typedArray, index, c0028b.f2538p);
                    break;
                case 2:
                    c0028b.f2488G = typedArray.getDimensionPixelSize(index, c0028b.f2488G);
                    break;
                case 3:
                    c0028b.f2536o = e(typedArray, index, c0028b.f2536o);
                    break;
                case 4:
                    c0028b.f2534n = e(typedArray, index, c0028b.f2534n);
                    break;
                case 5:
                    c0028b.f2552w = typedArray.getString(index);
                    break;
                case 6:
                    c0028b.f2482A = typedArray.getDimensionPixelOffset(index, c0028b.f2482A);
                    break;
                case 7:
                    c0028b.f2483B = typedArray.getDimensionPixelOffset(index, c0028b.f2483B);
                    break;
                case 8:
                    c0028b.f2489H = typedArray.getDimensionPixelSize(index, c0028b.f2489H);
                    break;
                case 9:
                    c0028b.f2546t = e(typedArray, index, c0028b.f2546t);
                    break;
                case 10:
                    c0028b.f2544s = e(typedArray, index, c0028b.f2544s);
                    break;
                case 11:
                    c0028b.f2495N = typedArray.getDimensionPixelSize(index, c0028b.f2495N);
                    break;
                case 12:
                    c0028b.f2496O = typedArray.getDimensionPixelSize(index, c0028b.f2496O);
                    break;
                case 13:
                    c0028b.f2492K = typedArray.getDimensionPixelSize(index, c0028b.f2492K);
                    break;
                case 14:
                    c0028b.f2494M = typedArray.getDimensionPixelSize(index, c0028b.f2494M);
                    break;
                case 15:
                    c0028b.f2497P = typedArray.getDimensionPixelSize(index, c0028b.f2497P);
                    break;
                case 16:
                    c0028b.f2493L = typedArray.getDimensionPixelSize(index, c0028b.f2493L);
                    break;
                case 17:
                    c0028b.f2516e = typedArray.getDimensionPixelOffset(index, c0028b.f2516e);
                    break;
                case 18:
                    c0028b.f2518f = typedArray.getDimensionPixelOffset(index, c0028b.f2518f);
                    break;
                case 19:
                    c0028b.f2520g = typedArray.getFloat(index, c0028b.f2520g);
                    break;
                case 20:
                    c0028b.f2548u = typedArray.getFloat(index, c0028b.f2548u);
                    break;
                case 21:
                    c0028b.f2512c = typedArray.getLayoutDimension(index, c0028b.f2512c);
                    break;
                case 22:
                    int i4 = typedArray.getInt(index, c0028b.f2491J);
                    c0028b.f2491J = i4;
                    c0028b.f2491J = f2479b[i4];
                    break;
                case 23:
                    c0028b.f2510b = typedArray.getLayoutDimension(index, c0028b.f2510b);
                    break;
                case 24:
                    c0028b.f2485D = typedArray.getDimensionPixelSize(index, c0028b.f2485D);
                    break;
                case 25:
                    c0028b.f2522h = e(typedArray, index, c0028b.f2522h);
                    break;
                case 26:
                    c0028b.f2524i = e(typedArray, index, c0028b.f2524i);
                    break;
                case 27:
                    c0028b.f2484C = typedArray.getInt(index, c0028b.f2484C);
                    break;
                case 28:
                    c0028b.f2486E = typedArray.getDimensionPixelSize(index, c0028b.f2486E);
                    break;
                case 29:
                    c0028b.f2526j = e(typedArray, index, c0028b.f2526j);
                    break;
                case 30:
                    c0028b.f2528k = e(typedArray, index, c0028b.f2528k);
                    break;
                case 31:
                    c0028b.f2490I = typedArray.getDimensionPixelSize(index, c0028b.f2490I);
                    break;
                case 32:
                    c0028b.f2540q = e(typedArray, index, c0028b.f2540q);
                    break;
                case 33:
                    c0028b.f2542r = e(typedArray, index, c0028b.f2542r);
                    break;
                case 34:
                    c0028b.f2487F = typedArray.getDimensionPixelSize(index, c0028b.f2487F);
                    break;
                case 35:
                    c0028b.f2532m = e(typedArray, index, c0028b.f2532m);
                    break;
                case 36:
                    c0028b.f2530l = e(typedArray, index, c0028b.f2530l);
                    break;
                case 37:
                    c0028b.f2550v = typedArray.getFloat(index, c0028b.f2550v);
                    break;
                case 38:
                    c0028b.f2514d = typedArray.getResourceId(index, c0028b.f2514d);
                    break;
                case 39:
                    c0028b.f2499R = typedArray.getFloat(index, c0028b.f2499R);
                    break;
                case 40:
                    c0028b.f2498Q = typedArray.getFloat(index, c0028b.f2498Q);
                    break;
                case 41:
                    c0028b.f2500S = typedArray.getInt(index, c0028b.f2500S);
                    break;
                case 42:
                    c0028b.f2501T = typedArray.getInt(index, c0028b.f2501T);
                    break;
                case 43:
                    c0028b.f2502U = typedArray.getFloat(index, c0028b.f2502U);
                    break;
                case 44:
                    c0028b.f2503V = true;
                    c0028b.f2504W = typedArray.getDimension(index, c0028b.f2504W);
                    break;
                case 45:
                    c0028b.f2506Y = typedArray.getFloat(index, c0028b.f2506Y);
                    break;
                case 46:
                    c0028b.f2507Z = typedArray.getFloat(index, c0028b.f2507Z);
                    break;
                case 47:
                    c0028b.f2509a0 = typedArray.getFloat(index, c0028b.f2509a0);
                    break;
                case 48:
                    c0028b.f2511b0 = typedArray.getFloat(index, c0028b.f2511b0);
                    break;
                case 49:
                    c0028b.f2513c0 = typedArray.getFloat(index, c0028b.f2513c0);
                    break;
                case 50:
                    c0028b.f2515d0 = typedArray.getFloat(index, c0028b.f2515d0);
                    break;
                case 51:
                    c0028b.f2517e0 = typedArray.getDimension(index, c0028b.f2517e0);
                    break;
                case 52:
                    c0028b.f2519f0 = typedArray.getDimension(index, c0028b.f2519f0);
                    break;
                case 53:
                    c0028b.f2521g0 = typedArray.getDimension(index, c0028b.f2521g0);
                    break;
                default:
                    switch (i3) {
                        case 60:
                            c0028b.f2505X = typedArray.getFloat(index, c0028b.f2505X);
                            break;
                        case 61:
                            c0028b.f2553x = e(typedArray, index, c0028b.f2553x);
                            break;
                        case 62:
                            c0028b.f2554y = typedArray.getDimensionPixelSize(index, c0028b.f2554y);
                            break;
                        case 63:
                            c0028b.f2555z = typedArray.getFloat(index, c0028b.f2555z);
                            break;
                        default:
                            switch (i3) {
                                case 69:
                                    c0028b.f2539p0 = typedArray.getFloat(index, 1.0f);
                                    break;
                                case 70:
                                    c0028b.f2541q0 = typedArray.getFloat(index, 1.0f);
                                    break;
                                case 71:
                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                    break;
                                case 72:
                                    c0028b.f2545s0 = typedArray.getInt(index, c0028b.f2545s0);
                                    break;
                                case 73:
                                    c0028b.f2551v0 = typedArray.getString(index);
                                    break;
                                case 74:
                                    c0028b.f2543r0 = typedArray.getBoolean(index, c0028b.f2543r0);
                                    break;
                                case 75:
                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2480c.get(index));
                                    break;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f2480c.get(index));
                                    break;
                            }
                    }
            }
        }
    }

    void a(ConstraintLayout constraintLayout) throws IllegalAccessException, IllegalArgumentException {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f2481a.keySet());
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (this.f2481a.containsKey(Integer.valueOf(id))) {
                hashSet.remove(Integer.valueOf(id));
                C0028b c0028b = (C0028b) this.f2481a.get(Integer.valueOf(id));
                if (childAt instanceof C0294a) {
                    c0028b.f2547t0 = 1;
                }
                int i3 = c0028b.f2547t0;
                if (i3 != -1 && i3 == 1) {
                    C0294a c0294a = (C0294a) childAt;
                    c0294a.setId(id);
                    c0294a.setType(c0028b.f2545s0);
                    c0294a.setAllowsGoneWidget(c0028b.f2543r0);
                    int[] iArr = c0028b.f2549u0;
                    if (iArr != null) {
                        c0294a.setReferencedIds(iArr);
                    } else {
                        String str = c0028b.f2551v0;
                        if (str != null) {
                            int[] iArrB = b(c0294a, str);
                            c0028b.f2549u0 = iArrB;
                            c0294a.setReferencedIds(iArrB);
                        }
                    }
                }
                ConstraintLayout.a aVar = (ConstraintLayout.a) childAt.getLayoutParams();
                c0028b.a(aVar);
                childAt.setLayoutParams(aVar);
                childAt.setVisibility(c0028b.f2491J);
                childAt.setAlpha(c0028b.f2502U);
                childAt.setRotation(c0028b.f2505X);
                childAt.setRotationX(c0028b.f2506Y);
                childAt.setRotationY(c0028b.f2507Z);
                childAt.setScaleX(c0028b.f2509a0);
                childAt.setScaleY(c0028b.f2511b0);
                if (!Float.isNaN(c0028b.f2513c0)) {
                    childAt.setPivotX(c0028b.f2513c0);
                }
                if (!Float.isNaN(c0028b.f2515d0)) {
                    childAt.setPivotY(c0028b.f2515d0);
                }
                childAt.setTranslationX(c0028b.f2517e0);
                childAt.setTranslationY(c0028b.f2519f0);
                childAt.setTranslationZ(c0028b.f2521g0);
                if (c0028b.f2503V) {
                    childAt.setElevation(c0028b.f2504W);
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            C0028b c0028b2 = (C0028b) this.f2481a.get(num);
            int i4 = c0028b2.f2547t0;
            if (i4 != -1 && i4 == 1) {
                C0294a c0294a2 = new C0294a(constraintLayout.getContext());
                c0294a2.setId(num.intValue());
                int[] iArr2 = c0028b2.f2549u0;
                if (iArr2 != null) {
                    c0294a2.setReferencedIds(iArr2);
                } else {
                    String str2 = c0028b2.f2551v0;
                    if (str2 != null) {
                        int[] iArrB2 = b(c0294a2, str2);
                        c0028b2.f2549u0 = iArrB2;
                        c0294a2.setReferencedIds(iArrB2);
                    }
                }
                c0294a2.setType(c0028b2.f2545s0);
                ConstraintLayout.a aVarA = constraintLayout.generateDefaultLayoutParams();
                c0294a2.f();
                c0028b2.a(aVarA);
                constraintLayout.addView(c0294a2, aVarA);
            }
            if (c0028b2.f2508a) {
                View cVar = new c(constraintLayout.getContext());
                cVar.setId(num.intValue());
                ConstraintLayout.a aVarA2 = constraintLayout.generateDefaultLayoutParams();
                c0028b2.a(aVarA2);
                constraintLayout.addView(cVar, aVarA2);
            }
        }
    }

    public void d(Context context, int i2) throws XmlPullParserException, Resources.NotFoundException, IOException {
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    C0028b c0028bC = c(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        c0028bC.f2508a = true;
                    }
                    this.f2481a.put(Integer.valueOf(c0028bC.f2514d), c0028bC);
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }
}
