package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import e.AbstractC0200a;
import s.f;

/* loaded from: classes.dex */
public class Z {

    /* renamed from: a, reason: collision with root package name */
    private final Context f2207a;

    /* renamed from: b, reason: collision with root package name */
    private final TypedArray f2208b;

    /* renamed from: c, reason: collision with root package name */
    private TypedValue f2209c;

    private Z(Context context, TypedArray typedArray) {
        this.f2207a = context;
        this.f2208b = typedArray;
    }

    public static Z s(Context context, int i2, int[] iArr) {
        return new Z(context, context.obtainStyledAttributes(i2, iArr));
    }

    public static Z t(Context context, AttributeSet attributeSet, int[] iArr) {
        return new Z(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static Z u(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3) {
        return new Z(context, context.obtainStyledAttributes(attributeSet, iArr, i2, i3));
    }

    public boolean a(int i2, boolean z2) {
        return this.f2208b.getBoolean(i2, z2);
    }

    public int b(int i2, int i3) {
        return this.f2208b.getColor(i2, i3);
    }

    public ColorStateList c(int i2) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.f2208b.hasValue(i2) || (resourceId = this.f2208b.getResourceId(i2, 0)) == 0 || (colorStateListA = AbstractC0200a.a(this.f2207a, resourceId)) == null) ? this.f2208b.getColorStateList(i2) : colorStateListA;
    }

    public int d(int i2, int i3) {
        return this.f2208b.getDimensionPixelOffset(i2, i3);
    }

    public int e(int i2, int i3) {
        return this.f2208b.getDimensionPixelSize(i2, i3);
    }

    public Drawable f(int i2) {
        int resourceId;
        return (!this.f2208b.hasValue(i2) || (resourceId = this.f2208b.getResourceId(i2, 0)) == 0) ? this.f2208b.getDrawable(i2) : AbstractC0200a.b(this.f2207a, resourceId);
    }

    public Drawable g(int i2) {
        int resourceId;
        if (!this.f2208b.hasValue(i2) || (resourceId = this.f2208b.getResourceId(i2, 0)) == 0) {
            return null;
        }
        return C0123k.b().d(this.f2207a, resourceId, true);
    }

    public float h(int i2, float f2) {
        return this.f2208b.getFloat(i2, f2);
    }

    public Typeface i(int i2, int i3, f.e eVar) {
        int resourceId = this.f2208b.getResourceId(i2, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f2209c == null) {
            this.f2209c = new TypedValue();
        }
        return s.f.f(this.f2207a, resourceId, this.f2209c, i3, eVar);
    }

    public int j(int i2, int i3) {
        return this.f2208b.getInt(i2, i3);
    }

    public int k(int i2, int i3) {
        return this.f2208b.getInteger(i2, i3);
    }

    public int l(int i2, int i3) {
        return this.f2208b.getLayoutDimension(i2, i3);
    }

    public int m(int i2, int i3) {
        return this.f2208b.getResourceId(i2, i3);
    }

    public String n(int i2) {
        return this.f2208b.getString(i2);
    }

    public CharSequence o(int i2) {
        return this.f2208b.getText(i2);
    }

    public CharSequence[] p(int i2) {
        return this.f2208b.getTextArray(i2);
    }

    public TypedArray q() {
        return this.f2208b;
    }

    public boolean r(int i2) {
        return this.f2208b.hasValue(i2);
    }

    public TypedValue v(int i2) {
        return this.f2208b.peekValue(i2);
    }

    public void w() {
        this.f2208b.recycle();
    }
}
