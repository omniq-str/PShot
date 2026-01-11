package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;

/* renamed from: androidx.appcompat.widget.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0126n {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f2330a;

    /* renamed from: b, reason: collision with root package name */
    private final I.f f2331b;

    C0126n(TextView textView) {
        this.f2330a = textView;
        this.f2331b = new I.f(textView, false);
    }

    InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f2331b.a(inputFilterArr);
    }

    void b(AttributeSet attributeSet, int i2) {
        TypedArray typedArrayObtainStyledAttributes = this.f2330a.getContext().obtainStyledAttributes(attributeSet, d.j.f4674g0, i2, 0);
        try {
            int i3 = d.j.f4704u0;
            boolean z2 = typedArrayObtainStyledAttributes.hasValue(i3) ? typedArrayObtainStyledAttributes.getBoolean(i3, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z2);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    void c(boolean z2) {
        this.f2331b.b(z2);
    }

    void d(boolean z2) {
        this.f2331b.c(z2);
    }
}
