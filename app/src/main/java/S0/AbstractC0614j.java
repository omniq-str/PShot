package s0;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

/* renamed from: s0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0614j extends View {

    /* renamed from: a, reason: collision with root package name */
    protected Context f7388a;

    /* renamed from: b, reason: collision with root package name */
    protected Paint f7389b;

    /* renamed from: c, reason: collision with root package name */
    protected RectF f7390c;

    /* renamed from: d, reason: collision with root package name */
    protected RectF f7391d;

    /* renamed from: e, reason: collision with root package name */
    protected int f7392e;

    /* renamed from: f, reason: collision with root package name */
    protected int f7393f;

    public AbstractC0614j(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7392e = 0;
        this.f7393f = 0;
        this.f7388a = context;
        this.f7389b = new Paint();
        this.f7390c = new RectF();
        this.f7391d = new RectF();
    }

    public boolean a(int i2) {
        return i2 < this.f7393f && this.f7392e != i2;
    }

    public int getMaxNumTicks() {
        return this.f7393f;
    }

    public void setIndex(int i2) {
        this.f7392e = Math.max(0, Math.min(this.f7393f - 1, i2));
        invalidate();
    }
}
