package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
class E {

    /* renamed from: l, reason: collision with root package name */
    private static final RectF f1995l = new RectF();

    /* renamed from: m, reason: collision with root package name */
    private static ConcurrentHashMap f1996m = new ConcurrentHashMap();

    /* renamed from: h, reason: collision with root package name */
    private TextPaint f2004h;

    /* renamed from: i, reason: collision with root package name */
    private final TextView f2005i;

    /* renamed from: j, reason: collision with root package name */
    private final Context f2006j;

    /* renamed from: a, reason: collision with root package name */
    private int f1997a = 0;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1998b = false;

    /* renamed from: c, reason: collision with root package name */
    private float f1999c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    private float f2000d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    private float f2001e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    private int[] f2002f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    private boolean f2003g = false;

    /* renamed from: k, reason: collision with root package name */
    private final d f2007k = new c();

    private static final class a {
        static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i2, int i3, TextView textView, TextPaint textPaint, d dVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i2);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i3 == -1) {
                i3 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i3);
            try {
                dVar.a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    private static class b extends d {
        b() {
        }
    }

    private static class c extends b {
        c() {
        }

        @Override // androidx.appcompat.widget.E.d
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.E.d
        boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    private static class d {
        d() {
        }

        abstract void a(StaticLayout.Builder builder, TextView textView);

        abstract boolean b(TextView textView);
    }

    E(TextView textView) {
        this.f2005i = textView;
        this.f2006j = textView.getContext();
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i2 : iArr) {
            if (i2 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i2)) < 0) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr2[i3] = ((Integer) arrayList.get(i3)).intValue();
        }
        return iArr2;
    }

    private void c() {
        this.f1997a = 0;
        this.f2000d = -1.0f;
        this.f2001e = -1.0f;
        this.f1999c = -1.0f;
        this.f2002f = new int[0];
        this.f1998b = false;
    }

    private int e(RectF rectF) {
        int length = this.f2002f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i2 = 1;
        int i3 = length - 1;
        int i4 = 0;
        while (i2 <= i3) {
            int i5 = (i2 + i3) / 2;
            if (x(this.f2002f[i5], rectF)) {
                int i6 = i5 + 1;
                i4 = i2;
                i2 = i6;
            } else {
                i4 = i5 - 1;
                i3 = i4;
            }
        }
        return this.f2002f[i4];
    }

    private static Method k(String str) throws SecurityException {
        try {
            Method declaredMethod = (Method) f1996m.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                f1996m.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e2) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e2);
            return null;
        }
    }

    static Object m(Object obj, String str, Object obj2) {
        try {
            return k(str).invoke(obj, null);
        } catch (Exception e2) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e2);
            return obj2;
        }
    }

    private void s(float f2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (f2 != this.f2005i.getPaint().getTextSize()) {
            this.f2005i.getPaint().setTextSize(f2);
            boolean zIsInLayout = this.f2005i.isInLayout();
            if (this.f2005i.getLayout() != null) {
                this.f1998b = false;
                try {
                    Method methodK = k("nullLayouts");
                    if (methodK != null) {
                        methodK.invoke(this.f2005i, null);
                    }
                } catch (Exception e2) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e2);
                }
                if (zIsInLayout) {
                    this.f2005i.forceLayout();
                } else {
                    this.f2005i.requestLayout();
                }
                this.f2005i.invalidate();
            }
        }
    }

    private boolean u() {
        if (y() && this.f1997a == 1) {
            if (!this.f2003g || this.f2002f.length == 0) {
                int iFloor = ((int) Math.floor((this.f2001e - this.f2000d) / this.f1999c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i2 = 0; i2 < iFloor; i2++) {
                    iArr[i2] = Math.round(this.f2000d + (i2 * this.f1999c));
                }
                this.f2002f = b(iArr);
            }
            this.f1998b = true;
        } else {
            this.f1998b = false;
        }
        return this.f1998b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i2 = 0; i2 < length; i2++) {
                iArr[i2] = typedArray.getDimensionPixelSize(i2, -1);
            }
            this.f2002f = b(iArr);
            w();
        }
    }

    private boolean w() {
        boolean z2 = this.f2002f.length > 0;
        this.f2003g = z2;
        if (z2) {
            this.f1997a = 1;
            this.f2000d = r0[0];
            this.f2001e = r0[r1 - 1];
            this.f1999c = -1.0f;
        }
        return z2;
    }

    private boolean x(int i2, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f2005i.getText();
        TransformationMethod transformationMethod = this.f2005i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f2005i)) != null) {
            text = transformation;
        }
        int maxLines = this.f2005i.getMaxLines();
        l(i2);
        StaticLayout staticLayoutD = d(text, (Layout.Alignment) m(this.f2005i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutD.getLineCount() <= maxLines && staticLayoutD.getLineEnd(staticLayoutD.getLineCount() - 1) == text.length())) && ((float) staticLayoutD.getHeight()) <= rectF.bottom;
    }

    private boolean y() {
        return !(this.f2005i instanceof C0124l);
    }

    private void z(float f2, float f3, float f4) {
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f2 + "px) is less or equal to (0px)");
        }
        if (f3 <= f2) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f3 + "px) is less or equal to minimum auto-size text size (" + f2 + "px)");
        }
        if (f4 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f4 + "px) is less or equal to (0px)");
        }
        this.f1997a = 1;
        this.f2000d = f2;
        this.f2001e = f3;
        this.f1999c = f4;
        this.f2003g = false;
    }

    void a() {
        if (n()) {
            if (this.f1998b) {
                if (this.f2005i.getMeasuredHeight() <= 0 || this.f2005i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f2007k.b(this.f2005i) ? 1048576 : (this.f2005i.getMeasuredWidth() - this.f2005i.getTotalPaddingLeft()) - this.f2005i.getTotalPaddingRight();
                int height = (this.f2005i.getHeight() - this.f2005i.getCompoundPaddingBottom()) - this.f2005i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f1995l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fE = e(rectF);
                        if (fE != this.f2005i.getTextSize()) {
                            t(0, fE);
                        }
                    } finally {
                    }
                }
            }
            this.f1998b = true;
        }
    }

    StaticLayout d(CharSequence charSequence, Layout.Alignment alignment, int i2, int i3) {
        return a.a(charSequence, alignment, i2, i3, this.f2005i, this.f2004h, this.f2007k);
    }

    int f() {
        return Math.round(this.f2001e);
    }

    int g() {
        return Math.round(this.f2000d);
    }

    int h() {
        return Math.round(this.f1999c);
    }

    int[] i() {
        return this.f2002f;
    }

    int j() {
        return this.f1997a;
    }

    void l(int i2) {
        TextPaint textPaint = this.f2004h;
        if (textPaint == null) {
            this.f2004h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f2004h.set(this.f2005i.getPaint());
        this.f2004h.setTextSize(i2);
    }

    boolean n() {
        return y() && this.f1997a != 0;
    }

    void o(AttributeSet attributeSet, int i2) {
        int resourceId;
        Context context = this.f2006j;
        int[] iArr = d.j.f4674g0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i2, 0);
        TextView textView = this.f2005i;
        B.L.F(textView, textView.getContext(), iArr, attributeSet, typedArrayObtainStyledAttributes, i2, 0);
        int i3 = d.j.f4686l0;
        if (typedArrayObtainStyledAttributes.hasValue(i3)) {
            this.f1997a = typedArrayObtainStyledAttributes.getInt(i3, 0);
        }
        int i4 = d.j.f4684k0;
        float dimension = typedArrayObtainStyledAttributes.hasValue(i4) ? typedArrayObtainStyledAttributes.getDimension(i4, -1.0f) : -1.0f;
        int i5 = d.j.f4680i0;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(i5) ? typedArrayObtainStyledAttributes.getDimension(i5, -1.0f) : -1.0f;
        int i6 = d.j.f4677h0;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(i6) ? typedArrayObtainStyledAttributes.getDimension(i6, -1.0f) : -1.0f;
        int i7 = d.j.f4682j0;
        if (typedArrayObtainStyledAttributes.hasValue(i7) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i7, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!y()) {
            this.f1997a = 0;
            return;
        }
        if (this.f1997a == 1) {
            if (!this.f2003g) {
                DisplayMetrics displayMetrics = this.f2006j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                z(dimension2, dimension3, dimension);
            }
            u();
        }
    }

    void p(int i2, int i3, int i4, int i5) {
        if (y()) {
            DisplayMetrics displayMetrics = this.f2006j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(i5, i2, displayMetrics), TypedValue.applyDimension(i5, i3, displayMetrics), TypedValue.applyDimension(i5, i4, displayMetrics));
            if (u()) {
                a();
            }
        }
    }

    void q(int[] iArr, int i2) {
        if (y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i2 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f2006j.getResources().getDisplayMetrics();
                    for (int i3 = 0; i3 < length; i3++) {
                        iArrCopyOf[i3] = Math.round(TypedValue.applyDimension(i2, iArr[i3], displayMetrics));
                    }
                }
                this.f2002f = b(iArrCopyOf);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f2003g = false;
            }
            if (u()) {
                a();
            }
        }
    }

    void r(int i2) {
        if (y()) {
            if (i2 == 0) {
                c();
                return;
            }
            if (i2 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i2);
            }
            DisplayMetrics displayMetrics = this.f2006j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u()) {
                a();
            }
        }
    }

    void t(int i2, float f2) {
        Context context = this.f2006j;
        s(TypedValue.applyDimension(i2, f2, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
