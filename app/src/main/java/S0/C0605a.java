package s0;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import n0.C0286o;

/* renamed from: s0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0605a extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    Paint f7335a;

    /* renamed from: b, reason: collision with root package name */
    int f7336b;

    public C0605a() {
        Paint paint = new Paint();
        this.f7335a = paint;
        this.f7336b = -1;
        paint.setAntiAlias(true);
        this.f7335a.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float width = canvas.getWidth();
        float height = canvas.getHeight();
        int i2 = this.f7336b;
        if (i2 == -1) {
            this.f7335a.setColor(C0286o.f5650q);
        } else {
            this.f7335a.setColor(i2);
        }
        this.f7335a.setStyle(Paint.Style.FILL);
        this.f7335a.setAlpha(127);
        float f2 = width / 2.0f;
        float f3 = height / 2.0f;
        canvas.drawCircle(f2, f3, f2 - q0.T.y(1.5f), this.f7335a);
        this.f7335a.setStrokeWidth(C0286o.f5578K * 1.5f);
        this.f7335a.setColor(C0286o.f5650q);
        this.f7335a.setAlpha(255);
        canvas.drawCircle(f2, f3, f2, this.f7335a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
