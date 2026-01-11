package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.appcompat.view.b;

/* loaded from: classes.dex */
public abstract class a {
    public boolean g() {
        return false;
    }

    public abstract boolean h();

    public abstract void i(boolean z2);

    public abstract int j();

    public abstract Context k();

    public boolean l() {
        return false;
    }

    public abstract void m(Configuration configuration);

    void n() {
    }

    public abstract boolean o(int i2, KeyEvent keyEvent);

    public boolean p(KeyEvent keyEvent) {
        return false;
    }

    public boolean q() {
        return false;
    }

    public abstract void r(boolean z2);

    public abstract void s(boolean z2);

    public abstract void t(CharSequence charSequence);

    public abstract androidx.appcompat.view.b u(b.a aVar);

    /* renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    public static class C0021a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f1382a;

        public C0021a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1382a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.j.f4701t);
            this.f1382a = typedArrayObtainStyledAttributes.getInt(d.j.f4703u, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0021a(int i2, int i3) {
            super(i2, i3);
            this.f1382a = 8388627;
        }

        public C0021a(C0021a c0021a) {
            super((ViewGroup.MarginLayoutParams) c0021a);
            this.f1382a = 0;
            this.f1382a = c0021a.f1382a;
        }

        public C0021a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1382a = 0;
        }
    }
}
