package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import d.AbstractC0189a;

/* renamed from: androidx.appcompat.widget.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0134w extends RatingBar {

    /* renamed from: a, reason: collision with root package name */
    private final C0132u f2356a;

    public C0134w(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0189a.f4451D);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        Bitmap bitmapB = this.f2356a.b();
        if (bitmapB != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapB.getWidth() * getNumStars(), i2, 0), getMeasuredHeight());
        }
    }

    public C0134w(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        V.a(this, getContext());
        C0132u c0132u = new C0132u(this);
        this.f2356a = c0132u;
        c0132u.c(attributeSet, i2);
    }
}
