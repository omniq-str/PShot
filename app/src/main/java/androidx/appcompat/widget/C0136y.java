package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.SeekBar;
import d.AbstractC0189a;

/* renamed from: androidx.appcompat.widget.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0136y extends SeekBar {

    /* renamed from: a, reason: collision with root package name */
    private final C0137z f2357a;

    public C0136y(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0189a.f4452E);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f2357a.h();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.f2357a.i();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f2357a.g(canvas);
    }

    public C0136y(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        V.a(this, getContext());
        C0137z c0137z = new C0137z(this);
        this.f2357a = c0137z;
        c0137z.c(attributeSet, i2);
    }
}
