package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import t.AbstractC0630a;

/* loaded from: classes.dex */
public abstract class V {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f2184a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    static final int[] f2185b = {-16842910};

    /* renamed from: c, reason: collision with root package name */
    static final int[] f2186c = {R.attr.state_focused};

    /* renamed from: d, reason: collision with root package name */
    static final int[] f2187d = {R.attr.state_activated};

    /* renamed from: e, reason: collision with root package name */
    static final int[] f2188e = {R.attr.state_pressed};

    /* renamed from: f, reason: collision with root package name */
    static final int[] f2189f = {R.attr.state_checked};

    /* renamed from: g, reason: collision with root package name */
    static final int[] f2190g = {R.attr.state_selected};

    /* renamed from: h, reason: collision with root package name */
    static final int[] f2191h = {-16842919, -16842908};

    /* renamed from: i, reason: collision with root package name */
    static final int[] f2192i = new int[0];

    /* renamed from: j, reason: collision with root package name */
    private static final int[] f2193j = new int[1];

    public static void a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(d.j.f4712y0);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(d.j.f4610D0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int b(Context context, int i2) {
        ColorStateList colorStateListE = e(context, i2);
        if (colorStateListE != null && colorStateListE.isStateful()) {
            return colorStateListE.getColorForState(f2185b, colorStateListE.getDefaultColor());
        }
        TypedValue typedValueF = f();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueF, true);
        return d(context, i2, typedValueF.getFloat());
    }

    public static int c(Context context, int i2) {
        int[] iArr = f2193j;
        iArr[0] = i2;
        Z zT = Z.t(context, null, iArr);
        try {
            return zT.b(0, 0);
        } finally {
            zT.w();
        }
    }

    static int d(Context context, int i2, float f2) {
        return AbstractC0630a.j(c(context, i2), Math.round(Color.alpha(r0) * f2));
    }

    public static ColorStateList e(Context context, int i2) {
        int[] iArr = f2193j;
        iArr[0] = i2;
        Z zT = Z.t(context, null, iArr);
        try {
            return zT.c(0);
        } finally {
            zT.w();
        }
    }

    private static TypedValue f() {
        ThreadLocal threadLocal = f2184a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
