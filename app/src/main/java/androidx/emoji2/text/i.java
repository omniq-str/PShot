package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* loaded from: classes.dex */
public abstract class i extends ReplacementSpan {

    /* renamed from: b, reason: collision with root package name */
    private final o f2712b;

    /* renamed from: a, reason: collision with root package name */
    private final Paint.FontMetricsInt f2711a = new Paint.FontMetricsInt();

    /* renamed from: c, reason: collision with root package name */
    private short f2713c = -1;

    /* renamed from: d, reason: collision with root package name */
    private short f2714d = -1;

    /* renamed from: e, reason: collision with root package name */
    private float f2715e = 1.0f;

    i(o oVar) {
        A.e.g(oVar, "rasterizer cannot be null");
        this.f2712b = oVar;
    }

    public final o a() {
        return this.f2712b;
    }

    final int b() {
        return this.f2713c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f2711a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f2711a;
        this.f2715e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f2712b.e();
        this.f2714d = (short) (this.f2712b.e() * this.f2715e);
        short sI = (short) (this.f2712b.i() * this.f2715e);
        this.f2713c = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f2711a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}
