package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class r extends ImageView {

    /* renamed from: a, reason: collision with root package name */
    private final C0117e f2340a;

    /* renamed from: b, reason: collision with root package name */
    private final C0129q f2341b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f2342c;

    public r(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0117e c0117e = this.f2340a;
        if (c0117e != null) {
            c0117e.b();
        }
        C0129q c0129q = this.f2341b;
        if (c0129q != null) {
            c0129q.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0117e c0117e = this.f2340a;
        if (c0117e != null) {
            return c0117e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0117e c0117e = this.f2340a;
        if (c0117e != null) {
            return c0117e.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C0129q c0129q = this.f2341b;
        if (c0129q != null) {
            return c0129q.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0129q c0129q = this.f2341b;
        if (c0129q != null) {
            return c0129q.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f2341b.f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0117e c0117e = this.f2340a;
        if (c0117e != null) {
            c0117e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0117e c0117e = this.f2340a;
        if (c0117e != null) {
            c0117e.g(i2);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0129q c0129q = this.f2341b;
        if (c0129q != null) {
            c0129q.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0129q c0129q = this.f2341b;
        if (c0129q != null && drawable != null && !this.f2342c) {
            c0129q.h(drawable);
        }
        super.setImageDrawable(drawable);
        C0129q c0129q2 = this.f2341b;
        if (c0129q2 != null) {
            c0129q2.c();
            if (this.f2342c) {
                return;
            }
            this.f2341b.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i2) {
        super.setImageLevel(i2);
        this.f2342c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        C0129q c0129q = this.f2341b;
        if (c0129q != null) {
            c0129q.i(i2);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0129q c0129q = this.f2341b;
        if (c0129q != null) {
            c0129q.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0117e c0117e = this.f2340a;
        if (c0117e != null) {
            c0117e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0117e c0117e = this.f2340a;
        if (c0117e != null) {
            c0117e.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0129q c0129q = this.f2341b;
        if (c0129q != null) {
            c0129q.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0129q c0129q = this.f2341b;
        if (c0129q != null) {
            c0129q.k(mode);
        }
    }

    public r(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public r(Context context, AttributeSet attributeSet, int i2) {
        super(W.b(context), attributeSet, i2);
        this.f2342c = false;
        V.a(this, getContext());
        C0117e c0117e = new C0117e(this);
        this.f2340a = c0117e;
        c0117e.e(attributeSet, i2);
        C0129q c0129q = new C0129q(this);
        this.f2341b = c0129q;
        c0129q.g(attributeSet, i2);
    }
}
